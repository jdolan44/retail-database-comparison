package edu.scranton.entity;

import java.util.UUID;

public class Customer {
    private final String id;
    private String name;
    private String address;

    public Customer(String name, String address) {
        this.id = UUID.randomUUID().toString();
        this.name = requireNonBlank(name, "name");
        this.address = requireNonBlank(address, "address");
    }

    public Customer(String id, String name, String address) {
        this.id = requireNonBlank(id, "id");
        this.name = requireNonBlank(name, "name");
        this.address = requireNonBlank(address, "address");
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank");
        }
        return value.trim();
    }

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getAddress() {
        return this.address;
    }

    public void setName(String newName) {
        this.name = requireNonBlank(newName, "name");
    }

    public void setAddress(String newAddress) {
        this.address = requireNonBlank(newAddress, "address");
    }

    @Override
    public String toString() {
        return "Customer{id='" + id + "', name='" + name + "', address='" + address + "'}";
    }
}
