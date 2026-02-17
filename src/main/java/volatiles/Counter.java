package volatiles;

public class Counter {
    private volatile int counter;

    // Volatile guarantees visibility (each thread reads the latest value from RAM),
    // but it does NOT guarantee atomicity. This method is not thread-safe because:
    //
    // 1. The check-then-act (if + counter++) is not atomic — two threads can both
    //    read counter == 9, both pass the check, and both increment to 10+.
    //
    // 2. counter++ itself is not atomic — it is three separate operations:
    //    a) read counter from RAM (volatile read)
    //    b) increment in CPU register
    //    c) write result to RAM (volatile write)
    //    Two threads can read the same value, increment independently, and write
    //    the same result — losing one increment.
    //
    // To fix: use synchronized, AtomicInteger, or a lock.
    public boolean increment() {
        if (counter == 10) {
            return false;
        }
        counter++;
        return true;
    }
}
