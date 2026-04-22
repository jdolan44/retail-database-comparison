package edu.scranton.ui.purchase_order.views;

import java.util.Scanner;

import edu.scranton.ui.PromptDialogs;

public class DeletePurchaseOrderView {
    private final Scanner scanner;

    public DeletePurchaseOrderView(Scanner scanner) {
        this.scanner = scanner;
    }

    public String getPurchaseOrderId() {
        System.out.print("Enter the ID of the purchase order to delete" + PromptDialogs.CANCEL_ID_HINT);
        return scanner.nextLine();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
