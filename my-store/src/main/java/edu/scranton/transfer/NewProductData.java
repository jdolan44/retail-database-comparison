package edu.scranton.transfer;

public record NewProductData(String name, String description, double price) {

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
    }
}
