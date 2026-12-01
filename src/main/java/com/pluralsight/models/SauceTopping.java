package com.pluralsight.models;

public class SauceTopping extends Topping {

    public SauceTopping(String name) {
        super(name, false);
    }

    @Override
    public double getPrice(String pizzaSize) {
        return 0.0;
    }
}
