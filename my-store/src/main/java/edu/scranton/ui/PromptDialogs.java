package edu.scranton.ui;

import java.util.Scanner;

public final class PromptDialogs {
    public static final String CANCEL_ID_HINT = " (q to cancel): ";

    private PromptDialogs() { }

    public static void section(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    public static void subheading(String label) {
        System.out.println(label + ":");
    }

    public static boolean isCancel(String input) {
        if (input == null) {
            return false;
        }
        String trimmed = input.trim();
        return trimmed.equalsIgnoreCase("q") || trimmed.equalsIgnoreCase("quit");
    }

    public static boolean askYesNo(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("y") || response.equals("yes")) {
                return true;
            }
            if (response.equals("n") || response.equals("no")) {
                return false;
            }
            System.out.println("Please enter y or n.");
        }
    }
}
