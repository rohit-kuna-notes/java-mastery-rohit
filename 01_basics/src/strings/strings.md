# Java `String` — Revisable Notes

A structured guide to Java `String`, ordered from **why it behaves the way it does in memory**, to **everyday methods**, to **when to switch to `StringBuilder`**.

---

## 1. Why `String` Is Special: Immutability & the String Pool

1. **Immutability:** Once a `String` is created, it **cannot be changed**. Methods that look like they modify a `String` (`toUpperCase()`, `replace()`, `trim()`) actually create and return a **brand-new `String`**.
2. **String Pool:** Java stores string literals (`"Java"`) in a special area of heap memory called the **String Pool**. Reusing the same literal points to the same object; `new String("Java")` bypasses the pool and forces a new object.

```java
String a = "Java";
String b = "Java";
String c = new String("Java");

System.out.println(a == b);      // true  (same object in String Pool)
System.out.println(a == c);      // false (different objects in memory)
System.out.println(a.equals(c)); // true  (same character content!)
```

> **Golden Rule:** Always compare string *content* with `.equals()`, never `==` (`==` compares memory addresses).

---

## 2. Inspecting & Checking

Guard against empty or whitespace-only inputs before doing any work.

| Method | Return Type | What It Does | Example |
| :--- | :--- | :--- | :--- |
| **`length()`** | `int` | Number of characters | `"Hi".length()` → `2` |
| **`isEmpty()`** | `boolean` | `true` only if `length() == 0` | `" ".isEmpty()` → `false` |
| **`isBlank()`** | `boolean` | (Java 11+) `true` if empty **or** only whitespace | `"   ".isBlank()` → `true` |
| **`charAt(i)`** | `char` | Character at index `i` (0-based) | `"Java".charAt(1)` → `'a'` |

```java
String input = "   ";
System.out.println(input.isEmpty()); // false (has 3 spaces)
System.out.println(input.isBlank()); // true  (no real text)
```

---

## 3. Comparing Strings

| Method | What It Does | Example |
| :--- | :--- | :--- |
| **`equals(str)`** | Exact, case-sensitive match | `"Java".equals("java")` → `false` |
| **`equalsIgnoreCase(str)`** | Case-insensitive match | `"Java".equalsIgnoreCase("java")` → `true` |
| **`compareTo(str)`** | Alphabetical/lexicographical order (`<0`, `0`, `>0`) | `"a".compareTo("b")` → `-1` |

*Tip:* Call `.equals()` on the **constant** literal (`"ADMIN".equals(role)`) to avoid `NullPointerException`.

---

## 4. Searching Inside a String

| Method | Return Type | What It Does | Example |
| :--- | :--- | :--- | :--- |
| **`contains(s)`** | `boolean` | Checks if substring exists anywhere | `"hello world".contains("world")` → `true` |
| **`startsWith(prefix)`** | `boolean` | Checks beginning of string | `"photo.png".startsWith("photo")` → `true` |
| **`endsWith(suffix)`** | `boolean` | Checks end of string | `"photo.png".endsWith(".png")` → `true` |
| **`indexOf(s)`** | `int` | First index of `s` (or `-1` if not found) | `"banana".indexOf("na")` → `2` |
| **`lastIndexOf(s)`** | `int` | Last index of `s` (or `-1` if not found) | `"banana".lastIndexOf("na")` → `4` |

---

## 5. Extracting, Cleaning & Transforming (Returns a *New* String)

Always **assign the result back** to a variable—calling `s.trim();` alone does nothing because `String` is immutable.

| Method | What It Does | Example |
| :--- | :--- | :--- |
| **`substring(start, end)`** | Slices from `start` (inclusive) to `end` (exclusive) | `"Java17".substring(0, 4)` → `"Java"` |
| **`trim()`** | Removes leading/trailing ASCII spaces (`<= '\u0020'`) | `" hi ".trim()` → `"hi"` |
| **`strip()`** | (Java 11+) Modern `trim()` that handles **Unicode** whitespace | `" hi \u2000".strip()` → `"hi"` |
| **`toLowerCase()` / `toUpperCase()`** | Changes case | `"Hi".toUpperCase()` → `"HI"` |
| **`replace(old, new)`** | Replaces all literal occurrences | `"a-b-c".replace("-", "_")` → `"a_b_c"` |
| **`replaceAll(regex, new)`** | Replaces using a **Regular Expression** | `"a1b2".replaceAll("\\d", "")` → `"ab"` |
| **`repeat(n)`** | (Java 11+) Repeats the string `n` times | `"ha".repeat(3)` → `"hahaha"` |

---

## 6. Splitting, Joining & Formatting

| Method | What It Does | Example |
| :--- | :--- | :--- |
| **`split(regex)`** | Breaks a `String` into a `String[]` array | `"a,b,c".split(",")` → `["a", "b", "c"]` |
| **`String.join(delim, items)`** | Joins array/list elements with a delimiter | `String.join("-", "2026", "12", "31")` → `"2026-12-31"` |
| **`formatted(args...)`** | (Java 15+) Clean string formatting | `"Hi %s, age %d".formatted("Ali", 25)` → `"Hi Ali, age 25"` |
| **`String.valueOf(x)`** | Safely converts any primitive/object to `String` | `String.valueOf(42)` → `"42"` |

---

## 7. Why `StringBuilder` Exists (The Loop Problem)

Concatenating immutable `String`s inside a loop creates a new object on every iteration ($O(n^2)$ time and wasted memory).

* **`String`**: Fixed text or 1–2 modifications (immutable, thread-safe).
* **`StringBuilder`**: Building/modifying text **in a loop** (mutable, fast, **not** thread-safe).
* **`StringBuffer`**: Same as `StringBuilder`, but synchronized/thread-safe (rarely needed today).

```java
// BAD: Creates a brand new String object 1,000 times
String s = "";
for (int i = 0; i < 1000; i++) {
    s += i;
}

// GOOD: Modifies one mutable buffer in place
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.append(i);
}
String result = sb.toString();
```

---

## 8. Rules of Thumb (Do's & Don'ts)

* **Do** use `.equals()` for content comparison and `.isBlank()` instead of `.trim().isEmpty()`.
* **Do** use `.strip()` over `.trim()` in Java 11+ for proper Unicode handling.
* **Do** use `StringBuilder` when concatenating strings inside loops.
* **Don't** forget to reassign the return value when transforming a `String` (`str = str.toUpperCase();`).
* **Don't** use `replaceAll()` for plain text—use `replace()` because `replaceAll()` compiles a regex every time.

# Exercise
- Design method to clean strings "hdn   % hshd ^ 89" -> only alpha chars

