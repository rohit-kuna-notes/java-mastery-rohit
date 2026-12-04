# `java.lang.Object` vs. `java.util.Objects`

In Java, **`Object`** and **`Objects`** serve two completely different purposes:

* **`Object`** (singular) is the foundational root class that every Java object inherits from.
* **`Objects`** (plural) is a utility class introduced in Java 7 containing static helper methods to operate on objects safely (especially for null-handling).

---

## Key Differences

| Feature | `java.lang.Object` | `java.util.Objects` |
| :--- | :--- | :--- |
| **Role** | The **root superclass** of the entire Java class hierarchy. | A **`final` utility class** (cannot be instantiated or extended). |
| **Introduced** | Java 1.0 | Java 7 |
| **Package** | `java.lang` (imported automatically) | `java.util` (must be explicitly imported) |
| **Methods** | Instance methods inherited by every class (`equals()`, `hashCode()`, `toString()`, `getClass()`). | `static` helper methods (`Objects.equals()`, `Objects.hash()`, `Objects.requireNonNull()`). |

---

## Why `Objects` Was Added

Before Java 7, developers had to write verbose boilerplate code to avoid `NullPointerException` when calling instance methods on `Object` references:

```java
// Old way: using Object's instance method directly (risks NullPointerException)
boolean isEqual = (this.name != null) ? this.name.equals(emp.name) : (emp.name == null);

// Modern way: using Objects' static utility method (null-safe)
boolean isEqual = Objects.equals(this.name, emp.name);
```

---

## Java Naming Convention

This follows a standard Java naming pattern where a pluralized class name provides `static` helper methods for its singular counterpart:

* **`Object`** (root class) $\rightarrow$ **`Objects`** (utility class)
* **`Collection`** (interface) $\rightarrow$ **`Collections`** (utility class)
* **`Arrays`** $\rightarrow$ utility class for arrays
* **`Paths`** $\rightarrow$ utility class for `Path`