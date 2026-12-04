/// <reference types="@capacitor/cli" />

declare module '@capacitor/cli' {
  export interface PluginsConfig {
    AshburnSmartPos?: {
      /**
       * Auto initialize on app load
       *
       * @default true
       */
      initializeOnLoad?: boolean;
    };
  }
}

/* Utils */

export enum ApplicationMode {
  STANDALONE = 'STANDALONE',
  ECR = 'ECR',
}

export enum CVM {
  UNKNOWN = 'UNKNOWN',
  NONE = 'NONE',
  OFFLINE_PIN = 'OFFLINE_PIN',
  ONLINE_PIN = 'ONLINE_PIN',
  SIGNATURE = 'SIGNATURE',
  OTHER = 'OTHER',
  PHONE_NUMBER = 'PHONE_NUMBER',
  ID_CARD = 'ID_CARD',
  MOBILE = 'MOBILE',
}

export interface ReceiptPrintOptions {
  skipReceiptPrint?: boolean;
  skipCustomerReceiptPrint?: boolean;
}

export interface SuccessResult {
  success: true;
}

/* Options */

export interface CloseDayOptions {
  operationId: string;
  operatorName: string;
}

export interface CloseDocumentOptions extends ReceiptPrintOptions {
  documentNr: string;
  operationIds: string[];
}

export interface InstallmentOptions extends ReceiptPrintOptions {
  amount: number;
  currencyCode: string;
  documentNr: string;
  installmentPaymentCount?: number;
  installmentProvider?: string;
}

export interface PrintPlaintextOptions {
  text: string;
}

export interface PrintReceiptCopyOptions {
  operationId: string;
}

export interface PrintTotalsOptions {
  operationId: string;
  operatorName: string;
}

export interface RefundOptions extends ReceiptPrintOptions {
  refundAmount: number;
  currencyCode: string;
  documentNr: string;
  stan?: string;
  /** Format: yyyy-MM-dd'T'HH:mm:ss */
  date?: string;
  rrn?: string;
}

export interface SaleOptions extends ReceiptPrintOptions {
  amount: number;
  currencyCode: string;
  documentNr: string;
}

export interface SetApplicationModeOptions {
  mode: ApplicationMode;
  apiKey: string;
}

export interface GetTransactionStatusOptions {
  operationId: string;
  documentNr?: string;
  cryptogram?: string;
}

export interface CancelOptions extends ReceiptPrintOptions {
  operationId: string;
  partialVoidAmount?: number;
}

/* Results */

export interface CloseDocumentResult {
  receiptTextList: string[];
}

export interface DeviceInfoResult {
  alias: string;
  applicationMode: ApplicationMode;
  deviceSerialNo: string;
  /** Format: yyyy-MM-dd'T'HH:mm:ss */
  lastEOD?: string;
  /** Format: yyyy-MM-dd'T'HH:mm:ss */
  scheduledEOD?: string;
  merchantName?: string;
  merchantRegNum?: string;
  shopName?: string;
  address?: string;
  city?: string;
}

export interface TransactionStatusResult {
  operationId: string;
  cryptogram?: string;
  documentNr: string;
  amountAuthorized: number;
  amountAdditional?: number;
  authCode?: string;
  rrn?: string;
  stan?: string;
  cardType?: string;
  state: string;
}

export interface CancelResult extends TransactionStatusResult {
  receiptText?: string;
}

export interface RefundResult extends CancelResult {
  actionCode: string;
}

export interface SaleResult extends RefundResult {
  cvmApplied: CVM[];
}

export type InstallmentResult = SaleResult;

export interface SetApplicationModeResult {
  mode: ApplicationMode;
}

/* Plugin */

export interface AshburnSmartPosPlugin {
  initialize(options: { debug?: boolean; }): Promise<void>;
  closeDay(options: CloseDayOptions): Promise<SuccessResult>;
  closeDocument(options: CloseDocumentOptions): Promise<CloseDocumentResult>;
  getDeviceInfo(): Promise<DeviceInfoResult>;
  installment(options: InstallmentOptions): Promise<InstallmentResult>;
  isReadyForPayment(): Promise<SuccessResult>;
  printPlaintext(options: PrintPlaintextOptions): Promise<SuccessResult>;
  printReceiptCopy(options: PrintReceiptCopyOptions): Promise<SuccessResult>;
  printTotals(options: PrintTotalsOptions): Promise<SuccessResult>;
  refund(options: RefundOptions): Promise<RefundResult>;
  sale(options: SaleOptions): Promise<SaleResult>;
  setApplicationMode(options: SetApplicationModeOptions): Promise<SetApplicationModeResult>;
  getTransactionStatus(options: GetTransactionStatusOptions): Promise<TransactionStatusResult>;
  cancel(options: CancelOptions): Promise<CancelResult>;
}
