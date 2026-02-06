package com.google.common.primitives;

import java.util.Comparator;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

enum UnsignedLongs$LexicographicalComparator implements Comparator<long[]> {
    INSTANCE;

    public String toString() {
        return "UnsignedLongs.lexicographicalComparator()";
    }

    public int compare(long[] jArr, long[] jArr2) {
        int min = Math.min(jArr.length, jArr2.length);
        for (int i = 0; i < min; i++) {
            long j = jArr[i];
            long j2 = jArr2[i];
            if (j != j2) {
                return C8368OooOo0o.OooOo0(j, j2);
            }
        }
        return jArr.length - jArr2.length;
    }
}
