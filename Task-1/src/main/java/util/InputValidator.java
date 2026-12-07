package util;

import java.util.Scanner;

public class InputValidator {

    // Keeps asking until the user enters a valid integer
    public static int getValidInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    // Keeps asking until the user enters non-empty text (without commas that break CSV format)
    public static String getValidString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty() && !input.contains(",")) {
                return input;
            }
            System.out.println("Invalid input! Text cannot be empty or contain commas.");
        }
    }
}