package oOOO0O0O.ooooOOo0;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.ooooOOo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C10058R7N8DF4OVS {
    private int counter;
    private byte[] seed;

    public C10058R7N8DF4OVS(byte[] bArr, int i) {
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
        if (!(obj instanceof C10058R7N8DF4OVS)) {
            return false;
        }
        C10058R7N8DF4OVS r7n8df4ovs = (C10058R7N8DF4OVS) obj;
        if (r7n8df4ovs.counter != this.counter) {
            return false;
        }
        return Arrays.equals(this.seed, r7n8df4ovs.seed);
    }

    public final int hashCode() {
        return this.counter ^ C3607eyd3OXAZgV.OooOoO(this.seed);
    }
}
