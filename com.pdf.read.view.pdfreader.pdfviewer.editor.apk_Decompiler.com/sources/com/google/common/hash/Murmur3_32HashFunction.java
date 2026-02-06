package com.google.common.hash;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.Serializable;
import java.nio.charset.Charset;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0Oooo0o.C5457OyIbF7L6XB;
import oOOO0O0O.o0Oooo0o.C5458R7N8DF4OVS;
import oOOO0O0O.o0Oooo0o.C5460Wja3o2vx62;
import oOOO0O0O.o0Oooo0o.C5461cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

final class Murmur3_32HashFunction extends C5460Wja3o2vx62 implements Serializable {
    private static final int C1 = -862048943;
    private static final int C2 = 461845907;
    private static final int CHUNK_SIZE = 4;
    static final C5458R7N8DF4OVS GOOD_FAST_HASH_32 = new Murmur3_32HashFunction(C5457OyIbF7L6XB.HISPj7KHQ7, true);
    static final C5458R7N8DF4OVS MURMUR3_32 = new Murmur3_32HashFunction(0, false);
    static final C5458R7N8DF4OVS MURMUR3_32_FIXED = new Murmur3_32HashFunction(0, true);
    private static final long serialVersionUID = 0;
    private final int seed;
    private final boolean supplementaryPlaneFix;

    public Murmur3_32HashFunction(int i, boolean z) {
        this.seed = i;
        this.supplementaryPlaneFix = z;
    }

    /* access modifiers changed from: private */
    public static long charToThreeUtf8Bytes(char c) {
        return ((long) (c >>> 12)) | 224 | ((long) ((((c >>> 6) & 63) | 128) << 8)) | ((long) (((c & '?') | 128) << 16));
    }

    /* access modifiers changed from: private */
    public static long charToTwoUtf8Bytes(char c) {
        return ((long) (c >>> 6)) | 192 | ((long) (((c & '?') | 128) << 8));
    }

    /* access modifiers changed from: private */
    public static long codePointToFourUtf8Bytes(int i) {
        return ((long) (i >>> 18)) | 240 | ((((long) ((i >>> 12) & 63)) | 128) << 8) | ((((long) ((i >>> 6) & 63)) | 128) << 16) | ((((long) (i & 63)) | 128) << 24);
    }

    /* access modifiers changed from: private */
    public static Wja3o2vx62 fmix(int i, int i2) {
        int i3 = i ^ i2;
        int i4 = (i3 ^ (i3 >>> 16)) * -2048144789;
        int i5 = (i4 ^ (i4 >>> 13)) * -1028477387;
        return Wja3o2vx62.fromInt(i5 ^ (i5 >>> 16));
    }

    /* access modifiers changed from: private */
    public static int getIntLittleEndian(byte[] bArr, int i) {
        byte b2 = bArr[i + 3];
        byte b3 = bArr[i + 2];
        byte b4 = bArr[i + 1];
        return (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (b2 << 24) | ((b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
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
        if (!(obj instanceof Murmur3_32HashFunction)) {
            return false;
        }
        Murmur3_32HashFunction murmur3_32HashFunction = (Murmur3_32HashFunction) obj;
        return this.seed == murmur3_32HashFunction.seed && this.supplementaryPlaneFix == murmur3_32HashFunction.supplementaryPlaneFix;
    }

    public Wja3o2vx62 hashBytes(byte[] bArr, int i, int i2) {
        C5505OooOOO0.OoooOO0(i, i + i2, bArr.length);
        int i3 = this.seed;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = i5 + 4;
            if (i6 > i2) {
                break;
            }
            i3 = mixH1(i3, mixK1(getIntLittleEndian(bArr, i5 + i)));
            i5 = i6;
        }
        int i7 = i5;
        int i8 = 0;
        while (i7 < i2) {
            i4 ^= (bArr[i + i7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i8;
            i7++;
            i8 += 8;
        }
        return fmix(mixK1(i4) ^ i3, i2);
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

    public Wja3o2vx62 hashString(CharSequence charSequence, Charset charset) {
        int i;
        if (!C5391OyIbF7L6XB.eyd3OXAZgV.equals(charset)) {
            return hashBytes(charSequence.toString().getBytes(charset));
        }
        int length = charSequence.length();
        int i2 = this.seed;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = i4 + 4;
            if (i6 > length) {
                break;
            }
            char charAt = charSequence.charAt(i4);
            char charAt2 = charSequence.charAt(i4 + 1);
            char charAt3 = charSequence.charAt(i4 + 2);
            char charAt4 = charSequence.charAt(i4 + 3);
            if (charAt >= 128 || charAt2 >= 128 || charAt3 >= 128 || charAt4 >= 128) {
                break;
            }
            i2 = mixH1(i2, mixK1((charAt2 << 8) | charAt | (charAt3 << 16) | (charAt4 << 24)));
            i5 = i + 4;
            i4 = i6;
        }
        long j = 0;
        while (i4 < length) {
            char charAt5 = charSequence.charAt(i4);
            if (charAt5 < 128) {
                j |= ((long) charAt5) << i3;
                i3 += 8;
                i++;
            } else if (charAt5 < 2048) {
                j |= charToTwoUtf8Bytes(charAt5) << i3;
                i3 += 16;
                i += 2;
            } else if (charAt5 < 55296 || charAt5 > 57343) {
                j |= charToThreeUtf8Bytes(charAt5) << i3;
                i3 += 24;
                i += 3;
            } else {
                int codePointAt = Character.codePointAt(charSequence, i4);
                if (codePointAt == charAt5) {
                    return hashBytes(charSequence.toString().getBytes(charset));
                }
                i4++;
                j |= codePointToFourUtf8Bytes(codePointAt) << i3;
                if (this.supplementaryPlaneFix) {
                    i3 += 32;
                }
                i += 4;
            }
            if (i3 >= 32) {
                i2 = mixH1(i2, mixK1((int) j));
                j >>>= 32;
                i3 -= 32;
            }
            i4++;
        }
        return fmix(mixK1((int) j) ^ i2, i);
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

    public C5461cWbN6pumKk newHasher() {
        return new cWbN6pumKk(this.seed);
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0o0(new StringBuilder("Hashing.murmur3_32("), this.seed, ")");
    }
}
