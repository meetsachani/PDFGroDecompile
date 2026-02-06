package com.google.common.hash;

import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

enum LittleEndianByteArray$JavaLittleEndianBytes {
    INSTANCE {
        public long getLongLittleEndian(byte[] bArr, int i) {
            return C8275HISPj7KHQ7.OooOoo0(bArr[i + 7], bArr[i + 6], bArr[i + 5], bArr[i + 4], bArr[i + 3], bArr[i + 2], bArr[i + 1], bArr[i]);
        }

        public void putLongLittleEndian(byte[] bArr, int i, long j) {
            long j2 = 255;
            for (int i2 = 0; i2 < 8; i2++) {
                bArr[i + i2] = (byte) ((int) ((j & j2) >> (i2 * 8)));
                j2 <<= 8;
            }
        }
    }
}
