export interface ProductRow {
  id: number;
  name: string;
  price: number;
  category: string;
}

export function readCsv(text: string): ProductRow[] {
  const [header, ...lines] = text
    .split(/\r?\n/)
    .map((l) => l.trim())
    .filter(Boolean);
  const columns = header.split(',').map((c) => c.trim());
  return lines.map((line) => {
    const values = line.split(',').map((v) => v.trim());
    const row: Record<string, string> = {};
    columns.forEach((column, i) => (row[column] = values[i]));
    return { id: Number(row.id), name: row.name, price: Number(row.price), category: row.category };
  });
}

export function groupByCategory(products: ProductRow[]): Map<string, ProductRow[]> {
  const groups = new Map<string, ProductRow[]>();
  for (const p of products) {
    const group = groups.get(p.category) ?? [];
    group.push(p);
    groups.set(p.category, group);
  }
  return groups;
}

export function uniqueCategories(products: ProductRow[]): string[] {
  return [...new Set(products.map((p) => p.category))];
}

export function duplicateIds(ids: number[]): number[] {
  const seen = new Set<number>();
  const repeated = new Set<number>();
  for (const id of ids) {
    if (seen.has(id)) repeated.add(id);
    seen.add(id);
  }
  return [...repeated].sort((a, b) => a - b);
}

export function priceDifferences(expected: ProductRow[], received: ProductRow[]): string[] {
  const byId = new Map(received.map((r) => [r.id, r]));
  const differences: string[] = [];
  for (const e of expected) {
    const r = byId.get(e.id);
    if (!r) differences.push(`${e.name}: not found`);
    else if (r.price !== e.price) differences.push(`${e.name}: expected ${e.price}, received ${r.price}`);
  }
  return differences;
}
