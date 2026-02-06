package oOOO0O0O.oOo0000O;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

public final class o00O0000 {
    private static final int THREE_DECIMAL_PLACES_SCALE_UP = 1000;
    public final AtomicInteger DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public o00O0000(float f, float f2) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.DxDJysLV5r = atomicInteger;
        this.eyd3OXAZgV = (int) (f2 * 1000.0f);
        int i = (int) (f * 1000.0f);
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i / 2;
        atomicInteger.set(i);
    }

    public final boolean HISPj7KHQ7() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            atomicInteger = this.DxDJysLV5r;
            i = atomicInteger.get();
            if (i == 0) {
                return false;
            }
            i2 = i - 1000;
        } while (!atomicInteger.compareAndSet(i, Math.max(i2, 0)));
        return i2 > this.Wja3o2vx62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o00O0000)) {
            return false;
        }
        o00O0000 o00o0000 = (o00O0000) obj;
        return this.HISPj7KHQ7 == o00o0000.HISPj7KHQ7 && this.eyd3OXAZgV == o00o0000.eyd3OXAZgV;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.HISPj7KHQ7), Integer.valueOf(this.eyd3OXAZgV)});
    }
}
