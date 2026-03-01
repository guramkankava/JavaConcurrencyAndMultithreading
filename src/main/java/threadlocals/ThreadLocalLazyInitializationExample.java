package threadlocals;

// This example demonstrates manual lazy initialization of a ThreadLocal value.
// When no initialValue() is provided, get() returns null until set() is called.
// The null-check pattern below defers the initialization to the first actual use,
// which is useful when the value depends on runtime context that isn't available upfront,
// or when creating it is expensive and may not be needed at all.
//
// This is an alternative to overriding initialValue() or using ThreadLocal.withInitial(),
// giving you full control over when and how the value is created per thread.
public class ThreadLocalLazyInitializationExample {

    static void main() {
        ThreadLocal<String> threadLocal = new ThreadLocal<>();

        // First get() on a thread with no prior set() returns null — no value exists yet.
        String s = threadLocal.get();
        if (s == null) {
            // Lazy initialization: value is created only on first access.
            // Each thread goes through this branch independently on its first use.
            threadLocal.set("Hello");
            s = threadLocal.get();
        }
        System.out.println(s);
    }
}
