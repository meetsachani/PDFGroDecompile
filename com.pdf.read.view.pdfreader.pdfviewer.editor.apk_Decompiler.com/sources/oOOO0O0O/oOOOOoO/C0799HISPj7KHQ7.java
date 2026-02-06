package oOOO0O0O.OoooOoO;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C0799HISPj7KHQ7 {
    public static final int[] HISPj7KHQ7 = new int[0];
    public static final long[] Wja3o2vx62 = new long[0];
    public static final Object[] eyd3OXAZgV = new Object[0];

    public static final int HISPj7KHQ7(int i, int i2, int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "array");
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else if (i6 <= i2) {
                return i5;
            } else {
                i3 = i5 - 1;
            }
        }
        return ~i4;
    }

    public static final int Wja3o2vx62(long[] jArr, int i, long j) {
        C8255OooO0o0.OooOOO0(jArr, "array");
        int i2 = i - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            int i5 = (jArr[i4] > j ? 1 : (jArr[i4] == j ? 0 : -1));
            if (i5 < 0) {
                i3 = i4 + 1;
            } else if (i5 <= 0) {
                return i4;
            } else {
                i2 = i4 - 1;
            }
        }
        return ~i3;
    }
}
