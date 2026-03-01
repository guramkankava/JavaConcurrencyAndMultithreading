package threadlocals;

import java.util.Random;

// This example demonstrates that ThreadLocal.initialValue() is NOT shared between threads.
// Each thread that calls threadLocal.get() for the first time receives its own independently
// created MyRecord instance — produced by a separate invocation of initialValue().
// Even though only one ThreadLocal object exists, the JVM maintains a separate value per thread,
// so t1 and t2 will print records with different (random) ids.
public class ThreadLocalInitialValueExample1 {

    static void main() {
        ThreadLocal<MyRecord> threadLocal = new ThreadLocal<>() {
            @Override
            protected MyRecord initialValue() {
                // Called once per thread, the first time that thread calls get().
                // Each thread gets its own Random-generated id — there is no sharing.
                return new MyRecord(new Random().nextInt());
            }
        };

        Thread t1 = new Thread(() -> {
            // t1 has no value yet, so get() triggers initialValue() for t1's slot.
            System.out.println(threadLocal.get());
        });

        Thread t2 = new Thread(() -> {
            // t2 has no value yet, so get() triggers initialValue() for t2's slot,
            // independently of t1 — a separate MyRecord with a different id is created.
            System.out.println(threadLocal.get());
        });

        t1.start();
        t2.start();
    }

    record MyRecord(int id) {}
}
