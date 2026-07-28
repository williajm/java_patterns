package com.bookshop.behavioral.observer;

import com.bookshop.domain.Book;

/** The observer: implement this to be told when a book is back in stock. */
@FunctionalInterface
public interface StockListener {

    void onBackInStock(Book book);
}
