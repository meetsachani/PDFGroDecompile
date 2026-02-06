package oOOO0O0O.o0000oo0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1391Wja3o2vx62 implements C1368DxDJysLV5r {
    private final int lengthAfterCursor;
    private final int lengthBeforeCursor;

    public C1391Wja3o2vx62(int i, int i2) {
        this.lengthBeforeCursor = i;
        this.lengthAfterCursor = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were ", " and ", " respectively.").toString());
        }
    }

    public final void HISPj7KHQ7(C1389R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "buffer");
        r7n8df4ovs.Wja3o2vx62(r7n8df4ovs.OooO00o(), Math.min(r7n8df4ovs.OooO00o() + this.lengthAfterCursor, r7n8df4ovs.SJowARcXwM()));
        r7n8df4ovs.Wja3o2vx62(Math.max(0, r7n8df4ovs.OooO0O0() - this.lengthBeforeCursor), r7n8df4ovs.OooO0O0());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1391Wja3o2vx62)) {
            return false;
        }
        C1391Wja3o2vx62 wja3o2vx62 = (C1391Wja3o2vx62) obj;
        return this.lengthBeforeCursor == wja3o2vx62.lengthBeforeCursor && this.lengthAfterCursor == wja3o2vx62.lengthAfterCursor;
    }

    public final int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeleteSurroundingTextCommand(lengthBeforeCursor=");
        sb.append(this.lengthBeforeCursor);
        sb.append(", lengthAfterCursor=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.lengthAfterCursor, ')');
    }
}
