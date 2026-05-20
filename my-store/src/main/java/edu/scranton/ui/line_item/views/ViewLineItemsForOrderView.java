package edu.scranton.ui.line_item.views;

import java.util.List;

import edu.scranton.entity.LineItem;
import edu.scranton.service.Service;
import edu.scranton.ui.EntityDisplay;
import edu.scranton.ui.menu.views.MenuInput;

public class ViewLineItemsForOrderView {

    public void displayRows(Service service, List<LineItem> lineItems) {
        MenuInput.printNumberedList(lineItems, lineItem -> EntityDisplay.lineItemSummary(service, lineItem));
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
