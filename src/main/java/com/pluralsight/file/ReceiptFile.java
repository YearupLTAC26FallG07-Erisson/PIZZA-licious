package com.pluralsight.file;

import com.pluralsight.models.Order;
import com.pluralsight.util.Color;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class ReceiptFile {
    private static final String FOLDER_PATH = "receipts";

    public void saveReceipt(Order order) {
        File folder = new File(FOLDER_PATH);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        DateTimeFormatter fileFormatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String fileName = order.getOrderDate().format(fileFormatter) + ".txt";
        File receiptFile = new File(folder, fileName);

        try (FileWriter writer = new FileWriter(receiptFile)) {
            writer.write(order.getReceiptDetails());
            System.out.println(Color.GREEN + "Receipt saved: " + receiptFile.getPath() + Color.RESET);
        } catch (IOException e) {
            System.out.println(Color.RED + "Error saving receipt: " + e.getMessage() + Color.RESET);
        }
    }
}
