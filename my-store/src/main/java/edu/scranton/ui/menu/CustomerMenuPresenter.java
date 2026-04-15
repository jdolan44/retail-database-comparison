package edu.scranton.ui.menu;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.menu.views.CustomerMenuView;
import edu.scranton.ui.customer.AddCustomerPresenter;
import edu.scranton.ui.customer.DeleteCustomerPresenter;
import edu.scranton.ui.customer.UpdateCustomerPresenter;
import edu.scranton.ui.customer.ViewAllCustomersPresenter;
import edu.scranton.ui.customer.ViewCustomerPresenter;

public class CustomerMenuPresenter {
    private final CustomerMenuView customerMenuView;
    private final Service service;
    private final Scanner scanner;

    private AddCustomerPresenter addCustomerPresenter;
    private ViewCustomerPresenter viewCustomerPresenter;
    private ViewAllCustomersPresenter viewAllCustomersPresenter;
    private UpdateCustomerPresenter updateCustomerPresenter;
    private DeleteCustomerPresenter deleteCustomerPresenter;

    public CustomerMenuPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.customerMenuView = new CustomerMenuView(scanner);
    }

    public void begin() {
        while (true) {
            customerMenuView.displayMenu();
            int choice = customerMenuView.readMenuChoice();
            if (choice == 6) {
                return;
            }
            switch (choice) {
                case 1 -> getAddCustomerPresenter().begin();
                case 2 -> getViewCustomerPresenter().begin();
                case 3 -> getViewAllCustomersPresenter().begin();
                case 4 -> getUpdateCustomerPresenter().begin();
                case 5 -> getDeleteCustomerPresenter().begin();
            }
        }
    }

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
