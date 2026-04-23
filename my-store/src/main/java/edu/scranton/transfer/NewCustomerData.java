package edu.scranton.transfer;

public record NewCustomerData(String name, String address) {

    public NewCustomerData {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be null or blank");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("address must not be null or blank");
        }
        name = name.trim();
        address = address.trim();
    }
}
