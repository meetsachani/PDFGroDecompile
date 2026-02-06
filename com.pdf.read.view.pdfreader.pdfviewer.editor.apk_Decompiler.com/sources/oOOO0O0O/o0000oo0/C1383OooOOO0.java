package oOOO0O0O.o0000oo0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.OooOOO0  reason: case insensitive filesystem */
public final class C1383OooOOO0 implements C1368DxDJysLV5r {
    private final int end;
    private final int start;

    public C1383OooOOO0(int i, int i2) {
        this.start = i;
        this.end = i2;
    }

    public final void HISPj7KHQ7(C1389R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "buffer");
        int OoooO00 = C6676OooO0o.OoooO00(this.start, 0, r7n8df4ovs.SJowARcXwM());
        int OoooO002 = C6676OooO0o.OoooO00(this.end, 0, r7n8df4ovs.SJowARcXwM());
        if (OoooO00 < OoooO002) {
            r7n8df4ovs.OooO0o(OoooO00, OoooO002);
        } else {
            r7n8df4ovs.OooO0o(OoooO002, OoooO00);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1383OooOOO0)) {
            return false;
        }
        C1383OooOOO0 oooOOO0 = (C1383OooOOO0) obj;
        return this.start == oooOOO0.start && this.end == oooOOO0.end;
    }

    public final int hashCode() {
        return (this.start * 31) + this.end;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.start);
        sb.append(", end=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.end, ')');
    }
}
