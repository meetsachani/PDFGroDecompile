package oOOO0O0O.o0Ooo;

/* renamed from: oOOO0O0O.o0Ooo.Oooooo0  reason: case insensitive filesystem */
public abstract class C5216Oooooo0 {
    private static final long C1 = -862048943;
    private static final long C2 = 461845907;
    private static final int MAX_TABLE_SIZE = 1073741824;

    public static int HISPj7KHQ7(int i, double d) {
        int max = Math.max(i, 2);
        int highestOneBit = Integer.highestOneBit(max);
        if (max <= ((int) (d * ((double) highestOneBit)))) {
            return highestOneBit;
        }
        int i2 = highestOneBit << 1;
        if (i2 > 0) {
            return i2;
        }
        return 1073741824;
    }

    public static int Wja3o2vx62(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * C1), 15)) * C2);
    }

    public static int eyd3OXAZgV(Object obj) {
        return Wja3o2vx62(obj == null ? 0 : obj.hashCode());
    }
}
