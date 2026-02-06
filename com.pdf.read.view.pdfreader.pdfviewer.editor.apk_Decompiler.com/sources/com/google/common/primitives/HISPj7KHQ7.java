package com.google.common.primitives;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public abstract class HISPj7KHQ7 {
    public static int[] BsUTWEAMAI(Collection collection) {
        if (collection instanceof Ints$IntArrayAsList) {
            return ((Ints$IntArrayAsList) collection).toIntArray();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static int DxDJysLV5r(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static List HISPj7KHQ7(int... iArr) {
        return iArr.length == 0 ? Collections.emptyList() : new Ints$IntArrayAsList(iArr);
    }

    public static int Wja3o2vx62(long j) {
        int i = (int) j;
        C5505OooOOO0.Oooo0oo(((long) i) == j, "Out of range: %s", j);
        return i;
    }

    public static int eyd3OXAZgV(int i, int i2) {
        C5505OooOOO0.Oooo0O0(i2, 1073741823, "min (%s) must be less than or equal to max (%s)", i2 <= 1073741823);
        return Math.min(Math.max(i, i2), 1073741823);
    }
}
