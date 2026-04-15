package edu.scranton.transfer;

import edu.scranton.entity.Customer;

public record CustomerSpending(Customer customer, double spending) {
}
