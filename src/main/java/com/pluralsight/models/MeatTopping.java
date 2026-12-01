package com.pluralsight.models;

public class MeatTopping extends Topping {

    public MeatTopping(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public double getPrice(String pizzaSize) {
        double price = 0.0;
        double extraPrice = 0.0;

        switch (pizzaSize) {
            case "8\"":
                price = 1.00;
                extraPrice = 0.50;
                break;
            case "12\"":
                price = 2.00;
                extraPrice = 1.00;
                break;
            case "16\"":
                price = 3.00;
                extraPrice = 1.50;
                break;
        }
        return isExtra() ? price + extraPrice : price;
    }
}
