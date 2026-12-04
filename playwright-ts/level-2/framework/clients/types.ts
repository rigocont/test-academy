// Types for the practice store's API. Already complete.

export type Status = 'pending' | 'paid' | 'shipped' | 'delivered' | 'cancelled';

export interface OrderLine {
  id: number;
  quantity: number;
}

export interface NewOrder {
  customer: string;
  zip: string;
  products: OrderLine[];
}

export interface Order extends NewOrder {
  id: number;
  total: number;
  status: Status;
  notes: string;
}

/** One page of a paginated list. */
export interface Paged<T> {
  data: T[];
  page: number;
  perPage: number;
  total: number;
}

export interface OrderFilters {
  status?: Status;
  customer?: string;
  page?: number;
  perPage?: number;
}

export interface ApiError {
  error: string;
}
