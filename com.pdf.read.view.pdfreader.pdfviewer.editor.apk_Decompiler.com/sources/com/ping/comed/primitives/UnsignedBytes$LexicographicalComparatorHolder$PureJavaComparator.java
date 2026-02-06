package com.ping.comed.primitives;

import java.util.Comparator;
import oOOO0O0O.oO00OOoO.C7314BsUTWEAMAI;

enum UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator implements Comparator<byte[]> {
    INSTANCE;

    public int compare(byte[] bArr, byte[] bArr2) {
        int min = Math.min(bArr.length, bArr2.length);
        for (int i = 0; i < min; i++) {
            int HISPj7KHQ7 = C7314BsUTWEAMAI.HISPj7KHQ7(bArr[i], bArr2[i]);
            if (HISPj7KHQ7 != 0) {
                return HISPj7KHQ7;
            }
        }
        return bArr.length - bArr2.length;
    }
}
