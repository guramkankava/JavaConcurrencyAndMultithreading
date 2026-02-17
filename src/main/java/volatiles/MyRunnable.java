package volatiles;

public class MyRunnable implements Runnable{

    //volatile guarantees the latest value visibility
    //marking variable as volatile does not fix the concurrency issue
    //volatile guarantees that value written to a field is flushed to a memory from cpu cache/registers
    //volatile guarantees value is read from memory
    //volatile filed flushing also flushes non-volatile fields that appear before the volatile field
    //instruction reordering can break a visibility guarantee
    //- field v is volatile field nv is nonvolatile
    //- nv is declared before v
    //- write to nv is flushed
    //- if reordering moves nv after v
    //- then nv write result is not guaranteed to be flushed
    //volatile happens before prevents reordering
    private volatile int count;

    @Override
    public void run() {
        for (int i = 0; i < 1000_000; i++) {
            synchronized (this) {
                count++;
            }
        }
        System.out.println(Thread.currentThread().getName() + " " + count);
    }
}
