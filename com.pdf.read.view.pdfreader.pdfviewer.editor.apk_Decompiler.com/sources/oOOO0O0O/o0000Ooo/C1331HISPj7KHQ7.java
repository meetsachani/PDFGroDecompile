package oOOO0O0O.o0000oOO;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C1331HISPj7KHQ7 {
    public static final int[] HISPj7KHQ7 = new int[0];
    public static final Object[] Wja3o2vx62 = new Object[0];

    public static final int HISPj7KHQ7(int i, int i2, int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "<this>");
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
}
