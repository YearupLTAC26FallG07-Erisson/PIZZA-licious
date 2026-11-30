package com.pluralsight.util;

import java.util.Scanner;

public class Console {
    private Scanner scanner = new Scanner(System.in);

    public String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(Color.RED + "Please enter a valid number!" + Color.RESET);
            }
        }
    }

    public void print(String message) {
        System.out.println(message);
    }
}
