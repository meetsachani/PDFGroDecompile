package oOOO0O0O.o000Ooo;

import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o000Ooo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1489R7N8DF4OVS {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final long Unspecified = C8368OooOo0o.OooO0O0(C1482DxDJysLV5r.Unspecified, C1482DxDJysLV5r.Unspecified);
    /* access modifiers changed from: private */
    public static final long Zero;
    private final long packedValue;

    static {
        float f = (float) 0;
        Zero = C8368OooOo0o.OooO0O0(f, f);
    }

    public /* synthetic */ C1489R7N8DF4OVS(long j) {
        this.packedValue = j;
    }

    public static final long BsUTWEAMAI(long j, float f) {
        return C8368OooOo0o.OooO0O0(DxDJysLV5r(j) * f, eyd3OXAZgV(j) * f);
    }

    public static final float DxDJysLV5r(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("DpSize is unspecified".toString());
    }

    public static String R7N8DF4OVS(long j) {
        if (j == Unspecified) {
            return "DpSize.Unspecified";
        }
        return C1482DxDJysLV5r.DxDJysLV5r(DxDJysLV5r(j)) + " x " + C1482DxDJysLV5r.DxDJysLV5r(eyd3OXAZgV(j));
    }

    public static final float eyd3OXAZgV(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("DpSize is unspecified".toString());
    }

    public final /* synthetic */ long cWbN6pumKk() {
        return this.packedValue;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1489R7N8DF4OVS) && this.packedValue == ((C1489R7N8DF4OVS) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return R7N8DF4OVS(this.packedValue);
    }
}
