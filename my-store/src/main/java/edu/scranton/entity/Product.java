package edu.scranton.entity;

import java.util.LinkedHashMap;
import java.util.Map;

public class Product {
    private final String id;
    private String name;
    private String description;
    private double price;
    private Map<String, String> additionalAttributes;

    public Product(String id, String name, String description, double price) {
        this(id, name, description, price, Map.of());
    }

    public Product(String id, String name, String description, double price, Map<String, String> additionalAttributes) {
        this.id = requireNonBlank(id, "id");
        this.name = requireNonBlank(name, "name");
        this.description = normalizeDescription(description);
        this.price = requireNonNegativePrice(price);
        if (additionalAttributes == null) {
            this.additionalAttributes = new LinkedHashMap<>();
        } else {
            this.additionalAttributes = new LinkedHashMap<>(additionalAttributes);
        }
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

    public Map<String, String> getAdditionalAttributes() {
        return Map.copyOf(this.additionalAttributes);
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

    public void setAdditionalAttributes(Map<String, String> additionalAttributes) {
        if (additionalAttributes == null) {
            this.additionalAttributes = new LinkedHashMap<>();
        } else {
            this.additionalAttributes = new LinkedHashMap<>(additionalAttributes);
        }
    }

    @Override
    public String toString() {
        return "Product{id='" + id + "', name='" + name + "', description='" + description + "' price=" + price
                + ", additionalAttributes=" + additionalAttributes + "}";
    }
}
