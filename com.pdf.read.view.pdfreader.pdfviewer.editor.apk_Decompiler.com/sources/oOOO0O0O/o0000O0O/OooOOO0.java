package oOOO0O0O.o0000o0O;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooOOO0 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final long Zero = C8368OooOo0o.OooO0o0(0, 0);
    private final long packedValue;

    public /* synthetic */ OooOOO0(long j) {
        this.packedValue = j;
    }

    public static final int BsUTWEAMAI(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return i > i2 ? i2 : i;
    }

    public static final int DxDJysLV5r(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return i > i2 ? i : i2;
    }

    public static final boolean R7N8DF4OVS(long j) {
        return ((int) (j >> 32)) > ((int) (j & 4294967295L));
    }

    public static final boolean Wja3o2vx62(long j, long j2) {
        return j == j2;
    }

    public static String cWbN6pumKk(long j) {
        StringBuilder sb = new StringBuilder("TextRange(");
        sb.append((int) (j >> 32));
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0Oo(sb, (int) (j & 4294967295L), ')');
    }

    public static final boolean eyd3OXAZgV(long j) {
        return ((int) (j >> 32)) == ((int) (j & 4294967295L));
    }

    public final /* synthetic */ long SJowARcXwM() {
        return this.packedValue;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OooOOO0) && this.packedValue == ((OooOOO0) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return cWbN6pumKk(this.packedValue);
    }
}
