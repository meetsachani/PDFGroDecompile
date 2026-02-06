package com.google.common.hash;

import java.io.Serializable;
import java.util.zip.Checksum;
import oOOO0O0O.o0Oooo0o.C5449OooO00o;
import oOOO0O0O.o0Oooo0o.C5460Wja3o2vx62;
import oOOO0O0O.o0Oooo0o.C5461cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

final class ChecksumHashFunction extends C5460Wja3o2vx62 implements Serializable {
    private static final long serialVersionUID = 0;
    /* access modifiers changed from: private */
    public final int bits;
    private final C5449OooO00o checksumSupplier;
    private final String toString;

    public ChecksumHashFunction(C5449OooO00o oooO00o, int i, String str) {
        oooO00o.getClass();
        this.checksumSupplier = oooO00o;
        C5505OooOOO0.Oooo0OO(i, "bits (%s) must be either 32 or 64", i == 32 || i == 64);
        this.bits = i;
        str.getClass();
        this.toString = str;
    }

    public int bits() {
        return this.bits;
    }

    public C5461cWbN6pumKk newHasher() {
        return new HISPj7KHQ7(this, (Checksum) this.checksumSupplier.get());
    }

    public String toString() {
        return this.toString;
    }
}
