package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.datastax.oss.driver.api.core.CqlSession;

import edu.scranton.database.interfaces.LineItemDao;
import edu.scranton.entity.LineItem;

public class LineItemDaoCassandra implements LineItemDao {

    private final CqlSession session;

    public LineItemDaoCassandra(CqlSession session) {
        this.session = session;
    }

    @Override
    public boolean addLineItem(LineItem lineItem) {
        return false;

    }

    @Override
    public Optional<LineItem> getLineItem(String purchaseOrderId, int lineNumber) {
        return Optional.empty();
    }

    @Override
    public List<LineItem> getLineItemsForPurchaseOrder(String purchaseOrderId) {
        return new ArrayList<>();
    }

    @Override
    public boolean updateLineItem(LineItem lineItem) {
        return false;
    }

    @Override
    public boolean deleteLineItem(String purchaseOrderId, int lineNumber) {
        return false;
    }
}
