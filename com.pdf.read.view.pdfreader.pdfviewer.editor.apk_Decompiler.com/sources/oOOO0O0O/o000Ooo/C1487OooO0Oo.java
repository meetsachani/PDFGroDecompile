package oOOO0O0O.o000Ooo;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;

/* renamed from: oOOO0O0O.o000Ooo.OooO0Oo  reason: case insensitive filesystem */
public final class C1487OooO0Oo {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final long Zero = C6887OooO0oo.eyd3OXAZgV(0.0f, 0.0f);
    private final long packedValue;

    public /* synthetic */ C1487OooO0Oo(long j) {
        this.packedValue = j;
    }

    public static final long BsUTWEAMAI(long j, long j2) {
        return C6887OooO0oo.eyd3OXAZgV(Wja3o2vx62(j2) + Wja3o2vx62(j), eyd3OXAZgV(j2) + eyd3OXAZgV(j));
    }

    public static final long DxDJysLV5r(long j, long j2) {
        return C6887OooO0oo.eyd3OXAZgV(Wja3o2vx62(j) - Wja3o2vx62(j2), eyd3OXAZgV(j) - eyd3OXAZgV(j2));
    }

    public static final float Wja3o2vx62(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float eyd3OXAZgV(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public final /* synthetic */ long R7N8DF4OVS() {
        return this.packedValue;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1487OooO0Oo) && this.packedValue == ((C1487OooO0Oo) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        long j = this.packedValue;
        return "(" + Wja3o2vx62(j) + ", " + eyd3OXAZgV(j) + ") px/sec";
    }
}
