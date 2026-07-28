package com.bookshop.behavioral.chainofresponsibility;

import java.util.List;

/**
 * A handler in the chain: performs its own check and, if satisfied, passes the
 * request to the next handler. The chain itself is assembled with {@link #chainOf}.
 */
public abstract class OrderCheck {

    private OrderCheck next;

    /** Links the given checks in order and returns the head of the chain. */
    public static OrderCheck chainOf(List<OrderCheck> checks) {
        if (checks.isEmpty()) {
            throw new IllegalArgumentException("chain needs at least one check");
        }
        for (int i = 0; i < checks.size() - 1; i++) {
            checks.get(i).next = checks.get(i + 1);
        }
        return checks.get(0);
    }

    public final ValidationResult validate(OrderRequest request) {
        ValidationResult result = check(request);
        if (!result.valid() || next == null) {
            return result;
        }
        return next.validate(request);
    }

    protected abstract ValidationResult check(OrderRequest request);
}
