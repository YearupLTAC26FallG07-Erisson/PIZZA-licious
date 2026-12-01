package com.pluralsight.models;

import java.util.ArrayList;

public class Pizza implements Priceable {
    private String size;
    private String crust;
    private boolean stuffedCrust;
    private ArrayList<Topping> toppings;

    public Pizza(String size, String crust, boolean stuffedCrust) {
        this.size = size;
        this.crust = crust;
        this.stuffedCrust = stuffedCrust;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    @Override
    public double getPrice() {
        double basePrice = 0.0;
        switch (size) {
            case "8\"":
                basePrice = 8.50;
                break;
            case "12\"":
                basePrice = 12.00;
                break;
            case "16\"":
                basePrice = 16.50;
                break;
        }

        double toppingsTotal = 0.0;
        for (Topping topping : toppings) {
            toppingsTotal += topping.getPrice(size);
        }

        return basePrice + toppingsTotal;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(size).append(" ").append(crust).append(" Crust Pizza");
        if (stuffedCrust) {
            sb.append(" (Stuffed Crust)");
        }
        sb.append(String.format(" - $%.2f\n", getPrice()));

        if (toppings.isEmpty()) {
            sb.append("   Toppings: None\n");
        } else {
            sb.append("   Toppings: ");
            for (int i = 0; i < toppings.size(); i++) {
                sb.append(toppings.get(i).toString());
                if (i < toppings.size() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
