package com.bookshop.domain;

import java.util.Objects;

/**
 * A shop customer. {@code loyaltyYears} is how long they have held a loyalty card (0 = none).
 */
public record Customer(String id, String name, String email, int loyaltyYears) {

    public Customer {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(email, "email");
        if (loyaltyYears < 0) {
            throw new IllegalArgumentException("loyaltyYears must not be negative: " + loyaltyYears);
        }
    }
}
