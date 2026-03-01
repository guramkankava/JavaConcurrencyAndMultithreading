package threadlocals;

// This example demonstrates the basic ThreadLocal API: set(), get(), and remove().
// A single ThreadLocal object is shared between two threads, but each thread maintains
// its own independent value inside it — writes by t1 are never visible to t2 and vice versa.
// The 2-second sleep ensures both threads are alive at the same time, making it clear
// that concurrent access does not cause any cross-thread leakage.
public class ThreadLocalBasicExample {

    public static void main(String[] args) {
        // One ThreadLocal instance, but the JVM keeps a separate storage slot per thread.
        // Calling set() more than once simply overwrites the previous value in that thread's slot:
        //
        //   threadLocal.set("first");
        //   threadLocal.set("second");
        //   threadLocal.get(); // → "second", "first" is gone
        //
        ThreadLocal<String> threadLocal = new ThreadLocal<>();

        Thread t1 = new Thread(() -> {
            // Stores the value only in t1's slot — t2's slot remains unaffected.
            threadLocal.set("Hello from thread 1");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            // Reads back t1's own value; t2's concurrent set() has no influence here.
            System.out.println(threadLocal.get());
            // Clears t1's slot. Important to avoid memory leaks, especially in thread pools
            // where threads are reused and old values would otherwise linger.
            threadLocal.remove();
            // After remove(), get() returns null (no initialValue() is defined).
            System.out.println(threadLocal.get());
        });

        Thread t2 = new Thread(() -> {
            // Stores the value only in t2's slot — completely isolated from t1.
            threadLocal.set("Hello from thread 2");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            // Reads back t2's own value; unaffected by whatever t1 stored or removed.
            System.out.println(threadLocal.get());
            threadLocal.remove();
            System.out.println(threadLocal.get());
        });

        t1.start();
        t2.start();
    }

}
