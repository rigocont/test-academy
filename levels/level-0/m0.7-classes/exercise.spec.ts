import { test, expect } from '@playwright/test';
import { Cart, User } from './exercise';

test.describe('Cart', () => {
  let cart: Cart;

  // beforeEach runs before each test: each one starts with a new cart.
  test.beforeEach(() => {
    cart = new Cart();
  });

  test('starts empty', () => {
    expect(cart.totalQuantity()).toBe(0);
    expect(cart.total()).toBe(0);
  });

  test('adding the same product increases the quantity', () => {
    cart.add('Thermal mug', 249);
    cart.add('Thermal mug', 249);
    expect(cart.list()).toEqual([{ name: 'Thermal mug', price: 249, quantity: 2 }]);
  });

  test('calculates quantity and total', () => {
    cart.add('Thermal mug', 249);
    cart.add('Thermal mug', 249);
    cart.add('Notebook', 99);
    expect(cart.totalQuantity()).toBe(3);
    expect(cart.total()).toBe(597);
  });

  test('remove deletes every unit of the product', () => {
    cart.add('Thermal mug', 249);
    cart.add('Notebook', 99);
    cart.remove('Thermal mug');
    expect(cart.list().map((i) => i.name)).toEqual(['Notebook']);
  });

  test('empty leaves the cart at zero', () => {
    cart.add('Thermal mug', 249);
    cart.empty();
    expect(cart.totalQuantity()).toBe(0);
  });
});

test.describe('User', () => {
  test('logs in with the correct password', () => {
    const u = new User('standard', 'secret123');
    expect(u.canLogIn('secret123')).toBe(true);
    expect(u.canLogIn('other')).toBe(false);
  });

  test('a locked user cannot log in', () => {
    const u = new User('locked', 'secret123');
    u.lock();
    expect(u.locked).toBe(true);
    expect(u.canLogIn('secret123')).toBe(false);
  });
});
