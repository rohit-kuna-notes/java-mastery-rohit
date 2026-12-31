| Interface | Return Type | Abstract Method | Use Case |
| :--- | :--- | :--- | :--- |
| `Supplier<T>` | `T` (Object) | `get()` | Factories, lazy evaluation, `Optional.orElseGet()`, `Stream.generate()` |
| `IntSupplier` | `int` | `getAsInt()` | Returning random ints, counters, IDs |
| `LongSupplier` | `long` | `getAsLong()` | Timestamps, sequence generators |
| `DoubleSupplier` | `double` | `getAsDouble()` | Random decimals, sensor/price readings |
| `BooleanSupplier` | `boolean` | `getAsBoolean()` | Lazy condition checks, feature flags |