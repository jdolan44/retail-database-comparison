package edu.scranton.transfer;

import java.util.LinkedHashMap;
import java.util.Map;

public record NewCustomerData(String name, String address, Map<String, String> additionalAttributes) {

    public NewCustomerData(String name, String address) {
        this(name, address, Map.of());
    }

    public NewCustomerData {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be null or blank");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("address must not be null or blank");
        }
        name = name.trim();
        address = address.trim();
        if (additionalAttributes == null) {
            additionalAttributes = Map.of();
        } else {
            additionalAttributes = Map.copyOf(new LinkedHashMap<>(additionalAttributes));
        }
    }
}
