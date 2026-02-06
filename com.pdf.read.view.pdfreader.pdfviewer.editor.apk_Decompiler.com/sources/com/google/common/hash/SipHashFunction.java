package com.google.common.hash;

import java.io.Serializable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oooo0o.C5456OooO0oo;
import oOOO0O0O.o0Oooo0o.C5458R7N8DF4OVS;
import oOOO0O0O.o0Oooo0o.C5460Wja3o2vx62;
import oOOO0O0O.o0Oooo0o.C5461cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

final class SipHashFunction extends C5460Wja3o2vx62 implements Serializable {
    static final C5458R7N8DF4OVS SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;
    private final int c;
    private final int d;
    private final long k0;
    private final long k1;

    public SipHashFunction(int i, int i2, long j, long j2) {
        boolean z = false;
        C5505OooOOO0.Oooo0OO(i, "The number of SipRound iterations (c=%s) during Compression must be positive.", i > 0);
        C5505OooOOO0.Oooo0OO(i2, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i2 > 0 ? true : z);
        this.c = i;
        this.d = i2;
        this.k0 = j;
        this.k1 = j2;
    }

    public int bits() {
        return 64;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.c == sipHashFunction.c && this.d == sipHashFunction.d && this.k0 == sipHashFunction.k0 && this.k1 == sipHashFunction.k1;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.c) ^ this.d)) ^ this.k0) ^ this.k1);
    }

    public C5461cWbN6pumKk newHasher() {
        return new C5456OooO0oo(this.c, this.d, this.k0, this.k1);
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
