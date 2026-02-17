package synchronization;

public class SyncExchanger {
    private long counter;
    private Object obj = null;

    public void set(Object obj) {
        synchronized (this) {
            this.obj = obj;
            this.counter++;
        }
    }

    // Race condition: counter++ is outside synchronized, so concurrent threads can
    // read-modify-write the same value, losing increments. It also lacks a
    // happens-before edge, so updated counter values may not be visible to other threads.
    public void setUnsafe(Object obj) {
        this.counter++;
        // Exiting this synchronized block flushes all prior writes (including counter)
        // to main memory, so visibility is technically provided. But that doesn't help —
        // the read-modify-write of counter++ can still interleave between threads before
        // either enters the block, so lost updates remain possible.
        synchronized (this) {
            this.obj = obj;
        }
    }

    // Worse than setUnsafe: counter++ is after the synchronized block, so it has the
    // same race condition (unsynchronized read-modify-write) AND loses the visibility
    // guarantee — no subsequent monitor exit to flush the counter write to main memory.
    public void setEvenMoreUnsafe(Object obj) {
        synchronized (this) {
            this.obj = obj;
        }
        this.counter++;
    }

    public Object get() {
        synchronized (this) {
            return obj;
        }
    }
}
