package edu.scranton.ui.menu.views;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Function;

import edu.scranton.ui.PromptDialogs;

public final class MenuInput {

    private MenuInput() {
    }

    public static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine();
                System.out.println();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Invalid choice. Please enter " + min + " through " + max + ".");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }

    public static <T> void printNumberedList(List<T> items, Function<T, String> label) {
        for (int index = 0; index < items.size(); index++) {
            System.out.println((index + 1) + ". " + label.apply(items.get(index)));
        }
    }

    public static Optional<Integer> readOptionalIndex(Scanner scanner, int size, String prompt) {
        System.out.println("Enter a number to select, or q to cancel.");
        while (true) {
            System.out.print(prompt + ": ");
            String line = scanner.nextLine().trim();
            if (PromptDialogs.isCancel(line)) {
                return Optional.empty();
            }
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= size) {
                    return Optional.of(choice);
                }
                System.out.println("Please enter a number from 1 to " + size + ".");
            } catch (NumberFormatException numberFormatException) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
