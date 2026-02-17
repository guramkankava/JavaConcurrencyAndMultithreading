package synchronization;

import java.util.function.Consumer;

public class SynchronizedLambda {

    private static Object obj;

    private static void consumeObject(Consumer<Object> consumer) {
        consumer.accept(new Object().toString().toUpperCase());
    }

    public synchronized static void setObj(Object obj) {
        SynchronizedLambda.obj = obj;
    }

    public static void main(String[] args) {
        consumeObject((arg) -> {
            synchronized (SynchronizedLambda.class) {
                System.out.println(arg);
            }
        });
    }
}
