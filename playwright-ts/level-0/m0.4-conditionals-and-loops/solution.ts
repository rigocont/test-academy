export function classifyStatus(code: number): string {
  if (code >= 200 && code <= 299) return 'success';
  if (code >= 300 && code <= 399) return 'redirect';
  if (code >= 400 && code <= 499) return 'client-error';
  if (code >= 500 && code <= 599) return 'server-error';
  return 'unknown';
}

export function isValidAge(age: number): boolean {
  return age >= 18 && age <= 99;
}

export function countPassed(results: string[]): number {
  let passed = 0;
  for (const result of results) {
    if (result === 'passed') passed++;
  }
  return passed;
}

export function browserName(project: string): string {
  switch (project) {
    case 'chromium':
      return 'Chrome';
    case 'firefox':
      return 'Firefox';
    case 'webkit':
      return 'Safari';
    default:
      return 'Not supported';
  }
}

export function generateCases(count: number): string[] {
  const cases: string[] = [];
  for (let i = 1; i <= count; i++) {
    cases.push(`Case ${i}`);
  }
  return cases;
}
