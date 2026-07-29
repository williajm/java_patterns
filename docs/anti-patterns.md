# Anti-patterns

The failure modes you'll actually meet. These are shown as snippets only -- deliberately bad code
doesn't belong in `src/` where it might get copied. Each entry links to the counter-example
elsewhere in this repo.

None of these start as sabotage. Each one is a *reasonable shortcut taken one time too many* --
which is why they're worth naming: you recognise the slide while it's still cheap to stop.

## 1. God Class (the Blob)

```java
class BookshopManager {
    // 4,000 lines: pricing, stock, customer emails, the sales report,
    // gift card balances, and the CSV import "for now".
    void doEverything(...) { ... }
}
```

**How it happens:** every new feature is "just one more method" on the class that already has the
data. **The damage:** every change risks everything else; nobody can test (or safely delete)
anything; merge conflicts concentrate in one file. **The counter:** one reason to change per class
-- [SRP](../src/main/java/com/bookshop/solid/srp/README.md) -- and a
[Facade](../src/main/java/com/bookshop/structural/facade/README.md) when callers genuinely want
one entry point over many small parts.

## 2. Magic numbers and strings

```java
if (order.total().compareTo(new BigDecimal("25.00")) >= 0) { ... }  // 25.00 of what? why?
if (status == 3) { refund(order); }                                  // 3 means... shipped? lost?
```

**How it happens:** the value was obvious to whoever typed it, that afternoon. **The damage:** the
business rule is unfindable and unsearchable; when "free shipping over GBP 25" becomes GBP 30, some of
the 25.00s get updated (see [copy-paste programming](#3-copy-paste-programming)); `status == 3`
invites off-by-one bugs no compiler can catch. **The counter:** named constants --
[`StandardShipping`](../src/main/java/com/bookshop/solid/ocp/StandardShipping.java.md)'s
`FREE_SHIPPING_THRESHOLD` names exactly this rule -- and enums --
[`PaymentMethod`](../src/main/java/com/bookshop/creational/simplefactory/PaymentMethod.java.md) makes
invalid payment types unrepresentable, and the compiler checks every `switch` over it.

## 3. Copy-paste programming

```java
class CustomerReceipt { ... net.multiply(new BigDecimal("1.20")) ... }
class SupplierInvoice { ... net.multiply(new BigDecimal("1.20")) ... }
class RefundNote     { ... net.multiply(new BigDecimal("1.175")) ... } // missed in the update
```

**How it happens:** copying working code *feels* safe -- it worked over there. **The damage:** one
piece of knowledge now lives in several places and they drift; every copy must be found for every
change, and the one you miss is a silent bug. **The counter:**
[DRY](../src/main/java/com/bookshop/dry/README.md) -- one authoritative home per piece of
knowledge. (And note DRY's own overuse warning there: deduplicate knowledge, not coincidence.)

## 4. Global mutable state (Singleton abuse)

```java
class Globals {
    static ShopConfig config;
    static Map<String, Book> cache = new HashMap<>();
    static Customer currentCustomer;   // "temporarily", since 2019
}
```

**How it happens:** the first global saves an hour of parameter-plumbing; each next one follows
the precedent. **The damage:** method signatures lie (nothing says `checkout()` reads
`currentCustomer`); tests pass or fail depending on what ran before them; concurrency bugs appear
under load only. **The counter:** the
[Singleton package](../src/main/java/com/bookshop/creational/singleton/README.md) shows the
disciplined version *and* its honest caveat, and
[DIP](../src/main/java/com/bookshop/solid/dip/README.md) shows the alternative: pass dependencies
in through constructors, where they're visible and swappable.

## 5. Golden Hammer (pattern-itis)

```java
public class AbstractBookFactoryStrategyProviderImpl
        implements BookFactoryStrategyProvider {   // it returns... a Book. That's all it does.
```

**How it happens:** patterns get learned, then get *looked for* -- every problem starts resembling
the new hammer. This is the anti-pattern of this very repo's subject matter. **The damage:** five
files and three indirections where a constructor call belonged; readers must unwind ceremony to
find two lines of logic; the codebase optimises for imagined futures over the present. **The
counter:** every pattern here opens with *the problem it solves*. No matching problem, no pattern
-- the full argument is on [Use with judgement](use-with-judgement.md).
