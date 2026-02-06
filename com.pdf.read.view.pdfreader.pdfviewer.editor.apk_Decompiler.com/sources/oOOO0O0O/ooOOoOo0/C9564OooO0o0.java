package oOOO0O0O.oOOoOOO0;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOoOOO0.OooO0o0  reason: case insensitive filesystem */
public final class C9564OooO0o0 implements Comparable {
    private int generation;
    private final long number;

    public C9564OooO0o0(C9562OooO0Oo oooO0Oo) {
        this(oooO0Oo.Oooo0o0(), oooO0Oo.Oooo000());
    }

    public final int HISPj7KHQ7() {
        return this.generation;
    }

    public final long Wja3o2vx62() {
        return this.number;
    }

    public final int compareTo(Object obj) {
        C9564OooO0o0 oooO0o0 = (C9564OooO0o0) obj;
        int i = (this.number > oooO0o0.number ? 1 : (this.number == oooO0o0.number ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        if (i <= 0) {
            int i2 = this.generation;
            int i3 = oooO0o0.generation;
            if (i2 < i3) {
                return -1;
            }
            if (i2 <= i3) {
                return 0;
            }
        }
        return 1;
    }

    public final boolean equals(Object obj) {
        C9564OooO0o0 oooO0o0 = obj instanceof C9564OooO0o0 ? (C9564OooO0o0) obj : null;
        return oooO0o0 != null && oooO0o0.number == this.number && oooO0o0.generation == this.generation;
    }

    public final int hashCode() {
        return Long.valueOf((this.number << 4) + ((long) this.generation)).hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.number);
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        return C2371HISPj7KHQ7.OooO0o0(sb, this.generation, " R");
    }

    public C9564OooO0o0(long j, int i) {
        this.number = j;
        this.generation = i;
    }
}
