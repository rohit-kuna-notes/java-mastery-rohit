# Java Thread: `run()` vs `start()`

In Java, calling `t1.run()` executes the `run()` method **synchronously on the current (`main`) thread** like a normal method call, whereas calling `t1.start()` asks the JVM to **spawn a new thread** and invoke `run()` asynchronously on that new call stack.

## Key Differences

| Feature | `t1.run()` | `t1.start()` |
| :--- | :--- | :--- |
| **Thread Creation** | Does **not** create a new thread. | Creates a **new OS/JVM thread** with its own call stack. |
| **Execution Context** | Runs on the caller's thread (`main`). | Runs concurrently on the new thread (e.g., `Thread-0`). |
| **Blocking Behavior** | **Blocking** — `main` waits for the loop to finish before moving to the next line. | **Non-blocking** — `main` continues immediately while the new thread runs in parallel. |
| **Invocation Limit** | Can be called multiple times like any standard method. | Can only be called **once** per `Thread` instance (a second call throws `IllegalThreadStateException`). |

---

## What Happens in Your Code

1. **`t1.run();` executes first:** No new thread is created. The `main` thread enters `run()`, prints `Thread: 0` through `Thread: 5` sequentially, and blocks until the loop finishes.
2. **`t1.start();` executes second:** After the first loop completes, `main` requests a new thread (`Thread-0`). The JVM schedules this new thread, which executes `run()` independently and prints `Thread: 0` through `Thread: 5` a second time.

### Verifying the Executing Thread

You can verify which thread is executing each call by printing `Thread.currentThread().getName()` inside `run()`:

```java
package createThread;

public class _2ThreadExtendsExample {
    public static void main(String[] args) {
        Thread t1 = new MyThread();
        t1.run();   // Executes on the 'main' thread
        t1.start(); // Spawns 'Thread-0' and executes concurrently
    }
}

class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " -> " + i);
        }
    }
}
```

### Sample Output

```text
main -> 0
main -> 1
main -> 2
main -> 3
main -> 4
main -> 5
Thread-0 -> 0
Thread-0 -> 1
Thread-0 -> 2
Thread-0 -> 3
Thread-0 -> 4
Thread-0 -> 5
```