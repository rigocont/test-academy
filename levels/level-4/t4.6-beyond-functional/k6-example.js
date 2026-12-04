// T4.6 Load test with k6 against the practice store.
// Requires k6 (https://grafana.com/docs/k6/latest/set-up/install-k6/). It does not run with Playwright.
//   npm run app            (in another terminal)
//   k6 run levels/level-4/t4.6-beyond-functional/k6-example.js
//   k6 run -e BASE_URL=http://localhost:3100 ...   for another port

import http from 'k6/http';
import { check, sleep } from 'k6';

const BASE_URL = __ENV.BASE_URL || 'http://localhost:3000';

export const options = {
  scenarios: {
    load: {
      executor: 'ramping-vus',
      stages: [
        { duration: '10s', target: 10 }, // ramps up to 10 virtual users
        { duration: '20s', target: 10 }, // holds
        { duration: '5s', target: 0 }, // ramps down
      ],
    },
  },
  // If a threshold is not met, k6 ends with an error code (works as a quality gate in CI).
  thresholds: {
    http_req_failed: ['rate<0.01'], // less than 1 % errors
    'http_req_duration{route:orders}': ['p(95)<300'], // p95 of orders under 300 ms
    'http_req_duration{route:products}': ['p(95)<300'], // products has a 600 ms delay: this one FAILS on purpose
  },
};

// Runs once before the load: gets a token for all the virtual users.
export function setup() {
  const response = http.post(`${BASE_URL}/api/login`, JSON.stringify({ username: 'standard', password: 'secret123' }), {
    headers: { 'Content-Type': 'application/json' },
  });
  check(response, { 'login 200': (r) => r.status === 200 });
  return { token: response.json('token') };
}

export default function ({ token }) {
  const headers = { Authorization: `Bearer ${token}`, 'Content-Type': 'application/json' };

  const products = http.get(`${BASE_URL}/api/products`, { tags: { route: 'products' } });
  check(products, { 'products 200': (r) => r.status === 200 });

  const orders = http.get(`${BASE_URL}/api/orders?perPage=5`, { headers, tags: { route: 'orders' } });
  check(orders, { 'orders 200': (r) => r.status === 200 });

  sleep(1); // the user's "think" time
}
