package volatiles;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

public class Exchanger2 {
    private int value1;
    private int value2;
    private volatile int value3;

    // Volatile write of value3 acts as a release fence — value1 and value2 writes
    // cannot be reordered after value3, so all three are flushed to main memory.
    public void setValues(Values values) {
        value1 = values.getValue1();
        value2 = values.getValue2();
        value3 = values.getValue3();
    }

    // Volatile read of value3 acts as an acquire fence — subsequent reads of value1
    // and value2 cannot be reordered before it, so they see the values flushed by setValues.
    // tmp must be used in the return to prevent the JIT from eliminating the volatile read.
    public Values getValues() {
        int tmp = value3;
        return new Values(value1, value2, tmp);
    }

    @Getter
    @Setter
    @AllArgsConstructor
    public static class Values {
        private int value1;
        private int value2;
        private int value3;
    }

}
