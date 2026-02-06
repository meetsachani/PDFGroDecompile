package com.ping.comed.primitives;

import java.util.Comparator;
import oOOO0O0O.oO00OOoO.C7316HISPj7KHQ7;

enum Doubles$LexicographicalComparator implements Comparator<double[]> {
    INSTANCE;

    public int compare(double[] dArr, double[] dArr2) {
        int min = Math.min(dArr.length, dArr2.length);
        for (int i = 0; i < min; i++) {
            double d = dArr[i];
            double d2 = dArr2[i];
            int i2 = C7316HISPj7KHQ7.HISPj7KHQ7;
            int compare = Double.compare(d, d2);
            if (compare != 0) {
                return compare;
            }
        }
        return dArr.length - dArr2.length;
    }
}
