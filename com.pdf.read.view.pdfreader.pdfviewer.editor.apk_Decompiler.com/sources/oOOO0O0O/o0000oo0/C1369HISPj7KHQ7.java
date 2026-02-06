package oOOO0O0O.o0000oo0;

import java.util.List;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1369HISPj7KHQ7 implements C1368DxDJysLV5r {
    private final DxDJysLV5r annotatedString;
    private final int newCursorPosition;

    public C1369HISPj7KHQ7(String str, int i) {
        this.annotatedString = new DxDJysLV5r(str, (List) null, 6);
        this.newCursorPosition = i;
    }

    public final void HISPj7KHQ7(C1389R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "buffer");
        if (r7n8df4ovs.OooO0OO()) {
            r7n8df4ovs.OooO0Oo(r7n8df4ovs.R7N8DF4OVS(), r7n8df4ovs.BsUTWEAMAI(), this.annotatedString.BsUTWEAMAI());
        } else {
            r7n8df4ovs.OooO0Oo(r7n8df4ovs.OooO0O0(), r7n8df4ovs.OooO00o(), this.annotatedString.BsUTWEAMAI());
        }
        int cWbN6pumKk = r7n8df4ovs.cWbN6pumKk();
        int i = this.newCursorPosition;
        int OoooO00 = C6676OooO0o.OoooO00(i > 0 ? (cWbN6pumKk + i) - 1 : (cWbN6pumKk + i) - this.annotatedString.BsUTWEAMAI().length(), 0, r7n8df4ovs.SJowARcXwM());
        r7n8df4ovs.OooO0o(OoooO00, OoooO00);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1369HISPj7KHQ7)) {
            return false;
        }
        C1369HISPj7KHQ7 hISPj7KHQ7 = (C1369HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.annotatedString.BsUTWEAMAI(), hISPj7KHQ7.annotatedString.BsUTWEAMAI()) && this.newCursorPosition == hISPj7KHQ7.newCursorPosition;
    }

    public final int hashCode() {
        return (this.annotatedString.BsUTWEAMAI().hashCode() * 31) + this.newCursorPosition;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.annotatedString.BsUTWEAMAI());
        sb.append("', newCursorPosition=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.newCursorPosition, ')');
    }
}
