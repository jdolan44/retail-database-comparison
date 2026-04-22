package edu.scranton.ui.line_item.views;

import java.util.List;

import edu.scranton.entity.LineItem;

public class ViewLineItemsForOrderView {

    public void displayRows(List<LineItem> lineItems) {
        for (LineItem item : lineItems) {
            System.out.println(item);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
