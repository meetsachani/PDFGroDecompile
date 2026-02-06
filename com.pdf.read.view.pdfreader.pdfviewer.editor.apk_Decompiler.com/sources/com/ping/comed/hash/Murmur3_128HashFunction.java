package com.ping.comed.hash;

import java.io.Serializable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.ooOOoOOo.C9982OyIbF7L6XB;
import oOOO0O0O.ooOOoOOo.C9983R7N8DF4OVS;
import oOOO0O0O.ooOOoOOo.C9987eyd3OXAZgV;

final class Murmur3_128HashFunction extends C9987eyd3OXAZgV implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;

    public Murmur3_128HashFunction(int i) {
        this.seed = i;
    }

    public int bits() {
        return 128;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    public C9983R7N8DF4OVS newHasher() {
        return new C9982OyIbF7L6XB(this.seed);
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0o0(new StringBuilder("Hashing.murmur3_128("), this.seed, ")");
    }
}
