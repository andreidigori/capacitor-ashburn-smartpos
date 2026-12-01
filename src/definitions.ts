export interface AshburnSmartPosPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;
}
