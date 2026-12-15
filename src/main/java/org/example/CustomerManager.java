package org.example;

import java.util.ArrayList;
import java.util.List;

/** Manages all registered customers. */
public class CustomerManager {
    private static final CustomerManager INSTANCE = new CustomerManager();

    private final List<Customer> customers;

    private CustomerManager() {
        this.customers = new ArrayList<>();
    }

    public static CustomerManager getInstance() {
        return INSTANCE;
    }

    public Customer createCustomer(Customer customer) {
        customers.add(customer);
        return customer;
    }

    public Customer readCustomer(String customerId) {
        return customers.stream().filter(c -> c.getCustomerId().equals(customerId)).findFirst().orElse(null);
    }

    /* Copies name and e-mail of the given customer into the existing customer with the same id. */
    public boolean updateCustomer(Customer customer) {
        Customer existing = (customer == null) ? null : readCustomer(customer.getCustomerId());
        if (existing == null) return false;
        existing.setName(customer.getName()).setEmail(customer.getEmail());
        return true;
    }

    public boolean deleteCustomer(String customerId) {
        Customer existing = readCustomer(customerId);
        return existing != null && customers.remove(existing);
    }

    public List<Customer> readAll() {
        return List.copyOf(customers);
    }

    /* Empties this manager (used before every scenario). */
    public CustomerManager clear() {
        customers.clear();
        return this;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Customers:");
        for (Customer c : customers) sb.append("\n  ").append(c);
        return sb.toString();
    }
}