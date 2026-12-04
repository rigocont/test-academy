import { z } from 'zod';

export const ErrorSchema = z.object({ error: z.string().min(1) }).strict();

export const OrderSchema = z
  .object({
    id: z.number().int().positive(),
    customer: z.string(),
    zip: z.string().regex(/^\d{5}$/),
    products: z
      .array(z.object({ id: z.number().int(), quantity: z.number().int().min(1).max(10) }).strict())
      .nonempty(),
    total: z.number().nonnegative(),
    status: z.enum(['pending', 'paid', 'shipped', 'delivered', 'cancelled']),
    notes: z.string(),
  })
  .strict();

export const OrdersPageSchema = z
  .object({
    data: z.array(OrderSchema),
    page: z.number().int().nonnegative(),
    perPage: z.number().int().nonnegative(),
    total: z.number().int().nonnegative(),
  })
  .strict();

export const ReportSchema = z.discriminatedUnion('status', [
  z.object({ id: z.number().int(), status: z.literal('processing') }).strict(),
  z
    .object({
      id: z.number().int(),
      status: z.literal('ready'),
      result: z.object({ orders: z.number().int().nonnegative(), total: z.number().nonnegative() }).strict(),
    })
    .strict(),
]);
