# Java `Optional<T>` — Revisable Notes

A container object that may or may not hold a non-null value. Its main job is to **prevent `NullPointerException`s** and force explicit handling of missing values—primarily as a **method return type**.

## 1. Creation

| Method | Behavior | When to Use |
| :--- | :--- | :--- |
| `Optional.of(value)` | Wraps a non-null value; throws **`NullPointerException`** immediately if `null`. | When you are 100% sure the value is not `null`. |
| `Optional.ofNullable(value)` | Wraps the value if non-null, or returns `Optional.empty()` if `null`. | **Most common.** When the value might be `null`. |
| `Optional.empty()` | Returns an empty `Optional` instance. | When returning "no result" from a method. |

```java
Optional<String> opt1 = Optional.of("Java");       // OK
Optional<String> opt2 = Optional.ofNullable(null); // Optional.empty()
Optional<String> opt3 = Optional.empty();          // Optional.empty()
```

---

## 2. Unwrapping & Defaults (`orElse*` Family)

| Method | Evaluates Only If Empty? | Best For |
| :--- | :--- | :--- |
| `orElse(T other)` | **No** (always evaluated!) | Cheap, pre-computed constants (`"Guest"`, `0`, `List.of()`) |
| `orElseGet(Supplier)` | **Yes** (lazy) | Expensive calls, DB queries, `UUID.randomUUID()`, new objects |
| `orElseThrow()` | Yes | Throws `NoSuchElementException` (Java 10+) |
| `orElseThrow(Supplier)` | Yes | Throws a custom exception (e.g., `IllegalArgumentException`) |
| `get()` | — | **Avoid** unless guaranteed present (throws `NoSuchElementException`) |

```java
Optional<String> user = Optional.of("Alice");

// orElse() ALWAYS runs createDefault(), even though "Alice" is present!
String a = user.orElse(createDefault());

// orElseGet() NEVER runs createDefault() because "Alice" is present.
String b = user.orElseGet(() -> createDefault());

// orElseThrow() with custom exception
String c = user.orElseThrow(() -> new IllegalStateException("User missing"));
```

---

## 3. Transforming & Filtering

| Method | Interface Used | What It Does |
| :--- | :--- | :--- |
| `map(fn)` | `Function<T, R>` | Transforms value if present; wraps result in `Optional<R>`. |
| `flatMap(fn)` | `Function<T, Optional<R>>` | Prevents nested `Optional<Optional<R>>` when mapper already returns `Optional`. |
| `filter(pred)` | `Predicate<T>` | Keeps value if predicate passes; else returns `Optional.empty()`. |
| `or(supplier)` | `Supplier<Optional<T>>` | (Java 9+) Returns this `Optional` if present, else returns a fallback `Optional`. |

```java
record User(String name, Optional<String> email) {}
User alice = new User("Alice", Optional.of("alice@example.com"));

// map + filter + orElse
String upperName = Optional.ofNullable(alice)
        .map(User::name)
        .filter(n -> n.startsWith("A"))
        .map(String::toUpperCase)
        .orElse("UNKNOWN"); // "ALICE"

// flatMap (avoids Optional<Optional<String>>)
String email = Optional.ofNullable(alice)
        .flatMap(User::email)
        .orElse("no-email@example.com"); // "alice@example.com"

// or() fallback to another Optional
Optional<String> primary = Optional.empty();
Optional<String> backup = Optional.of("backup-value");
String result = primary.or(() -> backup).orElse("default"); // "backup-value"
```

---

## 4. Checking & Side Effects

| Method | Interface Used | What It Does |
| :--- | :--- | :--- |
| `isPresent()` / `isEmpty()` | None | Returns `boolean` (`isEmpty()` added in Java 11). |
| `ifPresent(action)` | `Consumer<T>` | Runs action only if a value is present. |
| `ifPresentOrElse(action, emptyAction)` | `Consumer<T>`, `Runnable` | (Java 9+) Runs `action` if present, else `emptyAction`. |
| `stream()` | None | (Java 9+) Converts `Optional<T>` to a 0- or 1-element `Stream<T>`. |

```java
Optional<String> token = Optional.of("abc123");

// Side effect if present
token.ifPresent(t -> System.out.println("Token: " + t));

// If / Else in one line
token.ifPresentOrElse(
    t -> System.out.println("Found: " + t),
    () -> System.out.println("Token missing!")
);
```

---

## 5. Rules of Thumb (Do's & Don'ts)

* **Do** use `Optional` as a **method return type** when a result might legitimately be absent.
* **Don't** use `Optional` as a method parameter, class field, or inside collections (`List<Optional<T>>`, `Map` key).
* **Don't** return `null` from a method whose return type is `Optional<T>` — always return `Optional.empty()`.
* **Don't** write `if (opt.isPresent()) return opt.get(); else return x;` — use `opt.orElse(x)`.