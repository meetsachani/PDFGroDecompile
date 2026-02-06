package oOOO0O0O.o0000oo0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.OooOO0O  reason: case insensitive filesystem */
public final class C1380OooOO0O implements C1368DxDJysLV5r {
    private final int end;
    private final int start;

    public C1380OooOO0O(int i, int i2) {
        this.start = i;
        this.end = i2;
    }

    public final void HISPj7KHQ7(C1389R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "buffer");
        if (r7n8df4ovs.OooO0OO()) {
            r7n8df4ovs.HISPj7KHQ7();
        }
        int OoooO00 = C6676OooO0o.OoooO00(this.start, 0, r7n8df4ovs.SJowARcXwM());
        int OoooO002 = C6676OooO0o.OoooO00(this.end, 0, r7n8df4ovs.SJowARcXwM());
        if (OoooO00 == OoooO002) {
            return;
        }
        if (OoooO00 < OoooO002) {
            r7n8df4ovs.OooO0o0(OoooO00, OoooO002);
        } else {
            r7n8df4ovs.OooO0o0(OoooO002, OoooO00);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1380OooOO0O)) {
            return false;
        }
        C1380OooOO0O oooOO0O = (C1380OooOO0O) obj;
        return this.start == oooOO0O.start && this.end == oooOO0O.end;
    }

    public final int hashCode() {
        return (this.start * 31) + this.end;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingRegionCommand(start=");
        sb.append(this.start);
        sb.append(", end=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.end, ')');
    }
}
