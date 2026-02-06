package com.google.common.hash;

import java.io.Serializable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oooo0o.C5453OooO0o;
import oOOO0O0O.o0Oooo0o.C5457OyIbF7L6XB;
import oOOO0O0O.o0Oooo0o.C5458R7N8DF4OVS;
import oOOO0O0O.o0Oooo0o.C5460Wja3o2vx62;
import oOOO0O0O.o0Oooo0o.C5461cWbN6pumKk;

final class Murmur3_128HashFunction extends C5460Wja3o2vx62 implements Serializable {
    static final C5458R7N8DF4OVS GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(C5457OyIbF7L6XB.HISPj7KHQ7);
    static final C5458R7N8DF4OVS MURMUR3_128 = new Murmur3_128HashFunction(0);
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

    public C5461cWbN6pumKk newHasher() {
        return new C5453OooO0o(this.seed);
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0o0(new StringBuilder("Hashing.murmur3_128("), this.seed, ")");
    }
}
