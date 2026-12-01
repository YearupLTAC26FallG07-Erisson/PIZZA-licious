package com.pluralsight.models;

public class MargheritaPizza extends Pizza {

    public MargheritaPizza() {
        super("12\"", "Regular", false);
        addTopping(new CheeseTopping("Mozzarella", false));
        addTopping(new RegularTopping("Tomatoes"));
        addTopping(new RegularTopping("Basil"));
        addTopping(new SauceTopping("Marinara"));
        addTopping(new SauceTopping("Olive Oil"));
    }
}
