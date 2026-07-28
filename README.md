# Java Design Patterns -- Bookshop Examples

**Read this as a website:** https://williajm.github.io/java_patterns/

Mainstream design patterns you'll actually meet in real Java codebases, each demonstrated with a
small, self-contained **bookshop** example. No academic filler: only patterns that working Java
developers both *encounter constantly* (in the JDK, Spring, and friends) and *hand-write* in
ordinary application code.

Every pattern has:

- a focused implementation under `src/main/java/com/bookshop/<category>/<pattern>/`
- a `README.md` in the same package explaining the problem, the benefits, and where the pattern
  appears in the wild
- a JUnit test written as **executable documentation** -- read the tests to see the pattern's
  payoff demonstrated, not just described

## The patterns

| Category | Pattern | Bookshop example | Key benefit |
|---|---|---|---|
| Creational | [Builder](src/main/java/com/bookshop/creational/builder/README.md) | Assembling an `Order` with optional gift message, promo code, express delivery | Readable construction of immutable objects; no telescoping constructors |
| Creational | [Factory Method](src/main/java/com/bookshop/creational/factorymethod/README.md) | Creating card/PayPal/gift-card processors from a `PaymentMethod` | Callers never couple to concrete classes; new methods touch one place |
| Creational | [Singleton](src/main/java/com/bookshop/creational/singleton/README.md) | Shop-wide config and feature flags via the enum idiom | Guaranteed single shared instance -- with an honest "prefer DI" caveat |
| Structural | [Adapter](src/main/java/com/bookshop/structural/adapter/README.md) | Wrapping a legacy pence-and-status-codes payment gateway behind a clean interface | Incompatible APIs cooperate; the ugliness is quarantined in one class |
| Structural | [Decorator](src/main/java/com/bookshop/structural/decorator/README.md) | Stacking gift wrap, express handling and greeting card onto an order | Combine extras at runtime without 2^n subclasses |
| Structural | [Facade](src/main/java/com/bookshop/structural/facade/README.md) | One `checkout()` call orchestrating inventory, payment and shipping | The correct sequence is written once; callers can't get it wrong |
| Structural | [Proxy](src/main/java/com/bookshop/structural/proxy/README.md) | A caching stand-in for the distributor's slow remote catalog | Caching/laziness/access control added without touching callers |
| Behavioral | [Strategy](src/main/java/com/bookshop/behavioral/strategy/README.md) | Swappable discount rules: loyalty, bulk, seasonal sale | Pricing rules are configuration, not `if/else` ladders; each testable alone |
| Behavioral | [Observer](src/main/java/com/bookshop/behavioral/observer/README.md) | Email/SMS/dashboard reactions to restocks | Event source is decoupled from its ever-growing list of reactions |
| Behavioral | [Template Method](src/main/java/com/bookshop/behavioral/templatemethod/README.md) | One sales-report skeleton, CSV and HTML variants | The algorithm exists once; formats can't drift apart |
| Behavioral | [Chain of Responsibility](src/main/java/com/bookshop/behavioral/chainofresponsibility/README.md) | Order validation pipeline: stock -> address -> fraud | Checks are independent components; the pipeline is just a list |

## Principles: SOLID + DRY

The same bookshop, applied to design principles rather than patterns. Each package shows the
*good* design in code and the violation as a snippet in its README, with tests demonstrating the
payoff.

| Principle | Bookshop example | Key benefit |
|---|---|---|
| [Single Responsibility](src/main/java/com/bookshop/solid/srp/README.md) | Receipt totals, printing and storage as three classes | A receipt redesign can't break the maths |
| [Open/Closed](src/main/java/com/bookshop/solid/ocp/README.md) | New shipping rates plug in; the quote calculator is never edited | New behaviour without re-risking tested code |
| [Liskov Substitution](src/main/java/com/bookshop/solid/lsp/README.md) | A free sample chapter is *not* a `Purchasable`, so it can't reach the till | Contract violations become compile errors, not incidents |
| [Interface Segregation](src/main/java/com/bookshop/solid/isp/README.md) | `Bookseller`/`StockManager`/`Accountant` roles instead of one fat staff interface | No stubbed methods; till code can't call accounting |
| [Dependency Inversion](src/main/java/com/bookshop/solid/dip/README.md) | `OrderService` depends on gateway/repository interfaces, details injected | Business logic tested with fakes; infrastructure swappable |
| [DRY](src/main/java/com/bookshop/dry/README.md) | One authoritative `Vat` class; receipt and invoice cannot disagree | A rule change is one edit; no silently-drifting copies |

## Anti-patterns, and using all this with judgement

Two docs that keep the rest of the repo honest:

- **[Anti-patterns](docs/anti-patterns.md)** -- the five failure modes you'll actually meet (God
  Class, magic numbers, copy-paste, global mutable state, Golden Hammer), each with its
  counter-example in this repo.
- **[Use with judgement](docs/use-with-judgement.md)** -- none of these are rigid rules. Every
  pattern and principle here has a cost as well as a benefit, overuse is its own anti-pattern, and
  the page gives concrete signals for both over- and under-engineering.

## Running

Requires JDK 17+ and Maven.

```bash
mvn verify   # lints (Checkstyle) and runs every pattern's tests
```

## What's deliberately left out -- and why

Half the Gang of Four catalogue rarely appears in modern application code. Excluded on purpose:

- **Command** -- its niche (tasks as objects) is covered by `Runnable` and lambdas; hand-rolled
  undo stacks are rare.
- **State** -- real projects usually reach for an enum + switch or a state-machine library rather
  than the class-per-state shape.
- **Composite** -- common *inside* UI/tree libraries, rarely hand-written in application code.
- **Iterator** -- absorbed into the language: `Iterable` and for-each.
- **Abstract Factory, Prototype, Bridge, Flyweight, Visitor, Mediator, Memento, Interpreter** --
  superseded by dependency injection, enums and lambdas, or simply too rare to earn a place in a
  "patterns you'll actually use" list.

If you're deciding whether to use a pattern at all: the tests here show the *problem* each pattern
earns its keep on. No matching problem, no pattern -- the simplest code that works wins. The full
argument, including the signals of over- and under-engineering, is in
[Use with judgement](docs/use-with-judgement.md).
