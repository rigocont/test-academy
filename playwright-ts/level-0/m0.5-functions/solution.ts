export function isValidEmail(email: string): boolean {
  const parts = email.split('@');
  if (parts.length !== 2) return false;
  const [user, domain] = parts;
  return user.length > 0 && domain.includes('.') && !domain.startsWith('.') && !domain.endsWith('.');
}

export function formatPrice(amount: number): string {
  return `$${amount.toLocaleString('en-US')} MXN`;
}

export function calculateTotal(prices: number[], discount: number = 0): number {
  let sum = 0;
  for (const price of prices) sum += price;
  return sum - (sum * discount) / 100;
}

export const testName = (module: string, testCase: string): string => {
  return `[${module}] ${testCase}`;
};

export function invalidEmails(emails: string[]): string[] {
  const invalid: string[] = [];
  for (const email of emails) {
    if (!isValidEmail(email)) invalid.push(email);
  }
  return invalid;
}
