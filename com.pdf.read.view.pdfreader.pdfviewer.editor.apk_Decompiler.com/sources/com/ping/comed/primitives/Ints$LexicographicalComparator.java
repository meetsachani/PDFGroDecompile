package com.ping.comed.primitives;

import java.util.Comparator;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;

enum Ints$LexicographicalComparator implements Comparator<int[]> {
    INSTANCE;

    public int compare(int[] iArr, int[] iArr2) {
        int min = Math.min(iArr.length, iArr2.length);
        for (int i = 0; i < min; i++) {
            int i2 = iArr[i];
            int i3 = iArr2[i];
            int i4 = C7318Wja3o2vx62.HISPj7KHQ7;
            int i5 = i2 < i3 ? -1 : i2 > i3 ? 1 : 0;
            if (i5 != 0) {
                return i5;
            }
        }
        return iArr.length - iArr2.length;
    }
}
