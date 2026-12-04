import { join } from 'node:path';

/** File where the M3.2 setup saves the session of the "standard" user. */
export const STANDARD_STATE = join(import.meta.dirname, '..', '..', '..', 'playwright', '.auth', 'standard.json');
