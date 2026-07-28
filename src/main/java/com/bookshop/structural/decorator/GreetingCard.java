package com.bookshop.structural.decorator;

import java.math.BigDecimal;

/** Adds a greeting card to any order -- decorated or not. */
public class GreetingCard extends OrderExtra {

    public GreetingCard(PricedOrder wrapped) {
        super(wrapped, "greeting card", new BigDecimal("1.25"));
    }
}
