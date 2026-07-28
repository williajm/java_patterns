package com.bookshop.creational.factorymethod;

import java.math.BigDecimal;

/** What the checkout code depends on -- never a concrete processor class. */
public interface PaymentProcessor {

    PaymentReceipt process(BigDecimal amount);
}
