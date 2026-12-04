import type { APIResponse } from '@playwright/test';
import { ApiClient } from './ApiClient';
import type { Status, OrderFilters, NewOrder, Paged, Order } from './types';
import { unsolved } from '../support';

// M2.12: complete this API client.
// The methods that return APIResponse do not check anything: that way tests can check errors.
// The methods ending in "Ok" check the expected code and return the body already typed.

export class OrdersClient extends ApiClient {
  list(filters: OrderFilters = {}): Promise<APIResponse> {
    return unsolved('OrdersClient.list: GET /api/orders with the filters as query params');
  }

  getOne(id: number): Promise<APIResponse> {
    return unsolved('OrdersClient.getOne');
  }

  create(order: NewOrder): Promise<APIResponse> {
    return unsolved('OrdersClient.create');
  }

  changeStatus(id: number, status: Status): Promise<APIResponse> {
    return unsolved('OrdersClient.changeStatus: PATCH /api/orders/:id');
  }

  updateNotes(id: number, notes: string): Promise<APIResponse> {
    return unsolved('OrdersClient.updateNotes: PUT /api/orders/:id/notes');
  }

  remove(id: number): Promise<APIResponse> {
    return unsolved('OrdersClient.remove');
  }

  /** Creates the order, checks 201 and returns the created order. */
  async createOk(order: NewOrder): Promise<Order> {
    return unsolved('OrdersClient.createOk');
  }

  /** Lists, checks 200 and returns the page. */
  async listOk(filters: OrderFilters = {}): Promise<Paged<Order>> {
    return unsolved('OrdersClient.listOk');
  }

  /** Changes the status, checks 200 and returns the updated order. */
  async changeStatusOk(id: number, status: Status): Promise<Order> {
    return unsolved('OrdersClient.changeStatusOk');
  }
}
