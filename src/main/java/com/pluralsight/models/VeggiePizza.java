package com.pluralsight.models;

public class VeggiePizza extends Pizza {

    public VeggiePizza() {
        super("8\"", "Regular", false);
        addTopping(new RegularTopping("Bell Peppers"));
        addTopping(new RegularTopping("Spinach"));
        addTopping(new RegularTopping("Olives"));
        addTopping(new RegularTopping("Onions"));
        addTopping(new SauceTopping("Marinara"));
        addTopping(new CheeseTopping("Mozzarella", false));
    }
}
