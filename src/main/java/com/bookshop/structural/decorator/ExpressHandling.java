package com.bookshop.structural.decorator;

import java.math.BigDecimal;

/** Adds express handling to any order -- decorated or not. */
public class ExpressHandling extends OrderExtra {

    public ExpressHandling(PricedOrder wrapped) {
        super(wrapped, "express handling", new BigDecimal("4.99"));
    }
}
