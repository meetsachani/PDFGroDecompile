package oOOO0O0O.o000Ooo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o000Ooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1492cWbN6pumKk {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final long Zero = Wja3o2vx62.HISPj7KHQ7(0, 0);
    private final long packedValue;

    public /* synthetic */ C1492cWbN6pumKk(long j) {
        this.packedValue = j;
    }

    public static long Wja3o2vx62(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = (int) (j >> 32);
        }
        if ((i3 & 2) != 0) {
            i2 = (int) (4294967295L & j);
        }
        return Wja3o2vx62.HISPj7KHQ7(i, i2);
    }

    public static String eyd3OXAZgV(long j) {
        StringBuilder sb = new StringBuilder("(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0Oo(sb, (int) (j & 4294967295L), ')');
    }

    public final /* synthetic */ long DxDJysLV5r() {
        return this.packedValue;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1492cWbN6pumKk) && this.packedValue == ((C1492cWbN6pumKk) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return eyd3OXAZgV(this.packedValue);
    }
}
