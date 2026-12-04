# capacitor-ashburn-smartpos

CapacitorJS wrapper for Ashburn SmartPOS (by TransLink.iQ).

## Install

To use npm

```bash
npm install capacitor-ashburn-smartpos
````

To use yarn

```bash
yarn add capacitor-ashburn-smartpos
```

Sync native files

```bash
npx cap sync
```

## API

<docgen-index>

* [`initialize(...)`](#initialize)
* [`closeDay(...)`](#closeday)
* [`closeDocument(...)`](#closedocument)
* [`getDeviceInfo()`](#getdeviceinfo)
* [`installment(...)`](#installment)
* [`isReadyForPayment()`](#isreadyforpayment)
* [`printPlaintext(...)`](#printplaintext)
* [`printReceiptCopy(...)`](#printreceiptcopy)
* [`printTotals(...)`](#printtotals)
* [`refund(...)`](#refund)
* [`sale(...)`](#sale)
* [`setApplicationMode(...)`](#setapplicationmode)
* [`getTransactionStatus(...)`](#gettransactionstatus)
* [`cancel(...)`](#cancel)
* [Interfaces](#interfaces)
* [Type Aliases](#type-aliases)
* [Enums](#enums)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### initialize(...)

```typescript
initialize(options: { debug?: boolean; }) => Promise<void>
```

| Param         | Type                              |
| ------------- | --------------------------------- |
| **`options`** | <code>{ debug?: boolean; }</code> |

--------------------


### closeDay(...)

```typescript
closeDay(options: CloseDayOptions) => Promise<SuccessResult>
```

| Param         | Type                                                        |
| ------------- | ----------------------------------------------------------- |
| **`options`** | <code><a href="#closedayoptions">CloseDayOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#successresult">SuccessResult</a>&gt;</code>

--------------------


### closeDocument(...)

```typescript
closeDocument(options: CloseDocumentOptions) => Promise<CloseDocumentResult>
```

| Param         | Type                                                                  |
| ------------- | --------------------------------------------------------------------- |
| **`options`** | <code><a href="#closedocumentoptions">CloseDocumentOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#closedocumentresult">CloseDocumentResult</a>&gt;</code>

--------------------


### getDeviceInfo()

```typescript
getDeviceInfo() => Promise<DeviceInfoResult>
```

**Returns:** <code>Promise&lt;<a href="#deviceinforesult">DeviceInfoResult</a>&gt;</code>

--------------------


### installment(...)

```typescript
installment(options: InstallmentOptions) => Promise<InstallmentResult>
```

| Param         | Type                                                              |
| ------------- | ----------------------------------------------------------------- |
| **`options`** | <code><a href="#installmentoptions">InstallmentOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#saleresult">SaleResult</a>&gt;</code>

--------------------


### isReadyForPayment()

```typescript
isReadyForPayment() => Promise<SuccessResult>
```

**Returns:** <code>Promise&lt;<a href="#successresult">SuccessResult</a>&gt;</code>

--------------------


### printPlaintext(...)

```typescript
printPlaintext(options: PrintPlaintextOptions) => Promise<SuccessResult>
```

| Param         | Type                                                                    |
| ------------- | ----------------------------------------------------------------------- |
| **`options`** | <code><a href="#printplaintextoptions">PrintPlaintextOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#successresult">SuccessResult</a>&gt;</code>

--------------------


### printReceiptCopy(...)

```typescript
printReceiptCopy(options: PrintReceiptCopyOptions) => Promise<SuccessResult>
```

| Param         | Type                                                                        |
| ------------- | --------------------------------------------------------------------------- |
| **`options`** | <code><a href="#printreceiptcopyoptions">PrintReceiptCopyOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#successresult">SuccessResult</a>&gt;</code>

--------------------


### printTotals(...)

```typescript
printTotals(options: PrintTotalsOptions) => Promise<SuccessResult>
```

| Param         | Type                                                              |
| ------------- | ----------------------------------------------------------------- |
| **`options`** | <code><a href="#printtotalsoptions">PrintTotalsOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#successresult">SuccessResult</a>&gt;</code>

--------------------


### refund(...)

```typescript
refund(options: RefundOptions) => Promise<RefundResult>
```

| Param         | Type                                                    |
| ------------- | ------------------------------------------------------- |
| **`options`** | <code><a href="#refundoptions">RefundOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#refundresult">RefundResult</a>&gt;</code>

--------------------


### sale(...)

```typescript
sale(options: SaleOptions) => Promise<SaleResult>
```

| Param         | Type                                                |
| ------------- | --------------------------------------------------- |
| **`options`** | <code><a href="#saleoptions">SaleOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#saleresult">SaleResult</a>&gt;</code>

--------------------


### setApplicationMode(...)

```typescript
setApplicationMode(options: SetApplicationModeOptions) => Promise<SetApplicationModeResult>
```

| Param         | Type                                                                            |
| ------------- | ------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#setapplicationmodeoptions">SetApplicationModeOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#setapplicationmoderesult">SetApplicationModeResult</a>&gt;</code>

--------------------


### getTransactionStatus(...)

```typescript
getTransactionStatus(options: GetTransactionStatusOptions) => Promise<TransactionStatusResult>
```

| Param         | Type                                                                                |
| ------------- | ----------------------------------------------------------------------------------- |
| **`options`** | <code><a href="#gettransactionstatusoptions">GetTransactionStatusOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#transactionstatusresult">TransactionStatusResult</a>&gt;</code>

--------------------


### cancel(...)

```typescript
cancel(options: CancelOptions) => Promise<CancelResult>
```

| Param         | Type                                                    |
| ------------- | ------------------------------------------------------- |
| **`options`** | <code><a href="#canceloptions">CancelOptions</a></code> |

**Returns:** <code>Promise&lt;<a href="#cancelresult">CancelResult</a>&gt;</code>

--------------------


### Interfaces


#### SuccessResult

| Prop          | Type              |
| ------------- | ----------------- |
| **`success`** | <code>true</code> |


#### CloseDayOptions

| Prop               | Type                |
| ------------------ | ------------------- |
| **`operationId`**  | <code>string</code> |
| **`operatorName`** | <code>string</code> |


#### CloseDocumentResult

| Prop                  | Type                  |
| --------------------- | --------------------- |
| **`receiptTextList`** | <code>string[]</code> |


#### CloseDocumentOptions

| Prop               | Type                  |
| ------------------ | --------------------- |
| **`documentNr`**   | <code>string</code>   |
| **`operationIds`** | <code>string[]</code> |


#### DeviceInfoResult

| Prop                  | Type                | Description                   |
| --------------------- | ------------------- | ----------------------------- |
| **`alias`**           | <code>string</code> |                               |
| **`applicationMode`** | <code>string</code> |                               |
| **`deviceSerialNo`**  | <code>string</code> |                               |
| **`lastEOD`**         | <code>string</code> | Format: yyyy-MM-dd'T'HH:mm:ss |
| **`scheduledEOD`**    | <code>string</code> | Format: yyyy-MM-dd'T'HH:mm:ss |
| **`merchantName`**    | <code>string</code> |                               |
| **`merchantRegNum`**  | <code>string</code> |                               |
| **`shopName`**        | <code>string</code> |                               |
| **`address`**         | <code>string</code> |                               |
| **`city`**            | <code>string</code> |                               |


#### SaleResult

| Prop             | Type               |
| ---------------- | ------------------ |
| **`cvmApplied`** | <code>CVM[]</code> |


#### InstallmentOptions

| Prop                          | Type                |
| ----------------------------- | ------------------- |
| **`amount`**                  | <code>number</code> |
| **`currencyCode`**            | <code>string</code> |
| **`documentNr`**              | <code>string</code> |
| **`installmentPaymentCount`** | <code>number</code> |
| **`installmentProvider`**     | <code>string</code> |


#### PrintPlaintextOptions

| Prop       | Type                |
| ---------- | ------------------- |
| **`text`** | <code>string</code> |


#### PrintReceiptCopyOptions

| Prop              | Type                |
| ----------------- | ------------------- |
| **`operationId`** | <code>string</code> |


#### PrintTotalsOptions

| Prop               | Type                |
| ------------------ | ------------------- |
| **`operationId`**  | <code>string</code> |
| **`operatorName`** | <code>string</code> |


#### RefundResult

| Prop             | Type                |
| ---------------- | ------------------- |
| **`actionCode`** | <code>string</code> |


#### RefundOptions

| Prop               | Type                | Description                   |
| ------------------ | ------------------- | ----------------------------- |
| **`refundAmount`** | <code>number</code> |                               |
| **`currencyCode`** | <code>string</code> |                               |
| **`documentNr`**   | <code>string</code> |                               |
| **`stan`**         | <code>string</code> |                               |
| **`date`**         | <code>string</code> | Format: yyyy-MM-dd'T'HH:mm:ss |
| **`rrn`**          | <code>string</code> |                               |


#### SaleOptions

| Prop               | Type                |
| ------------------ | ------------------- |
| **`amount`**       | <code>number</code> |
| **`currencyCode`** | <code>string</code> |
| **`documentNr`**   | <code>string</code> |


#### SetApplicationModeResult

| Prop       | Type                |
| ---------- | ------------------- |
| **`mode`** | <code>string</code> |


#### SetApplicationModeOptions

| Prop         | Type                |
| ------------ | ------------------- |
| **`mode`**   | <code>string</code> |
| **`apiKey`** | <code>string</code> |


#### TransactionStatusResult

| Prop                   | Type                |
| ---------------------- | ------------------- |
| **`operationId`**      | <code>string</code> |
| **`cryptogram`**       | <code>string</code> |
| **`documentNr`**       | <code>string</code> |
| **`amountAuthorized`** | <code>number</code> |
| **`amountAdditional`** | <code>number</code> |
| **`authCode`**         | <code>string</code> |
| **`rrn`**              | <code>string</code> |
| **`stan`**             | <code>string</code> |
| **`cardType`**         | <code>string</code> |
| **`state`**            | <code>string</code> |


#### GetTransactionStatusOptions

| Prop              | Type                |
| ----------------- | ------------------- |
| **`operationId`** | <code>string</code> |
| **`documentNr`**  | <code>string</code> |
| **`cryptogram`**  | <code>string</code> |


#### CancelResult

| Prop              | Type                |
| ----------------- | ------------------- |
| **`receiptText`** | <code>string</code> |


#### CancelOptions

| Prop                    | Type                |
| ----------------------- | ------------------- |
| **`operationId`**       | <code>string</code> |
| **`partialVoidAmount`** | <code>number</code> |


### Type Aliases


#### InstallmentResult

<code><a href="#saleresult">SaleResult</a></code>


### Enums


#### CVM

| Members            | Value                       |
| ------------------ | --------------------------- |
| **`UNKNOWN`**      | <code>'UNKNOWN'</code>      |
| **`NONE`**         | <code>'NONE'</code>         |
| **`OFFLINE_PIN`**  | <code>'OFFLINE_PIN'</code>  |
| **`ONLINE_PIN`**   | <code>'ONLINE_PIN'</code>   |
| **`SIGNATURE`**    | <code>'SIGNATURE'</code>    |
| **`OTHER`**        | <code>'OTHER'</code>        |
| **`PHONE_NUMBER`** | <code>'PHONE_NUMBER'</code> |
| **`ID_CARD`**      | <code>'ID_CARD'</code>      |
| **`MOBILE`**       | <code>'MOBILE'</code>       |

</docgen-api>
