package oOOO0O0O.o000Ooo;

/* renamed from: oOOO0O0O.o000Ooo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C1488OyIbF7L6XB {
    /* access modifiers changed from: private */
    public static final long Zero = 0;
    private final long packedValue;

    public /* synthetic */ C1488OyIbF7L6XB(long j) {
        this.packedValue = j;
    }

    public static final boolean Wja3o2vx62(long j, long j2) {
        return j == j2;
    }

    public static String eyd3OXAZgV(long j) {
        return ((int) (j >> 32)) + " x " + ((int) (j & 4294967295L));
    }

    public final /* synthetic */ long DxDJysLV5r() {
        return this.packedValue;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1488OyIbF7L6XB) && this.packedValue == ((C1488OyIbF7L6XB) obj).packedValue;
    }

    public final int hashCode() {
        return Long.hashCode(this.packedValue);
    }

    public final String toString() {
        return eyd3OXAZgV(this.packedValue);
    }
}
