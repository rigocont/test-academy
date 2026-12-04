import { test, expect } from '@playwright/test';
import { OrderBuilder, UsersRepository, retry } from './exercise';

test.describe('OrderBuilder', () => {
  test('uses default values and chains', () => {
    const order = new OrderBuilder().withProduct(4, 2).build();
    expect(order).toEqual({ customer: 'QA Customer', zip: '06600', products: [{ id: 4, quantity: 2 }] });
  });

  test('adds up quantities of the same product', () => {
    const order = new OrderBuilder().forCustomer('Ana').withZip('01000').withProduct(1).withProduct(1, 3).withProduct(2).build();
    expect(order).toEqual({ customer: 'Ana', zip: '01000', products: [{ id: 1, quantity: 4 }, { id: 2, quantity: 1 }] });
  });

  test('with no products it throws an error', () => {
    expect(() => new OrderBuilder().build()).toThrow('The order needs at least one product');
  });

  test('build returns independent copies', () => {
    const builder = new OrderBuilder().withProduct(1);
    const a = builder.build();
    a.products[0].quantity = 99;
    expect(builder.build().products[0].quantity).toBe(1);
  });
});

test.describe('retry', () => {
  test('returns the value when an attempt works', async () => {
    let calls = 0;
    const value = await retry(async () => {
      calls++;
      if (calls < 3) throw new Error(`failure ${calls}`);
      return 'ok';
    }, 3);
    expect(value).toBe('ok');
    expect(calls).toBe(3);
  });

  test('throws the last error if all of them fail', async () => {
    let calls = 0;
    await expect(
      retry(async () => {
        calls++;
        throw new Error(`failure ${calls}`);
      }, 2),
    ).rejects.toThrow('failure 2');
    expect(calls).toBe(2);
  });
});

test.describe('Generic repository', () => {
  test('saves, gets and lists', () => {
    const repo = new UsersRepository();
    repo.save({ id: 1, email: 'ana@example.com' });
    repo.save({ id: 2, email: 'luis@example.com' });
    expect(repo.get(2)?.email).toBe('luis@example.com');
    expect(repo.all()).toHaveLength(2);
  });

  test('validates with the subclass rule', () => {
    const repo = new UsersRepository();
    expect(() => repo.save({ id: 3, email: 'no-at-sign' })).toThrow('Invalid email: no-at-sign');
    expect(repo.all()).toHaveLength(0);
  });
});
