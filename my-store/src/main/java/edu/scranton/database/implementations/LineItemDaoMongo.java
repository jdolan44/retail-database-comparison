package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;

import com.mongodb.client.MongoDatabase;

import edu.scranton.database.interfaces.LineItemDao;
import edu.scranton.entity.LineItem;

public class LineItemDaoMongo implements LineItemDao {

    private final MongoDatabase driver;

    public LineItemDaoMongo(MongoDatabase driver) {
        this.driver = driver;
    }

    @Override
    public boolean addLineItem(LineItem lineItem) {
        return false; // TODO
    }

    @Override
    public LineItem getLineItem(String purchaseOrderId, int lineNumber) {
        return null; // TODO
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        return new ArrayList<>(); // TODO
    }

    @Override
    public boolean updateLineItem(LineItem lineItem) {
        return false; // TODO
    }

    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        return false; // TODO
    }
}
