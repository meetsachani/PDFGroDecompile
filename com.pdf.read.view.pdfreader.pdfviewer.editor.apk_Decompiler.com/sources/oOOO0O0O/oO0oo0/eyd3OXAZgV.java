package oOOO0O0O.oO0oO0;

import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class eyd3OXAZgV {
    public static int DxDJysLV5r(int i, int i2) {
        int i3 = i + (i >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        return i3 - 2147483639 > 0 ? i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639 : i3;
    }

    public static void HISPj7KHQ7(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "index: ", ", size: "));
        }
    }

    public static void Wja3o2vx62(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "index: ", ", size: "));
        }
    }

    public static void eyd3OXAZgV(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "fromIndex: ", ", toIndex: ", ", size: ");
            BsUTWEAMAI.append(i3);
            throw new IndexOutOfBoundsException(BsUTWEAMAI.toString());
        } else if (i > i2) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }
}
