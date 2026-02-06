package com.ping.comed.hash;

import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
import oOOO0O0O.oO00OOO.OooOOOO;

enum Hashing$ChecksumType implements OooOOOO {
    CRC_32(32) {
        public Checksum get() {
            return new CRC32();
        }
    },
    ADLER_32(32) {
        public Checksum get() {
            return new Adler32();
        }
    };
    
    /* access modifiers changed from: private */
    public final int bits;

    private Hashing$ChecksumType(int i) {
        this.bits = i;
    }

    public abstract Checksum get();
}
