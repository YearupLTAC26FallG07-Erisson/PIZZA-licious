package com.pluralsight.models;

public class GarlicKnots implements Priceable {
    private int quantity;

    public GarlicKnots(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public double getPrice() {
        return quantity * 1.50;
    }

    @Override
    public String toString() {
        return String.format("Garlic Knots (x%d) - $%.2f\n", quantity, getPrice());
    }
}
