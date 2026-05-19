package edu.scranton;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

import edu.scranton.entity.Customer;
import edu.scranton.entity.Product;
import edu.scranton.entity.PurchaseOrder;
import edu.scranton.service.Service;
import edu.scranton.transfer.NewCustomerData;
import edu.scranton.transfer.NewProductData;
import edu.scranton.transfer.NewPurchaseOrderData;

public class DatabasePopulation {

    private final Service service;

    public DatabasePopulation(Service service) {
        this.service = service;
    }

    public void populate() {
        List<Customer> customers = populateCustomersTable();
        List<Product> products = populateProductsTable();
        List<PurchaseOrder> purchaseOrders = populatePurchaseOrdersTable(customers);
        populateLineItems(purchaseOrders, products);
    }

    public List<Customer> populateCustomersTable() {

        List<Customer> customers = new ArrayList<>();

        List<NewCustomerData> customerData = List.of(
                new NewCustomerData("Jon", "Carbondale"),
                new NewCustomerData("Joseph", "Conshohocken"),
                new NewCustomerData("Emiwee", "Staten Island"),
                new NewCustomerData("Jaime", "El Salvador"),
                new NewCustomerData("Jinlin", "China"),
                new NewCustomerData("Everett", "Old Forge"),
                new NewCustomerData("Will", "Bucks County"),
                new NewCustomerData("Aidan", "Lehman"),
                new NewCustomerData("Dr. Bi", "Clarks Summit"),
                new NewCustomerData("Cassie", "Computer World"));

        for (NewCustomerData customer : customerData) {
            Optional<Customer> optionalCustomer = service.addCustomer(customer);

            if (optionalCustomer.isPresent()) {
                customers.add(optionalCustomer.get());
            }
        }

        return customers;
    }

    public List<Product> populateProductsTable() {

        List<Product> products = new ArrayList<>();

        List<NewProductData> productData = List.of(
                new NewProductData("Chocolate Chip Cookies", "Jonathon Purvis' kryptonite.", 5.0),
                new NewProductData("Chik-Fil-A Nuggets", "Most likely to make Joseph Dolan late to class.", 8.0),
                new NewProductData("Cheesecake", "The greatest love of Emily Alexa's life.", 10.0),
                new NewProductData("Flamin' Hot Cheetos", "You're gonna need a glass of milk.", 4.0),
                new NewProductData("Kit Kat", "This one's for you, Jinlin.", 1.0),
                new NewProductData("Dr. Pepper", "The only thing that compsci majors drink.", 2.0),
                new NewProductData("Granteed's Pizza", "The only thing that compsci majors eat.", 2.0),
                new NewProductData("Pickles", "Ew.", 6.0),
                new NewProductData("Mannings Ice Cream", "Everett allegedly milked the cows there.", 3.0),
                new NewProductData("Nina's Wings", "Don't forget the ranch! Or bleu cheese, I guess.", 20.0));

        for (NewProductData product : productData) {
            Optional<Product> optionalProduct = service.addProduct(product);

            if (optionalProduct.isPresent()) {
                products.add(optionalProduct.get());
            }
        }

        return products;

    }

    public List<PurchaseOrder> populatePurchaseOrdersTable(List<Customer> customers) {

        List<PurchaseOrder> purchaseOrders = new ArrayList<>();

        for (Customer customer : customers) {
            for (int i = 0; i < 2; i++) {
                NewPurchaseOrderData purchaseOrderDatum = new NewPurchaseOrderData(customer.getId(),
                        LocalDateTime.now());
                Optional<PurchaseOrder> optionalPurchaseOrder = service.addPurchaseOrder(purchaseOrderDatum);
                if (optionalPurchaseOrder.isPresent()) {
                    purchaseOrders.add(optionalPurchaseOrder.get());
                }
            }
        }

        return purchaseOrders;

    }

    public void populateLineItems(List<PurchaseOrder> purchaseOrders, List<Product> products) {

        Random random = new Random(12345);

        for (PurchaseOrder purchaseOrder : purchaseOrders) {
            int lineItemCount = random.nextInt(5);
            Set<Integer> usedProductIndexes = new HashSet<>();
            for (int i = 0; i < lineItemCount; i++) {
                int productIndex = random.nextInt(products.size());
                if (!usedProductIndexes.add(productIndex)) {
                    continue;
                }
                int quantity = random.nextInt(100) + 1;
                service.addLineItemToOrder(
                        purchaseOrder.getId(),
                        products.get(productIndex).getId(),
                        quantity);
            }
        }
    }

}