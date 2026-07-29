package com.bookshop.creational.simplefactory;

import java.math.BigDecimal;

/** What the checkout code depends on -- never a concrete processor class. */
public interface PaymentProcessor {

    PaymentReceipt process(BigDecimal amount);
}
