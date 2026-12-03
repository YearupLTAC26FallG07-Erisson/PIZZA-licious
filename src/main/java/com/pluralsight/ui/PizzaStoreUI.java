package com.pluralsight.ui;

import com.pluralsight.file.ReceiptFile;
import com.pluralsight.models.*;
import com.pluralsight.util.Color;
import com.pluralsight.util.Console;

public class PizzaStoreUI {
    private Console console = new Console();
    private ReceiptFile receiptFile = new ReceiptFile();

    public void start() {
        showHomeScreen();
    }

    private void showHomeScreen() {
        boolean running = true;

        while (running) {
            console.print(Color.YELLOW + "\n========================================");
            console.print("       WELCOME TO PIZZA-licious         ");
            console.print("========================================" + Color.RESET);
            console.print("1) New Order");
            console.print("0) Exit");

            int choice = console.readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    showOrderScreen();
                    break;
                case 0:
                    console.print(Color.CYAN + "Thank you for visiting PIZZA-licious! Goodbye!" + Color.RESET);
                    running = false;
                    break;
                default:
                    console.print(Color.RED + "Invalid option. Please try again." + Color.RESET);
                    break;
            }
        }
    }

    private void showOrderScreen() {
        Order order = new Order();
        boolean ordering = true;

        while (ordering) {
            console.print(Color.CYAN + "\n--- CURRENT ORDER ---" + Color.RESET);
            if (!order.isValid()) {
                console.print("Your order is currently empty.");
            } else {
                console.print(order.getReceiptDetails());
            }

            console.print(Color.YELLOW + "--- ORDER MENU ---" + Color.RESET);
            console.print("1) Add Pizza");
            console.print("2) Add Drink");
            console.print("3) Add Garlic Knots");
            console.print("4) Checkout");
            console.print("0) Cancel Order");

            int choice = console.readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    Pizza pizza = createPizza();
                    if (pizza != null) {
                        order.addItem(pizza);
                        console.print(Color.GREEN + "Pizza added to order!" + Color.RESET);
                    }
                    break;
                case 2:
                    order.addItem(createDrink());
                    console.print(Color.GREEN + "Drink added to order!" + Color.RESET);
                    break;
                case 3:
                    int qty = console.readInt("How many orders of Garlic Knots ($1.50 each)? ");
                    if (qty > 0) {
                        order.addItem(new GarlicKnots(qty));
                        console.print(Color.GREEN + "Garlic Knots added to order!" + Color.RESET);
                    } else {
                        console.print(Color.RED + "Quantity must be at least 1." + Color.RESET);
                    }
                    break;
                case 4:
                    if (!order.isValid()) {
                        console.print(Color.RED + "Cannot checkout! You must add at least one item." + Color.RESET);
                    } else {
                        checkout(order);
                        ordering = false;
                    }
                    break;
                case 0:
                    console.print(Color.RED + "Order canceled." + Color.RESET);
                    ordering = false;
                    break;
                default:
                    console.print(Color.RED + "Invalid option. Please try again." + Color.RESET);
                    break;
            }
        }
    }

    private Pizza createPizza() {
        console.print(Color.YELLOW + "\n--- ADD PIZZA ---" + Color.RESET);
        console.print("1) Build Custom Pizza");
        console.print("2) Margherita Signature Pizza (12\" Regular)");
        console.print("3) Veggie Signature Pizza (8\" Regular)");
        console.print("0) Back");

        int typeChoice = console.readInt("Choose an option: ");
        switch (typeChoice) {
            case 2:
                return new MargheritaPizza();
            case 3:
                return new VeggiePizza();
            case 1:
                break;
            default:
                return null;
        }

        console.print(Color.YELLOW + "\n--- BUILD YOUR PIZZA ---" + Color.RESET);
        console.print("Select Size:\n1) 8\" Personal ($8.50)\n2) 12\" Medium ($12.00)\n3) 16\" Large ($16.50)");
        int sizeChoice = console.readInt("Size: ");
        String size;
        switch (sizeChoice) {
            case 1:
                size = "8\"";
                break;
            case 3:
                size = "16\"";
                break;
            default:
                size = "12\"";
                break;
        }

        console.print("\nSelect Crust:\n1) Thin\n2) Regular\n3) Thick\n4) Cauliflower");
        int crustChoice = console.readInt("Crust: ");
        String crust;
        switch (crustChoice) {
            case 1:
                crust = "Thin";
                break;
            case 3:
                crust = "Thick";
                break;
            case 4:
                crust = "Cauliflower";
                break;
            default:
                crust = "Regular";
                break;
        }

        String stuffedInput = console.readString("\nDo you want Stuffed Crust? (yes/no): ");
        boolean stuffedCrust = stuffedInput.equalsIgnoreCase("yes") || stuffedInput.equalsIgnoreCase("y");

        Pizza pizza = new Pizza(size, crust, stuffedCrust);

        String[] meats = {"Pepperoni", "Sausage", "Ham", "Bacon", "Chicken", "Meatball"};
        boolean addingMeats = true;
        while (addingMeats) {
            console.print(Color.CYAN + "\n--- SELECT MEATS ---" + Color.RESET);
            for (int i = 0; i < meats.length; i++) {
                console.print((i + 1) + ") " + meats[i]);
            }
            console.print("0) Done with Meats");
            int choice = console.readInt("Choose an option: ");
            if (choice == 0) {
                addingMeats = false;
            } else if (choice >= 1 && choice <= meats.length) {
                String selected = meats[choice - 1];
                boolean extra = console.readString("Extra " + selected + "? (yes/no): ").equalsIgnoreCase("yes");
                pizza.addTopping(new MeatTopping(selected, extra));
                console.print(Color.GREEN + "Added " + selected + Color.RESET);
            }
        }

        String[] cheeses = {"Mozzarella", "Parmesan", "Ricotta", "Goat Cheese", "Feta"};
        boolean addingCheeses = true;
        while (addingCheeses) {
            console.print(Color.CYAN + "\n--- SELECT CHEESES ---" + Color.RESET);
            for (int i = 0; i < cheeses.length; i++) {
                console.print((i + 1) + ") " + cheeses[i]);
            }
            console.print("0) Done with Cheeses");
            int choice = console.readInt("Choose an option: ");
            if (choice == 0) {
                addingCheeses = false;
            } else if (choice >= 1 && choice <= cheeses.length) {
                String selected = cheeses[choice - 1];
                boolean extra = console.readString("Extra " + selected + "? (yes/no): ").equalsIgnoreCase("yes");
                pizza.addTopping(new CheeseTopping(selected, extra));
                console.print(Color.GREEN + "Added " + selected + Color.RESET);
            }
        }

        String[] regulars = {"Onions", "Mushrooms", "Bell Peppers", "Olives", "Tomatoes", "Spinach", "Basil", "Pineapple", "Anchovies"};
        boolean addingRegulars = true;
        while (addingRegulars) {
            console.print(Color.CYAN + "\n--- SELECT REGULAR TOPPINGS (Included) ---" + Color.RESET);
            for (int i = 0; i < regulars.length; i++) {
                console.print((i + 1) + ") " + regulars[i]);
            }
            console.print("0) Done with Regular Toppings");
            int choice = console.readInt("Choose an option: ");
            if (choice == 0) {
                addingRegulars = false;
            } else if (choice >= 1 && choice <= regulars.length) {
                String selected = regulars[choice - 1];
                pizza.addTopping(new RegularTopping(selected));
                console.print(Color.GREEN + "Added " + selected + Color.RESET);
            }
        }

        String[] sauces = {"Marinara", "Alfredo", "Pesto", "BBQ", "Buffalo", "Olive Oil", "Red Pepper (Side)", "Parmesan (Side)"};
        boolean addingSauces = true;
        while (addingSauces) {
            console.print(Color.CYAN + "\n--- SELECT SAUCES & SIDES (Included) ---" + Color.RESET);
            for (int i = 0; i < sauces.length; i++) {
                console.print((i + 1) + ") " + sauces[i]);
            }
            console.print("0) Done with Sauces & Sides");
            int choice = console.readInt("Choose an option: ");
            if (choice == 0) {
                addingSauces = false;
            } else if (choice >= 1 && choice <= sauces.length) {
                String selected = sauces[choice - 1];
                pizza.addTopping(new SauceTopping(selected));
                console.print(Color.GREEN + "Added " + selected + Color.RESET);
            }
        }

        return pizza;
    }

    private Drink createDrink() {
        console.print(Color.YELLOW + "\n--- ADD DRINK ---" + Color.RESET);
        console.print("1) Small ($2.00)\n2) Medium ($2.50)\n3) Large ($3.00)");
        int sizeChoice = console.readInt("Choose size: ");
        String size;
        switch (sizeChoice) {
            case 1:
                size = "Small";
                break;
            case 3:
                size = "Large";
                break;
            default:
                size = "Medium";
                break;
        }

        String flavor = console.readString("Enter drink flavor (e.g., Cola, Sprite, Lemonade, Water): ");
        if (flavor.isEmpty()) {
            flavor = "Cola";
        }
        return new Drink(size, flavor);
    }

    private void checkout(Order order) {
        console.print(Color.GREEN + "\n--- CHECKOUT ---" + Color.RESET);
        console.print(order.getReceiptDetails());
        console.print("1) Confirm Order (Save Receipt)");
        console.print("0) Cancel Order");

        int choice = console.readInt("Confirm? ");
        switch (choice) {
            case 1:
                receiptFile.saveReceipt(order);
                console.print(Color.GREEN + "Order confirmed! Returning to Home Screen..." + Color.RESET);
                break;
            default:
                console.print(Color.RED + "Order canceled. Returning to Home Screen..." + Color.RESET);
                break;
        }
    }
}
