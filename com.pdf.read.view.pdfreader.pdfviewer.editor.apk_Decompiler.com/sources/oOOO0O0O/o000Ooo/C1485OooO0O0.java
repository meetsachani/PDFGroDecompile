package oOOO0O0O.o000Ooo;

/* renamed from: oOOO0O0O.o000Ooo.OooO0O0  reason: case insensitive filesystem */
public abstract class C1485OooO0O0 {
    private static final long UNIT_MASK = 1095216660480L;
    private static final long UNIT_TYPE_EM = 8589934592L;
    private static final long UNIT_TYPE_SP = 4294967296L;
    private static final long UNIT_TYPE_UNSPECIFIED = 0;

    public static final long BsUTWEAMAI(long j, float f) {
        long floatToIntBits = j | (((long) Float.floatToIntBits(f)) & 4294967295L);
        int i = C1484OooO00o.HISPj7KHQ7;
        return floatToIntBits;
    }

    public static final boolean DxDJysLV5r(long j) {
        int i = C1484OooO00o.HISPj7KHQ7;
        return (j & UNIT_MASK) == 0;
    }

    public static final void HISPj7KHQ7(long j) {
        if (!(!DxDJysLV5r(j))) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.".toString());
        }
    }

    public static final long Wja3o2vx62(double d) {
        return BsUTWEAMAI(UNIT_TYPE_SP, (float) d);
    }

    public static final long eyd3OXAZgV(int i) {
        return BsUTWEAMAI(UNIT_TYPE_SP, (float) i);
    }
}
