import { expect, type APIResponse } from '@playwright/test';
import { ApiClient } from './ApiClient';
import type { Status, OrderFilters, NewOrder, Paged, Order } from './types';

export class OrdersClient extends ApiClient {
  list(filters: OrderFilters = {}): Promise<APIResponse> {
    const params: Record<string, string | number> = {};
    for (const [key, value] of Object.entries(filters)) {
      if (value !== undefined) params[key] = value;
    }
    return this.get('/api/orders', params);
  }

  getOne(id: number): Promise<APIResponse> {
    return this.get(`/api/orders/${id}`);
  }

  create(order: NewOrder): Promise<APIResponse> {
    return this.post('/api/orders', order);
  }

  changeStatus(id: number, status: Status): Promise<APIResponse> {
    return this.patch(`/api/orders/${id}`, { status });
  }

  updateNotes(id: number, notes: string): Promise<APIResponse> {
    return this.put(`/api/orders/${id}/notes`, { notes });
  }

  remove(id: number): Promise<APIResponse> {
    return this.delete(`/api/orders/${id}`);
  }

  async createOk(order: NewOrder): Promise<Order> {
    const response = await this.create(order);
    expect(response.status(), await response.text()).toBe(201);
    return response.json();
  }

  async listOk(filters: OrderFilters = {}): Promise<Paged<Order>> {
    const response = await this.list(filters);
    expect(response.status(), await response.text()).toBe(200);
    return response.json();
  }

  async changeStatusOk(id: number, status: Status): Promise<Order> {
    const response = await this.changeStatus(id, status);
    expect(response.status(), await response.text()).toBe(200);
    return response.json();
  }
}
