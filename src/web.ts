import { WebPlugin } from '@capacitor/core';

import type { AshburnSmartPosPlugin } from './definitions';

export class AshburnSmartPosWeb extends WebPlugin implements AshburnSmartPosPlugin {
  async echo(options: { value: string }): Promise<{ value: string }> {
    console.log('ECHO', options);
    return options;
  }
}
