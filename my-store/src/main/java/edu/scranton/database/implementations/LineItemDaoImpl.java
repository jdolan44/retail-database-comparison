package edu.scranton.database.implementations;

import java.util.List;

import org.neo4j.driver.Driver;

import edu.scranton.database.interfaces.LineItemDao;
import edu.scranton.entity.LineItem;

public class LineItemDaoImpl implements LineItemDao {

    private final Driver driver;

    public LineItemDaoImpl(Driver driver) {
        this.driver = driver;
    }

    @Override
    public void addLineItem(LineItem lineItem) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addLineItem'");
    }

    @Override
    public LineItem getLineItem(String purchaseOrderId, int lineNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getLineItem'");
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getLineItemsForPurchaseOrder'");
    }

    @Override
    public void updateLineItem(LineItem lineItem) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateLineItem'");
    }

    @Override
    public void deleteLineItem(String purchaseOrderId, int lineNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteLineItem'");
    }
}
