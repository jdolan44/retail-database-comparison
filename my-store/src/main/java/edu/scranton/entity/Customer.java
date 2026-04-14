package edu.scranton.entity;

import java.util.UUID;

public class Customer {
    private final String id;
    private String name;
    private String address;

    public Customer(String name, String address) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.address = address;
    }

    public Customer(String id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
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
        this.name = newName;
    }

    public void setAddress(String newAddress) {
        this.address = newAddress;
    }

    @Override
    public String toString() {
        return "Customer{id='" + id + "', name='" + name + "', address='" + address + "'}";
    }
}
