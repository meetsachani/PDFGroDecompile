package com.google.common.hash;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.Serializable;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

final class HashCode$BytesHashCode extends Wja3o2vx62 implements Serializable {
    private static final long serialVersionUID = 0;
    final byte[] bytes;

    public HashCode$BytesHashCode(byte[] bArr) {
        bArr.getClass();
        this.bytes = bArr;
    }

    public byte[] asBytes() {
        return (byte[]) this.bytes.clone();
    }

    public int asInt() {
        byte[] bArr = this.bytes;
        C5505OooOOO0.OoooOOO(bArr.length, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length >= 4);
        byte[] bArr2 = this.bytes;
        return ((bArr2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (bArr2[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr2[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr2[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public long asLong() {
        byte[] bArr = this.bytes;
        C5505OooOOO0.OoooOOO(bArr.length, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length >= 8);
        return padToLong();
    }

    public int bits() {
        return this.bytes.length * 8;
    }

    public boolean equalsSameBits(Wja3o2vx62 wja3o2vx62) {
        if (this.bytes.length != wja3o2vx62.getBytesInternal().length) {
            return false;
        }
        boolean z = true;
        int i = 0;
        while (true) {
            byte[] bArr = this.bytes;
            if (i >= bArr.length) {
                return z;
            }
            z &= bArr[i] == wja3o2vx62.getBytesInternal()[i];
            i++;
        }
    }

    public byte[] getBytesInternal() {
        return this.bytes;
    }

    public long padToLong() {
        long j = (long) (this.bytes[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        for (int i = 1; i < Math.min(this.bytes.length, 8); i++) {
            j |= (((long) this.bytes[i]) & 255) << (i * 8);
        }
        return j;
    }

    public void writeBytesToImpl(byte[] bArr, int i, int i2) {
        System.arraycopy(this.bytes, 0, bArr, i, i2);
    }
}
