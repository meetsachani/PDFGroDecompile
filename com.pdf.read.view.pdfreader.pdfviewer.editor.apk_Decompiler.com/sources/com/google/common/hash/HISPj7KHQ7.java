package com.google.common.hash;

import java.util.zip.Checksum;
import oOOO0O0O.o0Oooo0o.C5447HISPj7KHQ7;

public final class HISPj7KHQ7 extends C5447HISPj7KHQ7 {
    public final /* synthetic */ ChecksumHashFunction HISPj7KHQ7;
    private final Checksum checksum;

    public HISPj7KHQ7(ChecksumHashFunction checksumHashFunction, Checksum checksum2) {
        this.HISPj7KHQ7 = checksumHashFunction;
        checksum2.getClass();
        this.checksum = checksum2;
    }

    public final Wja3o2vx62 BsUTWEAMAI() {
        long value = this.checksum.getValue();
        return this.HISPj7KHQ7.bits == 32 ? Wja3o2vx62.fromInt((int) value) : Wja3o2vx62.fromLong(value);
    }

    public final void Oooo(byte b2) {
        this.checksum.update(b2);
    }

    public final void OoooO0(int i, int i2, byte[] bArr) {
        this.checksum.update(bArr, i, i2);
    }
}
