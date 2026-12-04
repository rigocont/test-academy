// The academy's practice store.
// Dependency-free server: serves the pages in app/public and an in-memory REST API.
// Usage: node app/server.mjs   (port 3000 by default, or PORT=4000)

import { createServer } from 'node:http';
import { readFile } from 'node:fs/promises';
import { extname, join, normalize } from 'node:path';
import { fileURLToPath } from 'node:url';
import { randomUUID } from 'node:crypto';
import { handleOrders } from './orders.mjs';

const PORT = Number(process.env.PORT ?? 3000);
const PUBLIC_DIR = join(fileURLToPath(new URL('.', import.meta.url)), 'public');

const PRODUCTS = [
  { id: 1, name: 'Travel backpack', price: 899, category: 'accessories' },
  { id: 2, name: 'Desk lamp', price: 459, category: 'home' },
  { id: 3, name: 'Wireless headphones', price: 1299, category: 'electronics' },
  { id: 4, name: 'Thermal mug', price: 249, category: 'home' },
  { id: 5, name: 'Mechanical keyboard', price: 1599, category: 'electronics' },
  { id: 6, name: 'Notebook', price: 99, category: 'stationery' },
];

const INITIAL_USERS = [
  { id: 1, name: 'Ana López', email: 'ana@example.com', role: 'admin' },
  { id: 2, name: 'Luis Pérez', email: 'luis@example.com', role: 'qa' },
];

let users = structuredClone(INITIAL_USERS);
let nextId = 3;

const TYPES = {
  '.html': 'text/html; charset=utf-8',
  '.css': 'text/css; charset=utf-8',
  '.js': 'text/javascript; charset=utf-8',
  '.svg': 'image/svg+xml',
  '.csv': 'text/csv; charset=utf-8',
};

const wait = (ms) => new Promise((r) => setTimeout(r, ms));

function json(res, status, body) {
  res.writeHead(status, { 'Content-Type': 'application/json; charset=utf-8' });
  res.end(body === undefined ? '' : JSON.stringify(body));
}

async function readBody(req) {
  let data = '';
  for await (const chunk of req) data += chunk;
  if (!data) return {};
  try {
    return JSON.parse(data);
  } catch {
    return null;
  }
}

function validateUser(data) {
  if (!data || typeof data !== 'object') return 'The body must be valid JSON';
  if (!data.name || typeof data.name !== 'string') return 'Name is required';
  if (!data.email || !/^[^@\s]+@[^@\s]+\.[^@\s]+$/.test(data.email)) return 'Email is not valid';
  return null;
}

async function api(req, res, url) {
  const parts = url.pathname.split('/').filter(Boolean); // ['api', 'products', '3']
  const resource = parts[1];
  const id = parts[2] ? Number(parts[2]) : undefined;

  if (resource === 'products' && req.method === 'GET') {
    // Deliberate delay to practice waits (can be changed with ?delay=ms).
    await wait(Number(url.searchParams.get('delay') ?? 600));
    if (id === undefined) {
      const category = url.searchParams.get('category');
      return json(res, 200, category ? PRODUCTS.filter((p) => p.category === category) : PRODUCTS);
    }
    const product = PRODUCTS.find((p) => p.id === id);
    return product ? json(res, 200, product) : json(res, 404, { error: 'Product not found' });
  }

  if (resource === 'users') {
    if (req.method === 'GET' && id === undefined) return json(res, 200, users);
    if (req.method === 'GET') {
      const user = users.find((u) => u.id === id);
      return user ? json(res, 200, user) : json(res, 404, { error: 'User not found' });
    }
    if (req.method === 'POST' && id === undefined) {
      const data = await readBody(req);
      const error = validateUser(data);
      if (error) return json(res, 400, { error });
      const created = { id: nextId++, name: data.name, email: data.email, role: data.role ?? 'qa' };
      users.push(created);
      return json(res, 201, created);
    }
    if (req.method === 'DELETE' && id !== undefined) {
      const before = users.length;
      users = users.filter((u) => u.id !== id);
      return users.length < before ? json(res, 204) : json(res, 404, { error: 'User not found' });
    }
  }

  if (await handleOrders(req, res, url, { json, readBody, products: PRODUCTS })) return;

  if (resource === 'reset' && req.method === 'POST') {
    users = structuredClone(INITIAL_USERS);
    nextId = 3;
    return json(res, 204);
  }

  return json(res, 404, { error: 'Route not found' });
}

async function serveFile(res, path) {
  const relative = path === '/' ? 'index.html' : path.slice(1);
  const full = normalize(join(PUBLIC_DIR, relative));
  if (!full.startsWith(PUBLIC_DIR)) return json(res, 403, { error: 'Forbidden' });
  try {
    const content = await readFile(full);
    res.writeHead(200, { 'Content-Type': TYPES[extname(full)] ?? 'application/octet-stream' });
    res.end(content);
  } catch {
    res.writeHead(404, { 'Content-Type': 'text/html; charset=utf-8' });
    res.end('<h1>Page not found</h1>');
  }
}

createServer(async (req, res) => {
  const url = new URL(req.url ?? '/', `http://localhost:${PORT}`);
  // Observability: every response carries a correlation id. If the client sends
  // X-Request-Id it is reused; otherwise one is generated. It also goes to the server log.
  const requestId = String(req.headers['x-request-id'] ?? randomUUID());
  res.setHeader('X-Request-Id', requestId);
  if (url.pathname.startsWith('/api/') && process.env.LOG_REQUESTS) {
    console.log(`[${requestId}] ${req.method} ${url.pathname}`);
  }
  try {
    if (url.pathname === '/health') return json(res, 200, { status: 'ok' });
    if (url.pathname.startsWith('/api/')) return await api(req, res, url);
    return await serveFile(res, url.pathname);
  } catch (e) {
    console.error(e);
    return json(res, 500, { error: 'Internal error' });
  }
}).listen(PORT, () => {
  console.log(`Practice store at http://localhost:${PORT}`);
});
