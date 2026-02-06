package com.ping.comed.primitives;

import java.util.Comparator;
import oOOO0O0O.oO00OOoO.C7317R7N8DF4OVS;

enum UnsignedLongs$LexicographicalComparator implements Comparator<long[]> {
    INSTANCE;

    public int compare(long[] jArr, long[] jArr2) {
        int min = Math.min(jArr.length, jArr2.length);
        for (int i = 0; i < min; i++) {
            long j = jArr[i];
            long j2 = jArr2[i];
            if (j != j2) {
                return C7317R7N8DF4OVS.HISPj7KHQ7(j, j2);
            }
        }
        return jArr.length - jArr2.length;
    }
}
