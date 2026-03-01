package threadlocals;

// This example demonstrates the difference between ThreadLocal and InheritableThreadLocal.
//
// - ThreadLocal:            each thread has its own isolated slot; child threads do NOT inherit
//                           the parent's value — childThread.get() returns null.
//
// - InheritableThreadLocal: when a child thread is constructed (new Thread(...)), the JVM copies
//                           the parent's current value into the child's own slot. After that the
//                           two slots are fully independent — changes or remove() in one thread
//                           have no effect on the other.
//
// The remove() calls happen before childThread.start() and the output is still unaffected.
// The child received its inherited copy at construction time (new Thread(...)), so by the
// time remove() runs, the child's slot is already independent — clearing t1's slot has no
// reach into the child. Moving remove() to after start() would also be safe for the same reason.
//
// Expected output (order of lines may vary due to scheduling, values are deterministic):
//   childThread:
//   null                  ← regular ThreadLocal is not inherited
//   Hello from thread 1   ← InheritableThreadLocal value was copied at child construction
public class InheritableThreadLocalExample {

    static void main() {
        ThreadLocal<String> threadLocal = new ThreadLocal<>();
        ThreadLocal<String> inheritableThreadLocal = new InheritableThreadLocal<>();

        Thread t1 = new Thread(() -> {
            threadLocal.set("Hello from thread 1");
            inheritableThreadLocal.set("Hello from thread 1");

            // The child inherits the InheritableThreadLocal value HERE, at construction time,
            // not at start() time. The regular ThreadLocal value is never inherited.
            Thread childThread = new Thread(() -> {
                System.out.println("childThread:");
                System.out.println(threadLocal.get());             // null — not inherited
                System.out.println(inheritableThreadLocal.get());  // "Hello from thread 1" — inherited
            });


            // Clears only t1's slots. The child's inherited copy is already independent
            // and remains intact regardless of when these lines execute.
            threadLocal.remove();
            inheritableThreadLocal.remove();

            childThread.start();
        });
        t1.start();
    }
}
