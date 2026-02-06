package oOOO0O0O.o00000OO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.o00O00O.HISPj7KHQ7;

public final class R7N8DF4OVS {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final long Unspecified = HISPj7KHQ7.SJowARcXwM(Float.NaN, Float.NaN);
    /* access modifiers changed from: private */
    public static final long Zero = HISPj7KHQ7.SJowARcXwM(0.0f, 0.0f);
    private final long packedValue;

    public /* synthetic */ R7N8DF4OVS(long j) {
        this.packedValue = j;
    }

    public static final float BsUTWEAMAI(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    public static final boolean DxDJysLV5r(long j, long j2) {
        return j == j2;
    }

    public static String OyIbF7L6XB(long j) {
        if (j == Unspecified) {
            return "Size.Unspecified";
        }
        return "Size(" + C6887OooO0oo.OoooOOo(cWbN6pumKk(j)) + ", " + C6887OooO0oo.OoooOOo(BsUTWEAMAI(j)) + ')';
    }

    public static final float R7N8DF4OVS(long j) {
        return Math.min(Math.abs(cWbN6pumKk(j)), Math.abs(BsUTWEAMAI(j)));
    }

    public static final boolean SJowARcXwM(long j) {
        return cWbN6pumKk(j) <= 0.0f || BsUTWEAMAI(j) <= 0.0f;
    }

    public static final float cWbN6pumKk(long j) {
        if (j != Unspecified) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        throw new IllegalStateException("Size is unspecified".toString());
    }

    public static boolean eyd3OXAZgV(long j, Object obj) {
        return (obj instanceof R7N8DF4OVS) && j == ((R7N8DF4OVS) obj).packedValue;
    }

    public final /* synthetic */ long OooO00o() {
        return this.packedValue;
    }

    public final boolean equals(Object obj) {
        return eyd3OXAZgV(this.packedValue, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return OyIbF7L6XB(this.packedValue);
    }
}
