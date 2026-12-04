// Authentication and orders API of the practice store (Level 2 onwards).
//
//   POST   /api/login                 { username, password } → 200 { token, username } | 401 | 403
//   GET    /api/orders                ?status= &customer= &page=1 &perPage=10 → { data, page, perPage, total }
//   GET    /api/orders/:id
//   POST   /api/orders                { customer, zip, products: [{ id, quantity }] } → 201 | 400
//   PATCH  /api/orders/:id            { status } → 200 | 400 | 409 (transition not allowed)
//   PUT    /api/orders/:id/notes      { notes } → 200 (idempotent)
//   DELETE /api/orders/:id            → 204 | 404 | 409 (only pending or cancelled)
//   POST   /api/reports               { status? } → 202 { id, status: 'processing' }   (Level 3: asynchronous API)
//   GET    /api/reports/:id           → { id, status: 'processing' } and, after ~1.5 s, { id, status: 'ready', result }
//
// Every orders route requires the header  Authorization: Bearer <token>.

import { randomBytes } from 'node:crypto';

const USERS = { standard: 'active', locked: 'locked', slow: 'active', admin: 'active' };
const PASSWORD = 'secret123';

export const STATUSES = ['pending', 'paid', 'shipped', 'delivered', 'cancelled'];
export const TRANSITIONS = {
  pending: ['paid', 'cancelled'],
  paid: ['shipped', 'cancelled'],
  shipped: ['delivered'],
  delivered: [],
  cancelled: [],
};

const tokens = new Map(); // token → username
const reports = new Map(); // id → { readyAt, filter }
let nextReport = 1;
let orders = [];
let nextId = 1;

function seed(products) {
  const customers = ['Ana López', 'Luis Pérez', 'Marta Ruiz', 'Jorge Díaz', 'Sofía Vega', 'Pablo Cruz'];
  const statuses = ['pending', 'paid', 'shipped', 'delivered', 'cancelled', 'paid'];
  orders = [];
  nextId = 1;
  for (let i = 0; i < 12; i++) {
    const product = products[i % products.length];
    const quantity = (i % 3) + 1;
    orders.push({
      id: nextId++,
      customer: customers[i % customers.length],
      zip: String(10000 + i * 1111).padStart(5, '0'),
      products: [{ id: product.id, quantity }],
      total: product.price * quantity,
      status: statuses[i % statuses.length],
      notes: '',
    });
  }
}

function validateOrder(data, products) {
  if (!data || typeof data !== 'object') return 'The body must be valid JSON';
  if (typeof data.customer !== 'string' || data.customer.trim().length < 2 || data.customer.length > 50)
    return 'Customer must be between 2 and 50 characters';
  if (typeof data.zip !== 'string' || !/^\d{5}$/.test(data.zip)) return 'Zip code must have 5 digits';
  if (!Array.isArray(data.products) || data.products.length === 0) return 'The order needs at least one product';
  for (const line of data.products) {
    if (!products.some((p) => p.id === line?.id)) return `Product ${line?.id} does not exist`;
    if (!Number.isInteger(line.quantity) || line.quantity < 1 || line.quantity > 10)
      return 'Quantity must be an integer between 1 and 10';
  }
  return null;
}

function userFromToken(req) {
  const header = req.headers.authorization ?? '';
  const [type, token] = header.split(' ');
  return type === 'Bearer' ? tokens.get(token) : undefined;
}

/**
 * Handles /api/login, /api/orders and /api/reports. Returns true if it handled the route.
 */
export async function handleOrders(req, res, url, { json, readBody, products }) {
  const parts = url.pathname.split('/').filter(Boolean); // ['api', 'orders', '3', 'notes']
  const resource = parts[1];

  if (resource === 'login' && req.method === 'POST') {
    const data = await readBody(req);
    const username = data?.username;
    if (!(username in USERS) || data?.password !== PASSWORD) {
      json(res, 401, { error: 'Invalid username or password' });
      return true;
    }
    if (USERS[username] === 'locked') {
      json(res, 403, { error: 'This user is locked' });
      return true;
    }
    const token = 'tk-' + randomBytes(12).toString('hex');
    tokens.set(token, username);
    json(res, 200, { token, username });
    return true;
  }

  if (resource !== 'orders' && resource !== 'reports') return false;
  if (orders.length === 0) seed(products);

  if (!userFromToken(req)) {
    json(res, 401, { error: 'Invalid or missing token' });
    return true;
  }

  if (resource === 'reports') {
    const reportId = parts[2] ? Number(parts[2]) : undefined;
    if (req.method === 'POST' && reportId === undefined) {
      const data = (await readBody(req)) ?? {};
      if (data.status !== undefined && !STATUSES.includes(data.status)) {
        json(res, 400, { error: `Invalid status. Use one of: ${STATUSES.join(', ')}` });
        return true;
      }
      const id = nextReport++;
      reports.set(id, { readyAt: Date.now() + 1500, filter: data.status });
      json(res, 202, { id, status: 'processing' });
      return true;
    }
    if (req.method === 'GET' && reportId !== undefined) {
      const report = reports.get(reportId);
      if (!report) {
        json(res, 404, { error: 'Report not found' });
        return true;
      }
      if (Date.now() < report.readyAt) {
        json(res, 200, { id: reportId, status: 'processing' });
        return true;
      }
      const included = orders.filter((o) => !report.filter || o.status === report.filter);
      json(res, 200, {
        id: reportId,
        status: 'ready',
        result: { orders: included.length, total: included.reduce((s, o) => s + o.total, 0) },
      });
      return true;
    }
    json(res, 405, { error: 'Method not allowed' });
    return true;
  }

  const id = parts[2] ? Number(parts[2]) : undefined;
  const subresource = parts[3];
  const order = id === undefined ? undefined : orders.find((o) => o.id === id);

  if (req.method === 'GET' && id === undefined) {
    const status = url.searchParams.get('status');
    const customer = url.searchParams.get('customer')?.toLowerCase();
    const page = Math.max(1, Number(url.searchParams.get('page') ?? 1));
    const perPage = Math.min(50, Math.max(1, Number(url.searchParams.get('perPage') ?? 10)));
    const filtered = orders.filter(
      (o) => (!status || o.status === status) && (!customer || o.customer.toLowerCase().includes(customer)),
    );
    json(res, 200, {
      data: filtered.slice((page - 1) * perPage, page * perPage),
      page,
      perPage,
      total: filtered.length,
    });
    return true;
  }

  if (req.method === 'POST' && id === undefined) {
    const data = await readBody(req);
    const error = validateOrder(data, products);
    if (error) {
      json(res, 400, { error });
      return true;
    }
    const total = data.products.reduce(
      (sum, l) => sum + products.find((p) => p.id === l.id).price * l.quantity,
      0,
    );
    const created = {
      id: nextId++,
      customer: data.customer.trim(),
      zip: data.zip,
      products: data.products.map((l) => ({ id: l.id, quantity: l.quantity })),
      total,
      status: 'pending',
      notes: '',
    };
    orders.push(created);
    json(res, 201, created);
    return true;
  }

  if (id !== undefined && !order) {
    json(res, 404, { error: 'Order not found' });
    return true;
  }

  if (req.method === 'GET' && !subresource) {
    json(res, 200, order);
    return true;
  }

  if (req.method === 'PATCH' && !subresource) {
    const data = await readBody(req);
    if (!STATUSES.includes(data?.status)) {
      json(res, 400, { error: `Invalid status. Use one of: ${STATUSES.join(', ')}` });
      return true;
    }
    if (!TRANSITIONS[order.status].includes(data.status)) {
      json(res, 409, { error: `Transition not allowed: ${order.status} → ${data.status}` });
      return true;
    }
    order.status = data.status;
    json(res, 200, order);
    return true;
  }

  if (req.method === 'PUT' && subresource === 'notes') {
    const data = await readBody(req);
    if (typeof data?.notes !== 'string') {
      json(res, 400, { error: 'Notes must be text' });
      return true;
    }
    order.notes = data.notes;
    json(res, 200, order);
    return true;
  }

  if (req.method === 'DELETE' && !subresource) {
    if (!['pending', 'cancelled'].includes(order.status)) {
      json(res, 409, { error: 'Only pending or cancelled orders can be deleted' });
      return true;
    }
    orders = orders.filter((o) => o.id !== id);
    json(res, 204);
    return true;
  }

  json(res, 405, { error: 'Method not allowed' });
  return true;
}
