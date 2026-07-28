package com.bookshop.structural.decorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.bookshop.domain.Book;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Decorator -- stacking paid extras onto an order without subclass explosion")
class OrderExtrasTest {

    private final List<Book> books = List.of(
            new Book("978-0134757599", "Refactoring", "Martin Fowler", new BigDecimal("47.99")),
            new Book("978-0134685991", "Effective Java", "Joshua Bloch", new BigDecimal("39.99")));

    @Test
    @DisplayName("an undecorated order is just the cover prices")
    void basicOrder() {
        PricedOrder order = new BasicOrder(books);

        assertEquals(new BigDecimal("87.98"), order.price());
        assertEquals("2 book(s)", order.description());
    }

    @Test
    @DisplayName("extras stack in any combination, each adding its surcharge and receipt line")
    void extrasStack() {
        PricedOrder order = new GiftWrap(new ExpressHandling(new BasicOrder(books)));

        assertEquals(new BigDecimal("95.47"), order.price());
        assertEquals("2 book(s) + express handling + gift wrap", order.description());
    }

    @Test
    @DisplayName("three layers deep works the same way -- clients never know how many layers exist")
    void deepStacking() {
        PricedOrder order = new GreetingCard(new GiftWrap(new ExpressHandling(new BasicOrder(books))));

        assertEquals(new BigDecimal("96.72"), order.price());
    }
}
