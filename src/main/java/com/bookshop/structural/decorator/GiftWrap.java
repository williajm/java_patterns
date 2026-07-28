package com.bookshop.structural.decorator;

import java.math.BigDecimal;

/** Adds gift wrapping to any order -- decorated or not. */
public class GiftWrap extends OrderExtra {

    public GiftWrap(PricedOrder wrapped) {
        super(wrapped, "gift wrap", new BigDecimal("2.50"));
    }
}
