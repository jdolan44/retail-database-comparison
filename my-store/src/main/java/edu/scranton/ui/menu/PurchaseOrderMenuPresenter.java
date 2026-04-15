package edu.scranton.ui.menu;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.menu.views.PurchaseOrderMenuView;
import edu.scranton.ui.purchase_order.AddPurchaseOrderPresenter;
import edu.scranton.ui.purchase_order.DeletePurchaseOrderPresenter;
import edu.scranton.ui.purchase_order.UpdatePurchaseOrderPresenter;
import edu.scranton.ui.purchase_order.ViewAllPurchaseOrdersPresenter;
import edu.scranton.ui.purchase_order.ViewPurchaseOrderPresenter;
import edu.scranton.ui.purchase_order.ViewPurchaseOrdersByCustomerPresenter;

public class PurchaseOrderMenuPresenter {
    private final PurchaseOrderMenuView purchaseOrderMenuView;
    private final Service service;
    private final Scanner scanner;

    private AddPurchaseOrderPresenter addPurchaseOrderPresenter;
    private ViewPurchaseOrderPresenter viewPurchaseOrderPresenter;
    private ViewAllPurchaseOrdersPresenter viewAllPurchaseOrdersPresenter;
    private ViewPurchaseOrdersByCustomerPresenter viewPurchaseOrdersByCustomerPresenter;
    private UpdatePurchaseOrderPresenter updatePurchaseOrderPresenter;
    private DeletePurchaseOrderPresenter deletePurchaseOrderPresenter;

    public PurchaseOrderMenuPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.purchaseOrderMenuView = new PurchaseOrderMenuView(scanner);
    }

    public void begin() {
        while (true) {
            purchaseOrderMenuView.displayMenu();
            int choice = purchaseOrderMenuView.readMenuChoice();
            if (choice == 7) {
                return;
            }
            switch (choice) {
                case 1 -> getAddPurchaseOrderPresenter().begin();
                case 2 -> getViewPurchaseOrderPresenter().begin();
                case 3 -> getViewAllPurchaseOrdersPresenter().begin();
                case 4 -> getViewPurchaseOrdersByCustomerPresenter().begin();
                case 5 -> getUpdatePurchaseOrderPresenter().begin();
                case 6 -> getDeletePurchaseOrderPresenter().begin();
            }
        }
    }

    private AddPurchaseOrderPresenter getAddPurchaseOrderPresenter() {
        if (addPurchaseOrderPresenter == null) {
            addPurchaseOrderPresenter = new AddPurchaseOrderPresenter(service, scanner);
        }
        return addPurchaseOrderPresenter;
    }

    private ViewPurchaseOrderPresenter getViewPurchaseOrderPresenter() {
        if (viewPurchaseOrderPresenter == null) {
            viewPurchaseOrderPresenter = new ViewPurchaseOrderPresenter(service, scanner);
        }
        return viewPurchaseOrderPresenter;
    }

    private ViewAllPurchaseOrdersPresenter getViewAllPurchaseOrdersPresenter() {
        if (viewAllPurchaseOrdersPresenter == null) {
            viewAllPurchaseOrdersPresenter = new ViewAllPurchaseOrdersPresenter(service);
        }
        return viewAllPurchaseOrdersPresenter;
    }

    private ViewPurchaseOrdersByCustomerPresenter getViewPurchaseOrdersByCustomerPresenter() {
        if (viewPurchaseOrdersByCustomerPresenter == null) {
            viewPurchaseOrdersByCustomerPresenter = new ViewPurchaseOrdersByCustomerPresenter(service, scanner);
        }
        return viewPurchaseOrdersByCustomerPresenter;
    }

    private UpdatePurchaseOrderPresenter getUpdatePurchaseOrderPresenter() {
        if (updatePurchaseOrderPresenter == null) {
            updatePurchaseOrderPresenter = new UpdatePurchaseOrderPresenter(service, scanner);
        }
        return updatePurchaseOrderPresenter;
    }

    private DeletePurchaseOrderPresenter getDeletePurchaseOrderPresenter() {
        if (deletePurchaseOrderPresenter == null) {
            deletePurchaseOrderPresenter = new DeletePurchaseOrderPresenter(service, scanner);
        }
        return deletePurchaseOrderPresenter;
    }
}
