package edu.scranton.entity;

import java.util.LinkedHashMap;
import java.util.Map;

public class Customer {
    private final String id;
    private String name;
    private String address;
    private Map<String, String> additionalAttributes;

    public Customer(String id, String name, String address) {
        this(id, name, address, Map.of());
    }

    public Customer(String id, String name, String address, Map<String, String> additionalAttributes) {
        this.id = requireNonBlank(id, "id");
        this.name = requireNonBlank(name, "name");
        this.address = requireNonBlank(address, "address");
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

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getAddress() {
        return this.address;
    }

    public Map<String, String> getAdditionalAttributes() {
        return Map.copyOf(this.additionalAttributes);
    }

    public void setName(String newName) {
        this.name = requireNonBlank(newName, "name");
    }

    public void setAddress(String newAddress) {
        this.address = requireNonBlank(newAddress, "address");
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
        return "Customer{id='" + id + "', name='" + name + "', address='" + address
                + "', additionalAttributes=" + additionalAttributes + "}";
    }
}
