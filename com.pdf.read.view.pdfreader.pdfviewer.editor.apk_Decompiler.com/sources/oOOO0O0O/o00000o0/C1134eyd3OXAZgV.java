package oOOO0O0O.o00000o0;

/* renamed from: oOOO0O0O.o00000o0.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C1134eyd3OXAZgV {
    private static final long Cmyk;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final long Lab;
    /* access modifiers changed from: private */
    public static final long Rgb;
    /* access modifiers changed from: private */
    public static final long Xyz;

    static {
        long j = (long) 3;
        long j2 = j << 32;
        Rgb = (((long) 0) & 4294967295L) | j2;
        Xyz = (((long) 1) & 4294967295L) | j2;
        Lab = j2 | (((long) 2) & 4294967295L);
        Cmyk = (j & 4294967295L) | (((long) 4) << 32);
    }

    public static String BsUTWEAMAI(long j) {
        return DxDJysLV5r(j, Rgb) ? "Rgb" : DxDJysLV5r(j, Xyz) ? "Xyz" : DxDJysLV5r(j, Lab) ? "Lab" : DxDJysLV5r(j, Cmyk) ? "Cmyk" : "Unknown";
    }

    public static final boolean DxDJysLV5r(long j, long j2) {
        return j == j2;
    }
}
