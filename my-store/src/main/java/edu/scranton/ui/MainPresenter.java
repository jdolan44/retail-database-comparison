package edu.scranton.ui;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.customer.AddCustomerPresenter;
import edu.scranton.ui.customer.ViewCustomerPresenter;
import edu.scranton.ui.customer.ViewAllCustomersPresenter;
import edu.scranton.ui.customer.UpdateCustomerPresenter;
import edu.scranton.ui.customer.DeleteCustomerPresenter;

public class MainPresenter {
    private final MainView mainView;
    private final Service service;
    private final Scanner scanner;

    private AddCustomerPresenter addCustomerPresenter;
    private ViewCustomerPresenter viewCustomerPresenter;
    private ViewAllCustomersPresenter viewAllCustomersPresenter;
    private UpdateCustomerPresenter updateCustomerPresenter;
    private DeleteCustomerPresenter deleteCustomerPresenter;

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
                case 1 ->
                    getAddCustomerPresenter().begin();
                case 2 -> {
                    getViewCustomerPresenter().begin();
                }
                case 3 -> {
                    getViewAllCustomersPresenter().begin();
                }
                case 4 -> {
                    getUpdateCustomerPresenter().begin();
                }
                case 5 -> {
                    getDeleteCustomerPresenter().begin();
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

    private ViewCustomerPresenter getViewCustomerPresenter() {
        if (viewCustomerPresenter == null) {
            viewCustomerPresenter = new ViewCustomerPresenter(service, scanner);
        }
        return viewCustomerPresenter;
    }

    private ViewAllCustomersPresenter getViewAllCustomersPresenter() {
        if (viewAllCustomersPresenter == null) {
            viewAllCustomersPresenter = new ViewAllCustomersPresenter(service);
        }
        return viewAllCustomersPresenter;
    }

    private UpdateCustomerPresenter getUpdateCustomerPresenter() {
        if (updateCustomerPresenter == null) {
            updateCustomerPresenter = new UpdateCustomerPresenter(service, scanner);
        }
        return updateCustomerPresenter;
    }

    private DeleteCustomerPresenter getDeleteCustomerPresenter() {
        if (deleteCustomerPresenter == null) {
            deleteCustomerPresenter = new DeleteCustomerPresenter(service, scanner);
        }
        return deleteCustomerPresenter;
    }

}
