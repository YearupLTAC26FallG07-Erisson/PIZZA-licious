# PIZZA-licious POS Application

A Java console-based Point of Sale (POS) application for **PIZZA-licious**, allowing customers to customize pizzas, order signature pizzas, add drinks and garlic knots, and automatically generate timestamped text receipts.

## Features
- **Custom Pizza Builder:** Choose from 3 sizes (`8"`, `12"`, `16"`), 4 crust types (`Thin`, `Regular`, `Thick`, `Cauliflower`), optional Stuffed Crust, and a full selection of meats, cheeses (with extra options), regular toppings, sauces, and sides.
- **Signature Pizzas (OOP Inheritance):** Pre-configured `MargheritaPizza` and `VeggiePizza` options extending the base `Pizza` class.
- **Drinks & Garlic Knots:** Add sized drinks (`Small`, `Medium`, `Large`) and `Garlic Knots` with automatic order validation.
- **Automated Receipt Generation:** Saves confirmed orders to `receipts/yyyyMMdd-HHmmss.txt`.

## Class Diagram
![Class Diagram](class-diagram.png)

## How to Run
1. Clone this repository to your local machine.
2. Open the project in **IntelliJ IDEA**.
3. Run `src/main/java/com/pluralsight/Main.java`.
