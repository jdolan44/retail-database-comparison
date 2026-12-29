package edu.scranton.ui.menu.views;

import java.util.InputMismatchException;
import java.util.Scanner;

/** Shared bounded integer menu choice reading (Scanner-based). */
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
}
