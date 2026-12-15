package org.example;

import java.util.Locale;

/** A registered customer with a prepaid credit. */
public class Customer {
    private final String customerId;
    private String name;
    private String email;
    private double credit;

    public Customer(String customerId) {
        this.customerId = customerId;
        this.credit = 0.0;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getCredit() {
        return credit;
    }

    public Customer setName(String name) {
        this.name = name;
        return this;
    }

    public Customer setEmail(String email) {
        this.email = email;
        return this;
    }

    public Customer addCredit(double amount) {
        this.credit += amount;
        return this;
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "%s: %s, %s, credit %.2f EUR", customerId, name, email, credit);
    }
}