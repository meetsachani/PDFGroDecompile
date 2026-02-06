package com.ping.comed.primitives;

import java.util.Comparator;
import oOOO0O0O.oO00OOoO.C7318Wja3o2vx62;

enum UnsignedInts$LexicographicalComparator implements Comparator<int[]> {
    INSTANCE;

    public int compare(int[] iArr, int[] iArr2) {
        int min = Math.min(iArr.length, iArr2.length);
        for (int i = 0; i < min; i++) {
            int i2 = iArr[i];
            int i3 = iArr2[i];
            if (i2 != i3) {
                int i4 = i2 ^ Integer.MIN_VALUE;
                int i5 = Integer.MIN_VALUE ^ i3;
                int i6 = C7318Wja3o2vx62.HISPj7KHQ7;
                if (i4 < i5) {
                    return -1;
                }
                return i4 > i5 ? 1 : 0;
            }
        }
        return iArr.length - iArr2.length;
    }
}
