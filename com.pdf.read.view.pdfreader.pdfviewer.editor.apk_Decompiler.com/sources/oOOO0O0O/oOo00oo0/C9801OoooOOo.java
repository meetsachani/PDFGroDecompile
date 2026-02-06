package oOOO0O0O.oOo00Oo0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOo00Oo0.OoooOOo  reason: case insensitive filesystem */
public abstract class C9801OoooOOo {
    private static final int C1 = -862048943;
    private static final int C2 = 461845907;
    private static int MAX_TABLE_SIZE = 1073741824;

    public static int HISPj7KHQ7(int i, double d) {
        int max = Math.max(i, 2);
        int highestOneBit = Integer.highestOneBit(max);
        double d2 = (double) highestOneBit;
        Double.isNaN(d2);
        if (max <= ((int) C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d, d2))) {
            return highestOneBit;
        }
        int i2 = highestOneBit << 1;
        return i2 > 0 ? i2 : MAX_TABLE_SIZE;
    }

    public static boolean Wja3o2vx62(int i, int i2) {
        double d = (double) i2;
        Double.isNaN(d);
        return ((double) i) > C2371HISPj7KHQ7.HISPj7KHQ7(d, d, 1.0d, d) && i2 < MAX_TABLE_SIZE;
    }

    public static int eyd3OXAZgV(int i) {
        return Integer.rotateLeft(i * C1, 15) * C2;
    }
}
