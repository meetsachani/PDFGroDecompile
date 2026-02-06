package oOOO0O0O.o00O00O;

import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooOO0 {
    private static final int DEFAULT_INITIAL_CAPACITY = 32;
    private int size;
    private long[] values = new long[32];

    public final void HISPj7KHQ7(long j) {
        int i = this.size;
        long[] jArr = this.values;
        if (i == jArr.length) {
            this.values = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.values;
        int i2 = this.size;
        this.size = i2 + 1;
        jArr2[i2] = j;
    }

    public final long Wja3o2vx62(int i) {
        if (i >= 0 && i < this.size) {
            return this.values[i];
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Invalid index ", ", size is ");
        OooOO0.append(this.size);
        throw new IndexOutOfBoundsException(OooOO0.toString());
    }

    public final int eyd3OXAZgV() {
        return this.size;
    }
}
