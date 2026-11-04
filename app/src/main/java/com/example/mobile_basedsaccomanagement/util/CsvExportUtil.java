package com.example.mobile_basedsaccomanagement.util;

import android.content.Context;
import android.os.Environment;
import android.widget.Toast;

import com.example.mobile_basedsaccomanagement.models.Transaction;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvExportUtil {

    public static File exportTransactionsToCsv(Context context, List<Transaction> transactions) {
        File csvFile = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "SACCO_Transactions_" + System.currentTimeMillis() + ".csv");

        try (FileWriter writer = new FileWriter(csvFile)) {
            // Header Row
            writer.append("ID,Transaction Code,Type,Amount (KES),Date,Time,Description,Status\n");

            if (transactions != null) {
                for (Transaction t : transactions) {
                    writer.append(String.valueOf(t.getId())).append(",");
                    writer.append(t.getTransactionId() != null ? t.getTransactionId() : "").append(",");
                    writer.append(t.getType() != null ? t.getType() : "").append(",");
                    writer.append(String.valueOf(t.getAmount())).append(",");
                    writer.append(t.getDate() != null ? t.getDate() : "").append(",");
                    writer.append(t.getTime() != null ? t.getTime() : "").append(",");
                    writer.append("\"").append(t.getDescription() != null ? t.getDescription().replace("\"", "'") : "").append("\",");
                    writer.append(t.getStatus() != null ? t.getStatus() : "").append("\n");
                }
            }

            writer.flush();
            Toast.makeText(context, "CSV Exported: " + csvFile.getName(), Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            Toast.makeText(context, "Export Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        return csvFile;
    }
}
