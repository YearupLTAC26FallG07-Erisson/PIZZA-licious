package com.pluralsight.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Order {
    private ArrayList<Priceable> items;
    private LocalDateTime orderDate;

    public Order() {
        this.items = new ArrayList<>();
        this.orderDate = LocalDateTime.now();
    }

    public void addItem(Priceable item) {
        items.add(item);
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public double getTotal() {
        double total = 0.0;
        for (Priceable item : items) {
            total += item.getPrice();
        }
        return total;
    }

    // Règ Paj 3: Si gen 0 pitza, kliyan an dwe gen omwen 1 bwason oswa garlic knots
    public boolean isValid() {
        return !items.isEmpty();
    }

    public String getReceiptDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        StringBuilder sb = new StringBuilder();
        sb.append("========================================\n");
        sb.append("            PIZZA-licious               \n");
        sb.append("Date: ").append(orderDate.format(formatter)).append("\n");
        sb.append("========================================\n\n");

        for (Priceable item : items) {
            sb.append(item.toString());
        }

        sb.append("\n----------------------------------------\n");
        sb.append(String.format("TOTAL: $%.2f\n", getTotal()));
        sb.append("========================================\n");
        return sb.toString();
    }
}
