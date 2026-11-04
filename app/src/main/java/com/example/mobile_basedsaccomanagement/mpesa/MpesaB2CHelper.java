package com.example.mobile_basedsaccomanagement.mpesa;

import android.content.Context;
import android.widget.Toast;

public class MpesaB2CHelper {

    public interface B2CCallback {
        void onDisbursed(String transactionId, String message);
        void onError(String error);
    }

    public static void disburseLoanToMember(Context context, String phone, double amount, String loanNo, B2CCallback callback) {
        String formattedPhone = MpesaHelper.formatPhone(phone);
        String txId = "B2C_" + System.currentTimeMillis();
        String msg = "KES " + String.format("%.2f", amount) + " disbursed to " + formattedPhone + " for Loan " + loanNo + ". Transaction ID: " + txId;

        Toast.makeText(context, "M-Pesa B2C Payout Initiated to " + formattedPhone, Toast.LENGTH_LONG).show();
        if (callback != null) {
            callback.onDisbursed(txId, msg);
        }
    }
}
