package com.bookshop.solid.ocp;

import java.math.BigDecimal;

/** Next-day courier: flat 7.50. */
public class ExpressShipping implements ShippingRate {

    @Override
    public String name() {
        return "express";
    }

    @Override
    public BigDecimal costFor(BigDecimal orderTotal) {
        return new BigDecimal("7.50");
    }
}
