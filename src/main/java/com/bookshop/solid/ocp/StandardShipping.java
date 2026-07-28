package com.bookshop.solid.ocp;

import java.math.BigDecimal;

/** Standard post: 3.00, free for orders of 25.00 or more. */
public class StandardShipping implements ShippingRate {

    @Override
    public String name() {
        return "standard";
    }

    @Override
    public BigDecimal costFor(BigDecimal orderTotal) {
        return orderTotal.compareTo(new BigDecimal("25.00")) >= 0
                ? BigDecimal.ZERO
                : new BigDecimal("3.00");
    }
}
