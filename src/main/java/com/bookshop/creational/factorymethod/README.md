# Factory Method

## The problem

Checkout has to charge customers via card, PayPal, or gift card. If checkout code does
`new CardProcessor()` / `new PayPalProcessor()` directly, every place that takes a payment knows
about every concrete class -- and adding a payment method means hunting down all of them.

## The pattern

Creation is centralised behind one factory method. Callers name *what* they want
(a `PaymentMethod`), not *how* it's built:

```java
PaymentProcessor processor = PaymentProcessors.forMethod(PaymentMethod.PAYPAL);
PaymentReceipt receipt = processor.process(total);
```

The concrete classes are `private` nested types -- clients *cannot* couple to them even if they try.
This is the shape the pattern almost always takes in modern Java: a static factory method returning
an interface. (The GoF "subclass overrides the creator" variant survives mostly inside frameworks.)

## Benefits

- **Decoupling** -- checkout depends only on the `PaymentProcessor` interface; concrete classes can
  be renamed, replaced, or rewritten freely.
- **One place to change** -- supporting a new payment method touches the factory and nothing else;
  the exhaustive `switch` over the enum makes the compiler flag any case you forget.
- **Hidden implementation choice** -- the factory may return a new instance, a cached one, or a
  subtype; callers can't tell and don't care.

## Seen in the wild

`List.of()`, `Optional.of()`, `Files.newBufferedReader()`, JDBC's `DriverManager.getConnection()`,
`Executors.newFixedThreadPool()`, Spring's `FactoryBean`.

## Implementation

- [`PaymentProcessors`](PaymentProcessors.java.md) -- the factory; the concrete processors are its
  `private` nested classes.
- [`PaymentProcessor`](PaymentProcessor.java.md) -- the interface callers depend on.
- [`PaymentMethod`](PaymentMethod.java.md) -- the enum naming what callers can ask for.
- [`PaymentReceipt`](PaymentReceipt.java.md) -- the result type.

## Example test

[`PaymentProcessorsTest`](../../../../../../test/java/com/bookshop/creational/factorymethod/PaymentProcessorsTest.java.md)
