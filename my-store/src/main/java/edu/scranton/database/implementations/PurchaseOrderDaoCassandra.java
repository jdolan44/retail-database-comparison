package edu.scranton.database.implementations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.datastax.oss.driver.api.core.CqlSession;

import edu.scranton.database.interfaces.PurchaseOrderDao;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.transfer.NewPurchaseOrderData;

public class PurchaseOrderDaoCassandra implements PurchaseOrderDao {

    private final CqlSession session;

    public PurchaseOrderDaoCassandra(CqlSession session) {
        this.session = session;
    }

    @Override
    public Optional<PurchaseOrder> addPurchaseOrder(NewPurchaseOrderData newPurchaseOrderData) {
        return Optional.empty();
    }

    @Override
    public Optional<PurchaseOrder> getPurchaseOrderById(String id) {
        return Optional.empty();
    }

    @Override
    public List<PurchaseOrder> getAllPurchaseOrders() {
        return new ArrayList<>();
    }

    @Override
    public List<PurchaseOrder> getPurchaseOrdersByCustomerId(String customerId) {
        return new ArrayList<>();
    }

    @Override
    public boolean updatePurchaseOrder(PurchaseOrder purchaseOrder) {
        return false;
    }

    @Override
    public boolean deletePurchaseOrder(String id) {
        return false;
    }

    // maybe need?
    // private LocalDateTime readOrderDate(Object rawOrderDate) {
    // if (rawOrderDate instanceof String orderDateString) {
    // return LocalDateTime.parse(orderDateString);
    // }
    // if (rawOrderDate instanceof Date orderDate) {
    // return
    // Instant.ofEpochMilli(orderDate.getTime()).atZone(ZoneId.systemDefault()).toLocalDateTime();
    // }
    // throw new IllegalArgumentException("Unsupported orderDate value: " +
    // rawOrderDate);
    // }
}
