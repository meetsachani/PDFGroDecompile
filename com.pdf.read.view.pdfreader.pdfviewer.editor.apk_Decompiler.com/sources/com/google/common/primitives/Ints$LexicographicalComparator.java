package com.google.common.primitives;

import java.util.Comparator;

enum Ints$LexicographicalComparator implements Comparator<int[]> {
    INSTANCE;

    public String toString() {
        return "Ints.lexicographicalComparator()";
    }

    public int compare(int[] iArr, int[] iArr2) {
        int min = Math.min(iArr.length, iArr2.length);
        for (int i = 0; i < min; i++) {
            int i2 = iArr[i];
            int i3 = iArr2[i];
            int i4 = i2 < i3 ? -1 : i2 > i3 ? 1 : 0;
            if (i4 != 0) {
                return i4;
            }
        }
        return iArr.length - iArr2.length;
    }
}
