package com.bookshop.structural.decorator;

import java.math.BigDecimal;

/** Anything with a price and a receipt line -- a bare order or a wrapped one. */
public interface PricedOrder {

    BigDecimal price();

    String description();
}
