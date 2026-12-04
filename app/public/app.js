// Functions shared by the store pages.
const Store = {
  user() { return localStorage.getItem('username'); },
  token() { return localStorage.getItem('token'); },
  requireSession() { if (!this.user()) location.href = '/'; },
  cart() { return JSON.parse(localStorage.getItem('cart') ?? '[]'); },
  saveCart(items) { localStorage.setItem('cart', JSON.stringify(items)); this.renderCount(); },
  add(product) {
    const items = this.cart();
    const existing = items.find((i) => i.id === product.id);
    if (existing) existing.quantity += 1; else items.push({ ...product, quantity: 1 });
    this.saveCart(items);
  },
  remove(id) { this.saveCart(this.cart().filter((i) => i.id !== id)); },
  totalQuantity() { return this.cart().reduce((s, i) => s + i.quantity, 0); },
  total() { return this.cart().reduce((s, i) => s + i.price * i.quantity, 0); },
  price(n) { return '$' + n.toLocaleString('en-US') + ' MXN'; },
  renderCount() {
    const c = document.querySelector('[data-testid="cart-count"]');
    if (c) c.textContent = String(this.totalQuantity());
  },
  logOut() { localStorage.clear(); location.href = '/'; },
};

function header() {
  const h = document.createElement('header');
  h.innerHTML = `
    <strong>QA Store</strong>
    <nav aria-label="Main">
      <a href="/products.html">Products</a>
      <a href="/orders.html">Orders</a>
      <a href="/reports.html">Reports</a>
      <a href="/tools.html">Tools</a>
      <a href="/cart.html">Cart <span class="counter" data-testid="cart-count">0</span></a>
      <span data-testid="current-user">${Store.user() ?? ''}</span>
      <button class="secondary" type="button" id="log-out">Log out</button>
    </nav>`;
  document.body.prepend(h);
  h.querySelector('#log-out').addEventListener('click', () => Store.logOut());
  Store.renderCount();
}
