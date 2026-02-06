package com.ping.comed.hash;

import java.io.Serializable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.ooOOoOOo.C9983R7N8DF4OVS;
import oOOO0O0O.ooOOoOOo.C9987eyd3OXAZgV;

final class Murmur3_32HashFunction extends C9987eyd3OXAZgV implements Serializable {
    private static final int C1 = -862048943;
    private static final int C2 = 461845907;
    private static final long serialVersionUID = 0;
    private final int seed;

    public Murmur3_32HashFunction(int i) {
        this.seed = i;
    }

    /* access modifiers changed from: private */
    public static Wja3o2vx62 fmix(int i, int i2) {
        int i3 = i ^ i2;
        int i4 = (i3 ^ (i3 >>> 16)) * -2048144789;
        int i5 = (i4 ^ (i4 >>> 13)) * -1028477387;
        return Wja3o2vx62.fromInt(i5 ^ (i5 >>> 16));
    }

    /* access modifiers changed from: private */
    public static int mixH1(int i, int i2) {
        return (Integer.rotateLeft(i ^ i2, 13) * 5) - 430675100;
    }

    /* access modifiers changed from: private */
    public static int mixK1(int i) {
        return Integer.rotateLeft(i * C1, 15) * C2;
    }

    public int bits() {
        return 32;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_32HashFunction) && this.seed == ((Murmur3_32HashFunction) obj).seed;
    }

    public int hashCode() {
        return Murmur3_32HashFunction.class.hashCode() ^ this.seed;
    }

    public Wja3o2vx62 hashInt(int i) {
        return fmix(mixH1(this.seed, mixK1(i)), 4);
    }

    public Wja3o2vx62 hashLong(long j) {
        return fmix(mixH1(mixH1(this.seed, mixK1((int) j)), mixK1((int) (j >>> 32))), 8);
    }

    public Wja3o2vx62 hashUnencodedChars(CharSequence charSequence) {
        int i = this.seed;
        for (int i2 = 1; i2 < charSequence.length(); i2 += 2) {
            i = mixH1(i, mixK1(charSequence.charAt(i2 - 1) | (charSequence.charAt(i2) << 16)));
        }
        if ((charSequence.length() & 1) == 1) {
            i ^= mixK1(charSequence.charAt(charSequence.length() - 1));
        }
        return fmix(i, charSequence.length() * 2);
    }

    public C9983R7N8DF4OVS newHasher() {
        return new R7N8DF4OVS(this.seed);
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0o0(new StringBuilder("Hashing.murmur3_32("), this.seed, ")");
    }
}
