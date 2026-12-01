package com.pluralsight.models;

public class RegularTopping extends Topping {

    public RegularTopping(String name) {
        super(name, false);
    }

    @Override
    public double getPrice(String pizzaSize) {
        return 0.0;
    }
}
