package com.google.common.primitives;

import java.util.Comparator;
import oOOO0O0O.o0OoooOO.C5481OooO0O0;

enum UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator implements Comparator<byte[]> {
    INSTANCE;

    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }

    public int compare(byte[] bArr, byte[] bArr2) {
        int min = Math.min(bArr.length, bArr2.length);
        for (int i = 0; i < min; i++) {
            int Wja3o2vx62 = C5481OooO0O0.Wja3o2vx62(bArr[i], bArr2[i]);
            if (Wja3o2vx62 != 0) {
                return Wja3o2vx62;
            }
        }
        return bArr.length - bArr2.length;
    }
}
