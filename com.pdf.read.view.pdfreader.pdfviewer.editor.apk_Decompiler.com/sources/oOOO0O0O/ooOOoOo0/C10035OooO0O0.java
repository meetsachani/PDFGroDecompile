package oOOO0O0O.ooooOOo0;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.ooooOOo0.OooO0O0  reason: case insensitive filesystem */
public final class C10035OooO0O0 {
    private int counter;
    private byte[] seed;
    private int usageIndex = -1;

    public C10035OooO0O0(byte[] bArr, int i) {
        this.seed = C3607eyd3OXAZgV.OooO0o(bArr);
        this.counter = i;
    }

    public final int HISPj7KHQ7() {
        return this.counter;
    }

    public final byte[] Wja3o2vx62() {
        return C3607eyd3OXAZgV.OooO0o(this.seed);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10035OooO0O0)) {
            return false;
        }
        C10035OooO0O0 oooO0O0 = (C10035OooO0O0) obj;
        if (oooO0O0.counter != this.counter) {
            return false;
        }
        return Arrays.equals(this.seed, oooO0O0.seed);
    }

    public final int hashCode() {
        return this.counter ^ C3607eyd3OXAZgV.OooOoO(this.seed);
    }
}
