package edu.scranton.ui;

import java.util.Scanner;

import edu.scranton.ui.menu.views.MenuInput;

public class MainView {
    private final Scanner scanner;

    public MainView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMainMenu() {
        PromptDialogs.section("Main Menu");
        System.out.println("1: Customers");
        System.out.println("2: Products");
        System.out.println("3: Purchase orders");
        System.out.println("4: Line items");
        System.out.println("5: Analytics");
        System.out.println("6: Exit");
    }

    public int readMainMenuChoice() {
        int choice = MenuInput.readIntInRange(scanner, "Enter your choice (1-6): ", 1, 6);
        return choice;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
