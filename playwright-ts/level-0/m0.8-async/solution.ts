export function fetchUser(id: number): Promise<{ id: number; name: string }> {
  return new Promise((resolve, reject) => {
    setTimeout(() => {
      if (id === 1) resolve({ id: 1, name: 'Ana López' });
      else reject(new Error('User not found'));
    }, 200);
  });
}

export async function greetUser(id: number): Promise<string> {
  const user = await fetchUser(id);
  return `Hello, ${user.name}`;
}

export async function fetchTwice(): Promise<string[]> {
  const first = await fetchUser(1);
  const second = await fetchUser(1);
  return [first.name, second.name];
}

export async function nameOrNothing(id: number): Promise<string> {
  try {
    const user = await fetchUser(id);
    return user.name;
  } catch {
    return 'No user';
  }
}

export async function waitUntil(condition: () => boolean, limitMs: number): Promise<boolean> {
  const start = Date.now();
  while (Date.now() - start < limitMs) {
    if (condition()) return true;
    await new Promise((r) => setTimeout(r, 50));
  }
  return condition();
}
