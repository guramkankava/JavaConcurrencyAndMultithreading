package volatiles;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

public class Exchanger2 {
    private int value1;
    private int value2;
    private volatile int value3;

    // Volatile write of value3 acts as a release fence — value1 and value2 writes
    // cannot be reordered after value3, so all three are flushed to main memory.
    public void setValues(Values values) {
        this.value1 = values.getValue1();
        this.value2 = values.getValue2();
        this.value3 = values.getValue3();
    }

    // Volatile read of value3 acts as an acquire fence — subsequent reads of value1
    // and value2 cannot be reordered before it, so they see the values flushed by setValues.
    // value3 MUST be read first: reading value1/value2 before the volatile read would leave
    // them unprotected by the acquire fence, and they could see stale cached values.
    public Values getValues() {
        Values values = new Values();
        // Volatile read of value3 forces the CPU to read from RAM (not cache).
        // The acquire fence invalidates cached copies of value1 and value2, so when
        // they are read below, they go to RAM too — not stale cache. The invalidation
        // happens here, but the actual RAM read of value1/value2 happens only once,
        // at the point each field is accessed (not eagerly at the volatile read).
        values.setValue3(this.value3);
        values.setValue1(this.value1);  // cache invalidated → reads from RAM
        values.setValue2(this.value2);  // cache invalidated → reads from RAM
        return values;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    public static class Values {
        private int value1;
        private int value2;
        private int value3;
    }

}
