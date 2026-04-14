package edu.scranton.ui;

import java.util.Scanner;

public class MainView {
    private final Scanner scanner;

    public MainView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMainMenu() {
        System.out.println("--- Main Menu ---");
        System.out.println("1: ");
        System.out.println("2: ");
        System.out.println("3: ");
        System.out.println("4: ");
        System.out.println("5: ");
        System.out.println("6: Exit");
    }

    public int getUserChoice() {
        System.out.print("Please make a selection (1-?): ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        return choice;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}