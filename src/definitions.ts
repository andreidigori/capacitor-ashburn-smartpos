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

export interface Currency {
  code: string;
  name: string;
  title?: string;
}

export interface FiscalItem {
  amount: number;
  vat?: number;
}

/* Options */

export interface CloseDayOptions {
  operationId: string;
  operatorName: string;
  skipReceiptPrint?: boolean;
}

export interface CloseDocumentOptions extends ReceiptPrintOptions {
  documentNr: string;
  operationIds: string[];
  fiscalOperationIds?: string[];
}

export interface InstallmentOptions extends ReceiptPrintOptions {
  amount: number;
  currencyCode: string;
  documentNr: string;
  installmentPaymentCount?: number;
  installmentProvider?: string;
  ecrData?: string;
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
  ecrData?: string;
}

export interface SaleOptions extends ReceiptPrintOptions {
  amount: number;
  currencyCode: string;
  documentNr: string;
  cashbackAmount?: number;
  ecrData?: string;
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

export interface FiscalizeOptions {
  documentNr: string;
  type: string;
  items?: FiscalItem[];
  exciseId?: string;
}

export interface GetFiscalizeStatusOptions {
  documentNr: string;
}

/* Results */

export interface CloseDayResult {
  receiptTextList: string[];
}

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
  availableOperations?: string[];
  availableCurrencies?: Currency[];
}

export interface CancelResult {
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
  receiptText?: string;
}

export interface RefundResult extends CancelResult {
  actionCode: string;
  tranSourceMedia: string;
  authCenterName: string;
  ecrData: string;
  text: string;
}

export interface InstallmentResult extends RefundResult {
  cvmApplied: CVM[];
}

export interface SaleResult extends InstallmentResult {
  cardPan: string;
  cardName: string;
  additionalAmounts: string[];
  dccResult: string;
}

export interface TransactionStatusResult extends InstallmentResult {
  receiptText: string;
  maskedPan: string;
  cardName: string;
  amountsAdditional: string[];
  dccResult: string;
}

export interface SetApplicationModeResult {
  mode: ApplicationMode;
}

export interface FiscalizeResult {
  fiscalOperationId: string;
  amountFiscalized: number;
  documentNr: string;
  success: boolean;
  text?: string;
  receiptNr?: string;
  operationId?: string;
  exciseId?: string;
  exciseTitle?: string;
  vats?: string;
  date?: string;
  reportNr?: string;
  tin?: string;
  fiscalModuleId?: string;
  signature?: string;
}

export type GetFiscalizeStatusResult = FiscalizeResult;

/* Plugin */

export interface AshburnSmartPosPlugin {
  initialize(options: { debug?: boolean; }): Promise<void>;
  closeDay(options: CloseDayOptions): Promise<CloseDayResult>;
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
  balanceInquiry(): Promise<SuccessResult>;
  fiscalize(options: FiscalizeOptions): Promise<FiscalizeResult>;
  getFiscalizeStatus(options: GetFiscalizeStatusOptions): Promise<GetFiscalizeStatusResult>;
  closeFiscalReport(): Promise<SuccessResult>;
  registerFiscalReports(): Promise<SuccessResult>;
}
