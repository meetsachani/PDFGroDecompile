package com.google.common.hash;

import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
import oOOO0O0O.o0Oooo0o.C5449OooO00o;
import oOOO0O0O.o0Oooo0o.C5458R7N8DF4OVS;

enum Hashing$ChecksumType implements C5449OooO00o {
    CRC_32("Hashing.crc32()") {
        public Checksum get() {
            return new CRC32();
        }
    },
    ADLER_32("Hashing.adler32()") {
        public Checksum get() {
            return new Adler32();
        }
    };
    
    public final C5458R7N8DF4OVS hashFunction;

    private Hashing$ChecksumType(String str) {
        this.hashFunction = new ChecksumHashFunction(this, 32, str);
    }
}
