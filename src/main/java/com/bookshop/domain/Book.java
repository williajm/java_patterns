package com.bookshop.domain;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * A book in the shop's catalogue. Immutable -- shared safely across all pattern examples.
 */
public record Book(String isbn, String title, String author, BigDecimal price) {

    public Book {
        Objects.requireNonNull(isbn, "isbn");
        Objects.requireNonNull(title, "title");
        Objects.requireNonNull(author, "author");
        Objects.requireNonNull(price, "price");
        if (price.signum() < 0) {
            throw new IllegalArgumentException("price must not be negative: " + price);
        }
    }
}
