package com.google.common.hash;

import java.io.Serializable;

final class HashCode$LongHashCode extends Wja3o2vx62 implements Serializable {
    private static final long serialVersionUID = 0;
    final long hash;

    public HashCode$LongHashCode(long j) {
        this.hash = j;
    }

    public byte[] asBytes() {
        long j = this.hash;
        return new byte[]{(byte) ((int) j), (byte) ((int) (j >> 8)), (byte) ((int) (j >> 16)), (byte) ((int) (j >> 24)), (byte) ((int) (j >> 32)), (byte) ((int) (j >> 40)), (byte) ((int) (j >> 48)), (byte) ((int) (j >> 56))};
    }

    public int asInt() {
        return (int) this.hash;
    }

    public long asLong() {
        return this.hash;
    }

    public int bits() {
        return 64;
    }

    public boolean equalsSameBits(Wja3o2vx62 wja3o2vx62) {
        return this.hash == wja3o2vx62.asLong();
    }

    public long padToLong() {
        return this.hash;
    }

    public void writeBytesToImpl(byte[] bArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i + i3] = (byte) ((int) (this.hash >> (i3 * 8)));
        }
    }
}
