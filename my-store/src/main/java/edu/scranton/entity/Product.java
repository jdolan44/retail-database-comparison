package edu.scranton.entity;

import java.util.UUID;

public class Product {
    private final String id;
    private String name;
    private String description;
    private double price;

    public Product(String name, String description, double price) {
        this.id = UUID.randomUUID().toString();
        this.name = requireNonBlank(name, "name");
        this.description = normalizeDescription(description);
        this.price = requireNonNegativePrice(price);
    }

    public Product(String id, String name, String description, double price) {
        this.id = requireNonBlank(id, "id");
        this.name = requireNonBlank(name, "name");
        this.description = normalizeDescription(description);
        this.price = requireNonNegativePrice(price);
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank");
        }
        return value.trim();
    }

    private static String normalizeDescription(String description) {
        if (description == null) {
            return "";
        }
        return description.trim();
    }

    private static double requireNonNegativePrice(double price) {
        if (Double.isNaN(price) || price < 0) {
            throw new IllegalArgumentException("price must be a non-negative number");
        }
        return price;
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public double getPrice() {
        return this.price;
    }

    public void setName(String newName) {
        this.name = requireNonBlank(newName, "name");
    }

    public void setDescription(String newDesc) {
        this.description = normalizeDescription(newDesc);
    }

    public void setPrice(double newPrice) {
        this.price = requireNonNegativePrice(newPrice);
    }

    @Override
    public String toString() {
        return "Product{id='" + id + "', name='" + name + "', price=" + price + "}";
    }
}
