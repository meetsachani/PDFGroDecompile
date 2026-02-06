package com.ping.comed.hash;

import com.inmobi.commons.core.configs.AdConfig;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;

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
        C6887OooO0oo.OooOOoo(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", Integer.valueOf(bArr.length));
        byte[] bArr2 = this.bytes;
        return ((bArr2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (bArr2[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr2[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr2[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public long asLong() {
        byte[] bArr = this.bytes;
        C6887OooO0oo.OooOOoo(bArr.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", Integer.valueOf(bArr.length));
        return padToLong();
    }

    public int bits() {
        return this.bytes.length * 8;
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
