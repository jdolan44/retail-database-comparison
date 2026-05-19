package edu.scranton.transfer;

import java.util.LinkedHashMap;
import java.util.Map;

public record NewProductData(String name, String description, double price, Map<String, String> additionalAttributes) {

    public NewProductData(String name, String description, double price) {
        this(name, description, price, Map.of());
    }

    public NewProductData {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be null or blank");
        }
        if (description == null) {
            description = "";
        }
        if (Double.isNaN(price) || price < 0) {
            throw new IllegalArgumentException("price must be a non-negative number");
        }
        name = name.trim();
        description = description.trim();
        if (additionalAttributes == null) {
            additionalAttributes = Map.of();
        } else {
            additionalAttributes = Map.copyOf(new LinkedHashMap<>(additionalAttributes));
        }
    }
}
