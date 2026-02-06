package oOOO0O0O.oO00o0Oo;

/* renamed from: oOOO0O0O.oO00o0Oo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C7420DxDJysLV5r {
    private static final int MAX_FRACTION_DIGITS = 5;
    private static final long[] POWER_OF_TENS;
    private static final int[] POWER_OF_TENS_INT;

    static {
        long[] jArr = new long[19];
        POWER_OF_TENS = jArr;
        jArr[0] = 1;
        int i = 1;
        int i2 = 1;
        while (true) {
            long[] jArr2 = POWER_OF_TENS;
            if (i2 >= jArr2.length) {
                break;
            }
            jArr2[i2] = jArr2[i2 - 1] * 10;
            i2++;
        }
        int[] iArr = new int[10];
        POWER_OF_TENS_INT = iArr;
        iArr[0] = 1;
        while (true) {
            int[] iArr2 = POWER_OF_TENS_INT;
            if (i < iArr2.length) {
                iArr2[i] = iArr2[i - 1] * 10;
                i++;
            } else {
                return;
            }
        }
    }

    public static int HISPj7KHQ7(float f, int i, byte[] bArr) {
        int i2;
        int length;
        float f2 = f;
        int i3 = i;
        if (Float.isNaN(f) || Float.isInfinite(f) || f2 > 9.223372E18f || f2 <= -9.223372E18f || i3 > 5) {
            return -1;
        }
        long j = (long) f2;
        int i4 = 0;
        if (f2 < 0.0f) {
            bArr[0] = 45;
            j = -j;
            i2 = 1;
        } else {
            i2 = 0;
        }
        double abs = Math.abs((double) f2) - ((double) j);
        long j2 = POWER_OF_TENS[i3];
        long j3 = (long) ((abs * ((double) j2)) + 0.5d);
        if (j3 >= j2) {
            j++;
            j3 -= j2;
        }
        while (true) {
            long[] jArr = POWER_OF_TENS;
            if (i4 >= jArr.length - 1) {
                length = jArr.length - 1;
                break;
            }
            int i5 = i4 + 1;
            if (j < jArr[i5]) {
                length = i4;
                break;
            }
            i4 = i5;
        }
        int Wja3o2vx62 = Wja3o2vx62(j, length, false, bArr, i2);
        if (j3 <= 0 || i3 <= 0) {
            return Wja3o2vx62;
        }
        int i6 = Wja3o2vx62 + 1;
        bArr[Wja3o2vx62] = 46;
        return Wja3o2vx62(j3, i3 - 1, true, bArr, i6);
    }

    public static int Wja3o2vx62(long j, int i, boolean z, byte[] bArr, int i2) {
        while (j > 2147483647L && (!z || j > 0)) {
            long j2 = POWER_OF_TENS[i];
            long j3 = j / j2;
            j -= j2 * j3;
            bArr[i2] = (byte) ((int) (j3 + 48));
            i--;
            i2++;
        }
        int i3 = (int) j;
        while (i >= 0 && (!z || i3 > 0)) {
            int i4 = POWER_OF_TENS_INT[i];
            int i5 = i3 / i4;
            i3 -= i4 * i5;
            bArr[i2] = (byte) (i5 + 48);
            i--;
            i2++;
        }
        return i2;
    }
}
