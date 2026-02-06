package oOOO0O0O.o000Ooo;

import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o000Ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1481BsUTWEAMAI {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final long Unspecified = C8368OooOo0o.OooO00o(C1482DxDJysLV5r.Unspecified, C1482DxDJysLV5r.Unspecified);
    /* access modifiers changed from: private */
    public static final long Zero;
    private final long packedValue;

    static {
        float f = (float) 0;
        Zero = C8368OooOo0o.OooO00o(f, f);
    }

    public /* synthetic */ C1481BsUTWEAMAI(long j) {
        this.packedValue = j;
    }

    public static String DxDJysLV5r(long j) {
        if (j == Unspecified) {
            return "DpOffset.Unspecified";
        }
        return "(" + C1482DxDJysLV5r.DxDJysLV5r(Wja3o2vx62(j)) + ", " + C1482DxDJysLV5r.DxDJysLV5r(eyd3OXAZgV(j)) + ')';
    }

    public static final float Wja3o2vx62(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("DpOffset is unspecified".toString());
    }

    public static final float eyd3OXAZgV(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("DpOffset is unspecified".toString());
    }

    public final /* synthetic */ long BsUTWEAMAI() {
        return this.packedValue;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1481BsUTWEAMAI) && this.packedValue == ((C1481BsUTWEAMAI) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return DxDJysLV5r(this.packedValue);
    }
}
