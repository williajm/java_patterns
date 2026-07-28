package com.bookshop.structural.decorator;

import com.bookshop.domain.Book;
import java.math.BigDecimal;
import java.util.List;

/** The undecorated component: just books at their cover prices. */
public class BasicOrder implements PricedOrder {

    private final List<Book> books;

    public BasicOrder(List<Book> books) {
        this.books = List.copyOf(books);
    }

    @Override
    public BigDecimal price() {
        return books.stream().map(Book::price).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public String description() {
        return books.size() + " book(s)";
    }
}
