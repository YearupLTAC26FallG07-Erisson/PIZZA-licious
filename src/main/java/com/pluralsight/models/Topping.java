package com.pluralsight.models;

public abstract class Topping {
    private String name;
    private boolean extra;

    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    public abstract double getPrice(String pizzaSize);

    @Override
    public String toString() {
        return name + (extra ? " (Extra)" : "");
    }
}
