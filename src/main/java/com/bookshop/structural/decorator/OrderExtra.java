package com.bookshop.structural.decorator;

import java.math.BigDecimal;

/**
 * Base decorator: wraps another {@link PricedOrder} and adds a surcharge and a
 * receipt line on top of whatever the wrapped order already costs.
 */
public abstract class OrderExtra implements PricedOrder {

    private final PricedOrder wrapped;
    private final String label;
    private final BigDecimal surcharge;

    protected OrderExtra(PricedOrder wrapped, String label, BigDecimal surcharge) {
        this.wrapped = wrapped;
        this.label = label;
        this.surcharge = surcharge;
    }

    @Override
    public BigDecimal price() {
        return wrapped.price().add(surcharge);
    }

    @Override
    public String description() {
        return wrapped.description() + " + " + label;
    }
}
