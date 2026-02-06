package com.ping.comed.hash;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.ooOOoOOo.C9981OooO0O0;
import oOOO0O0O.ooOOoOOo.C9983R7N8DF4OVS;
import oOOO0O0O.ooOOoOOo.C9987eyd3OXAZgV;

final class SipHashFunction extends C9987eyd3OXAZgV implements Serializable {
    private static final long serialVersionUID = 0;
    private final int c;
    private final int d;
    private final long k0;
    private final long k1;

    public SipHashFunction(int i, int i2, long j, long j2) {
        boolean z = false;
        C6887OooO0oo.OooOO0O(i > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", Integer.valueOf(i));
        C6887OooO0oo.OooOO0O(i2 > 0 ? true : z, "The number of SipRound iterations (d=%s) during Finalization must be positive.", Integer.valueOf(i2));
        this.c = i;
        this.d = i2;
        this.k0 = j;
        this.k1 = j2;
    }

    public int bits() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SipHashFunction) {
            SipHashFunction sipHashFunction = (SipHashFunction) obj;
            return this.c == sipHashFunction.c && this.d == sipHashFunction.d && this.k0 == sipHashFunction.k0 && this.k1 == sipHashFunction.k1;
        }
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.c) ^ this.d)) ^ this.k0) ^ this.k1);
    }

    public C9983R7N8DF4OVS newHasher() {
        return new C9981OooO0O0(this.c, this.d, this.k0, this.k1);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Hashing.sipHash");
        sb.append(this.c);
        sb.append("");
        sb.append(this.d);
        sb.append("(");
        sb.append(this.k0);
        sb.append(", ");
        return C2371HISPj7KHQ7.OooO0o(sb, this.k1, ")");
    }
}
