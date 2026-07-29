# Decorator

## The problem

Orders can have optional paid extras: gift wrap, express handling, a greeting card -- in any
combination. Modelling combinations as subclasses explodes
(`GiftWrappedExpressOrderWithCard`... 2^n classes for n extras), and baking flags into the order class
means it accretes a field and an `if` for every extra, forever.

## The pattern

Each extra is a thin wrapper implementing the same `PricedOrder` interface and delegating to
whatever it wraps, adding its own surcharge and receipt line. Extras stack at runtime, in any
combination and order:

```java
PricedOrder order = new GiftWrap(new ExpressHandling(new BasicOrder(books)));
order.price();        // books + 4.99 + 2.50
order.description();  // "2 book(s) + express handling + gift wrap"
```

This is exactly how `java.io` works:
`new BufferedInputStream(new GZIPInputStream(new FileInputStream(f)))`.

## Benefits

- **No subclass explosion** -- n extras need n small classes, not 2^n.
- **Compose at runtime** -- the combination is decided when the order is placed, not when the class
  hierarchy is designed.
- **Open/closed** -- a new extra ("signed bookplate") is one new class; nothing existing changes.
- **Transparent to clients** -- checkout code sees a `PricedOrder` and neither knows nor cares how
  many layers are underneath.

## Seen in the wild

`java.io` streams (`BufferedReader`, `GZIPInputStream`...), `Collections.unmodifiableList()`,
`Executors.privilegedCallable()`, Spring's `BeanPostProcessor`-driven wrappers.

## Implementation

- [`PricedOrder`](PricedOrder.java.md) -- the interface every layer shares.
- [`BasicOrder`](BasicOrder.java.md) -- the plain order being wrapped.
- [`OrderExtra`](OrderExtra.java.md) -- the abstract decorator holding the wrapped order.
- [`GiftWrap`](GiftWrap.java.md), [`ExpressHandling`](ExpressHandling.java.md),
  [`GreetingCard`](GreetingCard.java.md) -- the concrete extras.

## Example test

[`OrderExtrasTest`](../../../../../../test/java/com/bookshop/structural/decorator/OrderExtrasTest.java.md)
