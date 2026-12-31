Consumer<T> most used cases :
- Iterating collections (forEach) – Printing, logging, or triggering an action for every item in a List or Stream.
- Debugging streams (peek) – Inspecting elements mid-pipeline without altering the stream.
- Mutating objects in place – Updating a field (e.g., applying a discount or normalizing text) without returning a new object.
- Chaining side effects (andThen) – Doing two things in order on the same item (e.g., log it, then save it).

