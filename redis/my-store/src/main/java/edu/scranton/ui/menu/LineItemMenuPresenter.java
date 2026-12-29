package edu.scranton.ui.menu;

import java.util.Scanner;

import edu.scranton.service.Service;
import edu.scranton.ui.line_item.AddLineItemPresenter;
import edu.scranton.ui.line_item.DeleteLineItemPresenter;
import edu.scranton.ui.line_item.UpdateLineItemPresenter;
import edu.scranton.ui.line_item.ViewLineItemPresenter;
import edu.scranton.ui.line_item.ViewLineItemsForOrderPresenter;
import edu.scranton.ui.menu.views.LineItemMenuView;

public class LineItemMenuPresenter {
    private final LineItemMenuView lineItemMenuView;
    private final Service service;
    private final Scanner scanner;

    private AddLineItemPresenter addLineItemPresenter;
    private ViewLineItemPresenter viewLineItemPresenter;
    private ViewLineItemsForOrderPresenter viewLineItemsForOrderPresenter;
    private UpdateLineItemPresenter updateLineItemPresenter;
    private DeleteLineItemPresenter deleteLineItemPresenter;

    public LineItemMenuPresenter(Service service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.lineItemMenuView = new LineItemMenuView(scanner);
    }

    public void begin() {
        while (true) {
            lineItemMenuView.displayMenu();
            int choice = lineItemMenuView.readMenuChoice();
            if (choice == 6) {
                return;
            }
            switch (choice) {
                case 1 -> getAddLineItemPresenter().begin();
                case 2 -> getViewLineItemPresenter().begin();
                case 3 -> getViewLineItemsForOrderPresenter().begin();
                case 4 -> getUpdateLineItemPresenter().begin();
                case 5 -> getDeleteLineItemPresenter().begin();
            }
        }
    }

    private AddLineItemPresenter getAddLineItemPresenter() {
        if (addLineItemPresenter == null) {
            addLineItemPresenter = new AddLineItemPresenter(service, scanner);
        }
        return addLineItemPresenter;
    }

    private ViewLineItemPresenter getViewLineItemPresenter() {
        if (viewLineItemPresenter == null) {
            viewLineItemPresenter = new ViewLineItemPresenter(service, scanner);
        }
        return viewLineItemPresenter;
    }

    private ViewLineItemsForOrderPresenter getViewLineItemsForOrderPresenter() {
        if (viewLineItemsForOrderPresenter == null) {
            viewLineItemsForOrderPresenter = new ViewLineItemsForOrderPresenter(service, scanner);
        }
        return viewLineItemsForOrderPresenter;
    }

    private UpdateLineItemPresenter getUpdateLineItemPresenter() {
        if (updateLineItemPresenter == null) {
            updateLineItemPresenter = new UpdateLineItemPresenter(service, scanner);
        }
        return updateLineItemPresenter;
    }

    private DeleteLineItemPresenter getDeleteLineItemPresenter() {
        if (deleteLineItemPresenter == null) {
            deleteLineItemPresenter = new DeleteLineItemPresenter(service, scanner);
        }
        return deleteLineItemPresenter;
    }
}
