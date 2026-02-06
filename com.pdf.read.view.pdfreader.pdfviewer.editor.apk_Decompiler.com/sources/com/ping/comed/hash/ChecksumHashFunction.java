package com.ping.comed.hash;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.zip.Checksum;
import oOOO0O0O.oO00OOO.OooOOOO;
import oOOO0O0O.ooOOoOOo.C9983R7N8DF4OVS;
import oOOO0O0O.ooOOoOOo.C9987eyd3OXAZgV;

final class ChecksumHashFunction extends C9987eyd3OXAZgV implements Serializable {
    private static final long serialVersionUID = 0;
    /* access modifiers changed from: private */
    public final int bits;
    private final OooOOOO checksumSupplier;
    private final String toString;

    public ChecksumHashFunction(OooOOOO oooOOOO, int i, String str) {
        oooOOOO.getClass();
        this.checksumSupplier = oooOOOO;
        C6887OooO0oo.OooOO0O(i == 32 || i == 64, "bits (%s) must be either 32 or 64", Integer.valueOf(i));
        this.bits = i;
        str.getClass();
        this.toString = str;
    }

    public int bits() {
        return this.bits;
    }

    public C9983R7N8DF4OVS newHasher() {
        return new HISPj7KHQ7(this, (Checksum) this.checksumSupplier.get());
    }

    public String toString() {
        return this.toString;
    }
}
