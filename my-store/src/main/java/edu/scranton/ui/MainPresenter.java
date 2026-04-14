package edu.scranton.ui;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.customer.AddCustomerPresenter;

public class MainPresenter {
    private final MainView mainView;
    private final Service service;
    private final Scanner scanner;

    private AddCustomerPresenter addCustomerPresenter;

    public MainPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.mainView = new MainView(scanner);
    }

    public void begin() {
        boolean terminate = false;

        String welcomeMessage = "";
        mainView.displayMessage(welcomeMessage);

        while (!terminate) {
            mainView.displayMainMenu();
            int choice = getValidUserChoice();

            switch (choice) {
                case 1 -> // implement presenters for each menu option and call them here
                    // example:
                    // getListAllBloggersPresenter().begin();
                    getAddCustomerPresenter().begin();
                case 2 -> {
                }
                case 3 -> {
                }
                case 4 -> {
                }
                case 5 -> {
                }
                case 6 -> {
                    terminate = true;
                    mainView.displayMessage("Exiting the application.");
                }
                default -> mainView.displayMessage("Invalid choice, please try again.");
            }
        }
    }

     private int getValidUserChoice() {
        int choice;
        while (true) {
            try {
                choice = mainView.getUserChoice();
                if (choice >= 1 && choice <= 6) {
                    break;
                } else {
                    mainView.displayMessage("Invalid input! Please enter a number between 1 and 6.");
                }
            } catch (Exception e) {
                mainView.displayMessage("Invalid input! Please enter a number between 1 and 6.");
                scanner.nextLine(); 
            }
        }
        return choice;
    }

    // Lazy load the presenters
    private AddCustomerPresenter getAddCustomerPresenter() {
        if (addCustomerPresenter == null) {
            addCustomerPresenter = new AddCustomerPresenter(service, scanner);
        }
        return addCustomerPresenter;
    }

}
