import { z } from 'zod';

// M3.5 Contract schemas with zod.
// A schema describes the SHAPE of a response. If the backend changes a field,
// the test fails with a message that says exactly which field changed.
// Documentation: https://zod.dev

// Already complete as an example:
export const ErrorSchema = z.object({ error: z.string().min(1) }).strict();

// TODO: describe an order. Fields: id (positive integer), customer (text), zip (5 digits),
//       products (non-empty array of { id: integer, quantity: integer 1-10 }), total (number >= 0),
//       status (one of: pending, paid, shipped, delivered, cancelled), notes (text).
//       Use .strict() so a new, unexpected field is also detected.
export const OrderSchema = z.never();

// TODO: describe a page of orders: { data: OrderSchema[], page, perPage, total } (integers >= 0).
export const OrdersPageSchema = z.never();

// TODO: describe a report. While processing: { id, status: 'processing' }.
//       When it finishes: { id, status: 'ready', result: { orders, total } }.
//       Hint: z.discriminatedUnion('status', [ ... ])
export const ReportSchema = z.never();
