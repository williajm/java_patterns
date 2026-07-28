package com.bookshop.solid.dip;

import java.util.List;

/** Abstraction for order storage -- in-memory today, PostgreSQL tomorrow, same service. */
public interface OrderRepository {

    void save(PlacedOrder order);

    List<PlacedOrder> forCustomer(String customerId);
}
