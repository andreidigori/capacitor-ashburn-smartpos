package com.getcapacitor.community.ashburnsmartpos;

import android.util.Log;

import androidx.activity.result.ActivityResult;
import androidx.annotation.NonNull;

import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.ActivityCallback;
import com.getcapacitor.annotation.CapacitorPlugin;

import org.json.JSONException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.function.Function;

import eu.ashburn.smartpos.api.BuildConfig;
import eu.ashburn.smartpos.api.EFTRequestFactory;
import eu.ashburn.smartpos.api.EFTResponseFactory;
import eu.ashburn.smartpos.api.Response;
import eu.ashburn.smartpos.api.SmartPosLogger;
import eu.ashburn.smartpos.api.model.CloseDayRequestModel;
import eu.ashburn.smartpos.api.model.CloseDocumentRequestModel;
import eu.ashburn.smartpos.api.model.GetTransactionStatusRequestModel;
import eu.ashburn.smartpos.api.model.InstallmentRequestModel;
import eu.ashburn.smartpos.api.model.PrintPlaintextRequestModel;
import eu.ashburn.smartpos.api.model.PrintReceiptCopyRequestModel;
import eu.ashburn.smartpos.api.model.PrintTotalsRequestModel;
import eu.ashburn.smartpos.api.model.RefundRequestModel;
import eu.ashburn.smartpos.api.model.SaleRequestModel;
import eu.ashburn.smartpos.api.model.SetApplicationModeRequestModel;
import eu.ashburn.smartpos.api.model.VoidRequestModel;

@CapacitorPlugin(name = "AshburnSmartPos")
public class AshburnSmartPosPlugin extends Plugin {
    private static final String TAG = "AshburnSmartPosPlugin";
    private static final SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");

    private EFTRequestFactory requestFactory;

    @Override
    public void load() {
        super.load();

        boolean initializeOnLoad = getConfig().getBoolean("initializeOnLoad", true);
        if (initializeOnLoad) {
            initialize(null);
        }
    }

    @PluginMethod(returnType = PluginMethod.RETURN_NONE)
    public void initialize(PluginCall call) {
        var isDebugEnabled = call != null && extractBoolean(call, "debug");
        var packageName = getContext().getPackageName();
        var ecrVersion = String.format("%s-%s", packageName, BuildConfig.VERSION_NAME);

        var logger = new SmartPosLogger() {
            @Override
            public void onException(@NonNull Exception e) {
                Log.e(TAG, "SmartPOS exception", e);
            }

            @Override
            public void onWarning(@NonNull String s) {
                Log.w(TAG, s);
            }

            @Override
            public void onDebug(@NonNull String s) {
                Log.d(TAG, s);
            }

            @Override
            public boolean isDebugEnabled() {
                return isDebugEnabled;
            }
        };
        requestFactory = new EFTRequestFactory(logger, ecrVersion);
    }

    //region Requests

    @PluginMethod
    public void closeDay(PluginCall call) {
        var operationId = call.getString("operationId");
        var operatorName = call.getString("operatorName");

        var requestModel = new CloseDayRequestModel(operationId, operatorName);
        var request = requestFactory.getCloseDayRequest(requestModel);

        startActivityForResult(call, request.intent(), "closeDayResultCallback");
    }

    @PluginMethod
    public void closeDocument(PluginCall call) {
        var documentNr = call.getString("documentNr");
        var operationIdsArray = call.getArray("operationIds");
        var skipReceiptPrint = extractBoolean(call, "skipReceiptPrint");
        var skipCustomerReceiptPrint = extractBoolean(call, "skipCustomerReceiptPrint");
        List<String> operationIds;
        try {
            operationIds = operationIdsArray.toList();
        } catch (JSONException e) {
            call.reject(e.getMessage(), e);
            return;
        }

        var requestModel = new CloseDocumentRequestModel(documentNr, operationIds, skipReceiptPrint, skipCustomerReceiptPrint);
        var request = requestFactory.getCloseDocRequest(requestModel);

        startActivityForResult(call, request.intent(), "closeDocumentResultCallback");
    }

    @PluginMethod
    public void getDeviceInfo(PluginCall call) {
        var request = requestFactory.getGetDeviceInfoRequest();

        startActivityForResult(call, request.intent(), "getDeviceInfoResultCallback");
    }

    @PluginMethod
    public void installment(PluginCall call) {
        var amount = extractLong(call, "amount");
        var currencyCode = call.getString("currencyCode");
        var documentNr = call.getString("documentNr");
        var installmentPaymentCount = call.getInt("installmentPaymentCount");
        var installmentProvider = call.getString("installmentProvider");
        var skipReceiptPrint = extractBoolean(call, "skipReceiptPrint");
        var skipCustomerReceiptPrint = extractBoolean(call, "skipCustomerReceiptPrint");

        var requestModel = new InstallmentRequestModel(amount, currencyCode, documentNr, installmentPaymentCount, installmentProvider, skipReceiptPrint, skipCustomerReceiptPrint);
        var request = requestFactory.getInstallmentRequest(requestModel);

        startActivityForResult(call, request.intent(), "installmentResultCallback");
    }

    @PluginMethod
    public void isReadyForPayment(PluginCall call) {
        var request = requestFactory.getIsReadyForPaymentRequest();

        startActivityForResult(call, request.intent(), "isReadyForPaymentResultCallback");
    }

    @PluginMethod
    public void printPlaintext(PluginCall call) {
        var text = call.getString("text");

        var requestModel = new PrintPlaintextRequestModel(text);
        var request = requestFactory.getPrintPlaintextRequest(requestModel);

        startActivityForResult(call, request.intent(), "printPlaintextResultCallback");
    }

    @PluginMethod
    public void printReceiptCopy(PluginCall call) {
        var operationId = call.getString("operationId");

        var requestModel = new PrintReceiptCopyRequestModel(operationId);
        var request = requestFactory.getPrintReceiptCopyRequest(requestModel);

        startActivityForResult(call, request.intent(), "printReceiptCopyResultCallback");
    }

    @PluginMethod
    public void printTotals(PluginCall call) {
        var operationId = call.getString("operationId");
        var operatorName = call.getString("operatorName");

        var requestModel = new PrintTotalsRequestModel(operationId, operatorName);
        var request = requestFactory.getPrintTotalsRequest(requestModel);

        startActivityForResult(call, request.intent(), "printTotalsResultCallback");
    }

    @PluginMethod
    public void refund(PluginCall call) {
        var refundAmount = extractLong(call, "refundAmount");
        var currencyCode = call.getString("currencyCode");
        var documentNr = call.getString("documentNr");
        var stan = call.getString("stan");
        var date = extractDate(call, "date");
        var rrn = call.getString("rrn");
        var skipReceiptPrint = extractBoolean(call, "skipReceiptPrint");
        var skipCustomerReceiptPrint = extractBoolean(call, "skipCustomerReceiptPrint");

        var requestModel = new RefundRequestModel(refundAmount, currencyCode, documentNr, stan, date, rrn, skipReceiptPrint, skipCustomerReceiptPrint);
        var request = requestFactory.getRefundRequest(requestModel);

        startActivityForResult(call, request.intent(), "refundResultCallback");
    }

    @PluginMethod
    public void sale(PluginCall call) {
        var amount = extractLong(call, "amount");
        var currencyCode = call.getString("currencyCode");
        var documentNr = call.getString("documentNr");
        var skipReceiptPrint = extractBoolean(call, "skipReceiptPrint");
        var skipCustomerReceiptPrint = extractBoolean(call, "skipCustomerReceiptPrint");

        var requestModel = new SaleRequestModel(amount, currencyCode, documentNr, skipReceiptPrint, skipCustomerReceiptPrint);
        var request = requestFactory.getSaleRequest(requestModel);

        startActivityForResult(call, request.intent(), "saleResultCallback");
    }

    @PluginMethod
    public void setApplicationMode(PluginCall call) {
        var mode = call.getString("mode");
        var apiKey = call.getString("apiKey");

        var requestModel = new SetApplicationModeRequestModel(mode, apiKey);
        var request = requestFactory.getSetApplicationModeRequest(requestModel);

        startActivityForResult(call, request.intent(), "setApplicationModeResultCallback");
    }

    @PluginMethod
    public void getTransactionStatus(PluginCall call) {
        var operationId = call.getString("operationId");
        var documentNr = call.getString("documentNr");
        var cryptogram = call.getString("cryptogram");

        var requestModel = new GetTransactionStatusRequestModel(operationId, documentNr, cryptogram);
        var request = requestFactory.getTransactionStatusRequest(requestModel);

        startActivityForResult(call, request.intent(), "transactionStatusResultCallback");
    }

    @PluginMethod
    public void cancel(PluginCall call) {
        var operationId = call.getString("operationId");
        var skipReceiptPrint = extractBoolean(call, "skipReceiptPrint");
        var skipCustomerReceiptPrint = extractBoolean(call, "skipCustomerReceiptPrint");
        var partialVoidAmount = extractLong(call, "partialVoidAmount");

        var requestModel = new VoidRequestModel(operationId, skipReceiptPrint, skipCustomerReceiptPrint, partialVoidAmount != null ? partialVoidAmount : 0L);
        var request = requestFactory.getVoidRequest(requestModel);

        startActivityForResult(call, request.intent(), "cancelResultCallback");
    }

    //endregion

    //region Callbacks

    @ActivityCallback
    private void closeDayResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getCloseDayResponse(result.getResultCode(), result.getData());
        handleResponse(call, response);
    }

    @ActivityCallback
    private void closeDocumentResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getCloseDocResponse(result.getResultCode(), result.getData());
        handleResponse(call, response, (model) -> {
            var data = new JSObject();
            data.put("receiptTextList", toJSArray(model.getReceiptTextList()));
            return data;
        });
    }

    @ActivityCallback
    private void getDeviceInfoResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getGetDeviceInfoResponse(result.getResultCode(), result.getData());
        handleResponse(call, response, (model) -> {
            var data = new JSObject();
            data.put("alias", model.getAlias());
            data.put("applicationMode", model.getApplicationMode());
            data.put("deviceSerialNo", model.getDeviceSerialNo());
            data.put("lastEOD", formatDate(model.getLastEOD()));
            data.put("scheduledEOD", formatDate(model.getScheduledEOD()));
            data.put("merchantName", model.getMerchantName());
            data.put("merchantRegNum", model.getMerchantRegNum());
            data.put("shopName", model.getShopName());
            data.put("address", model.getAddress());
            data.put("city", model.getCity());
            return data;
        });
    }

    @ActivityCallback
    private void installmentResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getInstallmentResponse(result.getResultCode(), result.getData());
        handleResponse(call, response, (model) -> {
            var data = new JSObject();
            data.put("operationId", model.getOperationId());
            data.put("cryptogram", model.getCryptogram());
            data.put("documentNr", model.getDocumentNr());
            data.put("amountAuthorized", model.getAmountAuthorized());
            data.put("amountAdditional", model.getAmountAdditional());
            data.put("authCode", model.getAuthCode());
            data.put("rrn", model.getRRN());
            data.put("stan", model.getSTAN());
            data.put("cardType", model.getCardType());
            data.put("state", model.getState());
            data.put("cvmApplied", toJSArray(model.getCVMApplied()));
            data.put("receiptText", model.getReceiptText());
            data.put("actionCode", model.getActionCode());
            return data;
        });
    }

    @ActivityCallback
    private void isReadyForPaymentResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getIsReadyForPaymentResponse(result.getResultCode(), result.getData());
        handleResponse(call, response);
    }

    @ActivityCallback
    private void printPlaintextResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getPrintPlaintextResponse(result.getResultCode(), result.getData());
        handleResponse(call, response);
    }

    @ActivityCallback
    private void printReceiptCopyResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getPrintReceiptCopyResponse(result.getResultCode(), result.getData());
        handleResponse(call, response);
    }

    @ActivityCallback
    private void printTotalsResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getPrintTotalsResponse(result.getResultCode(), result.getData());
        handleResponse(call, response);
    }

    @ActivityCallback
    private void refundResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getRefundResponse(result.getResultCode(), result.getData());
        handleResponse(call, response, (model) -> {
            var data = new JSObject();
            data.put("operationId", model.getOperationId());
            data.put("cryptogram", model.getCryptogram());
            data.put("documentNr", model.getDocumentNr());
            data.put("amountAuthorized", model.getAmountAuthorized());
            data.put("amountAdditional", model.getAmountAdditional());
            data.put("authCode", model.getAuthCode());
            data.put("rrn", model.getRRN());
            data.put("stan", model.getSTAN());
            data.put("cardType", model.getCardType());
            data.put("state", model.getState());
            data.put("receiptText", model.getReceiptText());
            data.put("actionCode", model.getActionCode());
            return data;
        });
    }

    @ActivityCallback
    private void saleResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getSaleResponse(result.getResultCode(), result.getData());
        handleResponse(call, response, (model) -> {
            var data = new JSObject();
            data.put("operationId", model.getOperationId());
            data.put("cryptogram", model.getCryptogram());
            data.put("documentNr", model.getDocumentNr());
            data.put("amountAuthorized", model.getAmountAuthorized());
            data.put("amountAdditional", model.getAmountAdditional());
            data.put("authCode", model.getAuthCode());
            data.put("rrn", model.getRRN());
            data.put("stan", model.getSTAN());
            data.put("cardType", model.getCardType());
            data.put("state", model.getState());
            data.put("cvmApplied", toJSArray(model.getCVMApplied()));
            data.put("receiptText", model.getReceiptText());
            data.put("actionCode", model.getActionCode());
            // data.put("cardPan", model.getCardPAN());
            // data.put("cardName", model.getCardName());
            // data.put("amountAdditional", model.getAmountAdditional() as List);
            // data.put("DCCStatus", model.getDCCStatus());
            return data;
        });
    }

    @ActivityCallback
    private void setApplicationModeResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getSetApplicationModeResponse(result.getResultCode(), result.getData());
        handleResponse(call, response, (model) -> {
            var data = new JSObject();
            data.put("mode", model.getMode());
            return data;
        });
    }

    @ActivityCallback
    private void transactionStatusResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getTransactionStatusResponse(result.getResultCode(), result.getData());
        handleResponse(call, response, (model) -> {
            var data = new JSObject();
            data.put("operationId", model.getOperationId());
            data.put("cryptogram", model.getCryptogram());
            data.put("documentNr", model.getDocumentNr());
            data.put("amountAuthorized", model.getAmountAuthorized());
            data.put("amountAdditional", model.getAmountAdditional());
            data.put("authCode", model.getAuthCode());
            data.put("rrn", model.getRRN());
            data.put("stan", model.getSTAN());
            data.put("cardType", model.getCardType());
            data.put("state", model.getState());
            return data;
        });
    }

    @ActivityCallback
    private void cancelResultCallback(PluginCall call, ActivityResult result) {
        if (call == null) {
            return;
        }

        var response = EFTResponseFactory.INSTANCE.getVoidResponse(result.getResultCode(), result.getData());
        handleResponse(call, response, (model) -> {
            var data = new JSObject();
            data.put("operationId", model.getOperationId());
            data.put("cryptogram", model.getCryptogram());
            data.put("documentNr", model.getDocumentNr());
            data.put("amountAuthorized", model.getAmountAuthorized());
            data.put("amountAdditional", model.getAmountAdditional());
            data.put("authCode", model.getAuthCode());
            data.put("rrn", model.getRRN());
            data.put("stan", model.getSTAN());
            data.put("cardType", model.getCardType());
            data.put("state", model.getState());
            data.put("receiptText", model.getReceiptText());
            return data;
        });
    }

    //endregion

    //region Utils

    private Long extractLong(PluginCall call, String name) {
        var value = call.getLong(name);

        if (value == null) {
            var intValue = call.getInt(name);
            if (intValue != null) {
                value = intValue.longValue();
            }
        }

        return value;
    }

    private boolean extractBoolean(PluginCall call, String name) {
        return extractBoolean(call, name, false);
    }

    private boolean extractBoolean(PluginCall call, String name, boolean defaulValue) {
        return Boolean.TRUE.equals(call.getBoolean(name, defaulValue));
    }

    private Date extractDate(PluginCall call, String name) {
        var value = call.getString(name);
        if (value != null) {
            try {
                return simpleDateFormat.parse(value);
            } catch (ParseException e) {
                // do nothing
            }
        }
        return null;
    }

    private String formatDate(Date date) {
        return date == null ? null : simpleDateFormat.format(date);
    }

    private JSArray toJSArray(List<String> list) {
        return list == null ? null : new JSArray(list);
    }

    private <T> void handleResponse(PluginCall call, Response<T> response) {
        handleResponse(call, response, null);
    }

    private <T> void handleResponse(PluginCall call, Response<T> response, Function<T, JSObject> mapper) {
        if (response instanceof Response.Success<T> successResponse) {
            // Handle success case
            var model = successResponse.getData();
            var data = new JSObject();
            if (mapper != null) {
                data = mapper.apply(model);
            } else {
                data.put("success", true);
            }
            call.resolve(data);
        } else if (response instanceof Response.Error<T> errorResponse) {
            // Handle error case
            call.reject(errorResponse.getErrorMessage(), errorResponse.getErrorCode());
        } else {
            // Handle null case
            call.reject("Null response");
        }
    }

    //endregion
}
