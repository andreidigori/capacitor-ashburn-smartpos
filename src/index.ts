import { registerPlugin } from '@capacitor/core';

import type { AshburnSmartPosPlugin } from './definitions';

const AshburnSmartPos = registerPlugin<AshburnSmartPosPlugin>('AshburnSmartPos', {
  web: () => import('./web').then((m) => new m.AshburnSmartPosWeb()),
});

export * from './definitions';
export { AshburnSmartPos };
