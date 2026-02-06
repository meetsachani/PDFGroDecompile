package com.ping.comed.hash;

import java.io.Serializable;

final class HashCode$IntHashCode extends Wja3o2vx62 implements Serializable {
    private static final long serialVersionUID = 0;
    final int hash;

    public HashCode$IntHashCode(int i) {
        this.hash = i;
    }

    public byte[] asBytes() {
        int i = this.hash;
        return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
    }

    public int asInt() {
        return this.hash;
    }

    public long asLong() {
        throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
    }

    public int bits() {
        return 32;
    }

    public long padToLong() {
        return ((long) this.hash) & 4294967295L;
    }

    public void writeBytesToImpl(byte[] bArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i + i3] = (byte) ((byte) ((byte) ((byte) ((byte) (this.hash >> (i3 * 8))))));
        }
    }
}
