package oOOO0O0O.o00000OO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;

public final class eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final long Infinite = Wja3o2vx62.BsUTWEAMAI(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    /* access modifiers changed from: private */
    public static final long Unspecified = Wja3o2vx62.BsUTWEAMAI(Float.NaN, Float.NaN);
    /* access modifiers changed from: private */
    public static final long Zero = Wja3o2vx62.BsUTWEAMAI(0.0f, 0.0f);
    private final long packedValue;

    public /* synthetic */ eyd3OXAZgV(long j) {
        this.packedValue = j;
    }

    public static final float BsUTWEAMAI(long j) {
        return (float) Math.sqrt((double) ((cWbN6pumKk(j) * cWbN6pumKk(j)) + (R7N8DF4OVS(j) * R7N8DF4OVS(j))));
    }

    public static final boolean DxDJysLV5r(long j, long j2) {
        return j == j2;
    }

    public static final long OooO00o(long j, float f) {
        return Wja3o2vx62.BsUTWEAMAI(R7N8DF4OVS(j) * f, cWbN6pumKk(j) * f);
    }

    public static String OooO0O0(long j) {
        if (!Wja3o2vx62.Oooo0OO(j)) {
            return "Offset.Unspecified";
        }
        return "Offset(" + C6887OooO0oo.OoooOOo(R7N8DF4OVS(j)) + ", " + C6887OooO0oo.OoooOOo(cWbN6pumKk(j)) + ')';
    }

    public static final long OyIbF7L6XB(long j, long j2) {
        return Wja3o2vx62.BsUTWEAMAI(R7N8DF4OVS(j2) + R7N8DF4OVS(j), cWbN6pumKk(j2) + cWbN6pumKk(j));
    }

    public static final float R7N8DF4OVS(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    public static final long SJowARcXwM(long j, long j2) {
        return Wja3o2vx62.BsUTWEAMAI(R7N8DF4OVS(j) - R7N8DF4OVS(j2), cWbN6pumKk(j) - cWbN6pumKk(j2));
    }

    public static final float cWbN6pumKk(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Offset is unspecified".toString());
    }

    public final /* synthetic */ long OooO0OO() {
        return this.packedValue;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof eyd3OXAZgV) && this.packedValue == ((eyd3OXAZgV) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return OooO0O0(this.packedValue);
    }
}
