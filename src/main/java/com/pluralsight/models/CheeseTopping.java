package com.pluralsight.models;

public class CheeseTopping extends Topping {

    public CheeseTopping(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public double getPrice(String pizzaSize) {
        double price = 0.0;
        double extraPrice = 0.0;

        switch (pizzaSize) {
            case "8\"":
                price = 0.75;
                extraPrice = 0.30;
                break;
            case "12\"":
                price = 1.50;
                extraPrice = 0.60;
                break;
            case "16\"":
                price = 2.25;
                extraPrice = 0.90;
                break;
        }
        return isExtra() ? price + extraPrice : price;
    }
}
