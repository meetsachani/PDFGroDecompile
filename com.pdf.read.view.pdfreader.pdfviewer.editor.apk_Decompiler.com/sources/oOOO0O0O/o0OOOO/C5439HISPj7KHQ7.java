package oOOO0O0O.o0Oooo;

import com.google.common.io.BaseEncoding$DecodingException;
import java.math.RoundingMode;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;
import oOOO0O0O.o0OoooO.C5464DxDJysLV5r;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

/* renamed from: oOOO0O0O.o0Oooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5439HISPj7KHQ7 {
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    /* access modifiers changed from: private */
    public final char[] chars;
    private final byte[] decodabet;
    public final int eyd3OXAZgV;
    private final boolean ignoreCase;
    private final String name;
    private final boolean[] validPadding;

    public C5439HISPj7KHQ7(String str, char[] cArr, byte[] bArr, boolean z) {
        str.getClass();
        this.name = str;
        cArr.getClass();
        this.chars = cArr;
        try {
            int eyd3OXAZgV2 = C5464DxDJysLV5r.eyd3OXAZgV(cArr.length, RoundingMode.UNNECESSARY);
            this.Wja3o2vx62 = eyd3OXAZgV2;
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(eyd3OXAZgV2);
            int i = 1 << (3 - numberOfTrailingZeros);
            this.eyd3OXAZgV = i;
            this.DxDJysLV5r = eyd3OXAZgV2 >> numberOfTrailingZeros;
            this.HISPj7KHQ7 = cArr.length - 1;
            this.decodabet = bArr;
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 < this.DxDJysLV5r; i2++) {
                zArr[C5464DxDJysLV5r.Wja3o2vx62(i2 * 8, this.Wja3o2vx62, RoundingMode.CEILING)] = true;
            }
            this.validPadding = zArr;
            this.ignoreCase = z;
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
        }
    }

    public final boolean BsUTWEAMAI(char c) {
        byte[] bArr = this.decodabet;
        return c < bArr.length && bArr[c] != -1;
    }

    public final boolean DxDJysLV5r(int i) {
        return this.validPadding[i % this.eyd3OXAZgV];
    }

    public final C5439HISPj7KHQ7 R7N8DF4OVS() {
        int i;
        boolean z;
        for (char Wja3o2vx622 : this.chars) {
            if (C5362HISPj7KHQ7.Wja3o2vx62(Wja3o2vx622)) {
                char[] cArr = this.chars;
                int length = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    char c = cArr[i2];
                    if (c >= 'A' && c <= 'Z') {
                        z = true;
                        break;
                    }
                    i2++;
                }
                C5505OooOOO0.OoooOoO(!z, "Cannot call upperCase() on a mixed-case alphabet");
                char[] cArr2 = new char[this.chars.length];
                int i3 = 0;
                while (true) {
                    char[] cArr3 = this.chars;
                    if (i3 >= cArr3.length) {
                        break;
                    }
                    char c2 = cArr3[i3];
                    if (C5362HISPj7KHQ7.Wja3o2vx62(c2)) {
                        c2 = (char) (c2 ^ ' ');
                    }
                    cArr2[i3] = c2;
                    i3++;
                }
                C5439HISPj7KHQ7 hISPj7KHQ7 = new C5439HISPj7KHQ7(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.name, ".upperCase()"), cArr2);
                if (!this.ignoreCase || hISPj7KHQ7.ignoreCase) {
                    return hISPj7KHQ7;
                }
                byte[] bArr = hISPj7KHQ7.decodabet;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                for (i = 65; i <= 90; i++) {
                    int i4 = i | 32;
                    byte[] bArr2 = hISPj7KHQ7.decodabet;
                    byte b2 = bArr2[i];
                    byte b3 = bArr2[i4];
                    if (b2 == -1) {
                        copyOf[i] = b3;
                    } else {
                        char c3 = (char) i;
                        char c4 = (char) i4;
                        if (b3 == -1) {
                            copyOf[i4] = b2;
                        } else {
                            throw new IllegalStateException(C6676OooO0o.o0Oo0oo("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c3), Character.valueOf(c4)));
                        }
                    }
                }
                return new C5439HISPj7KHQ7(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), hISPj7KHQ7.name, ".ignoreCase()"), hISPj7KHQ7.chars, copyOf, true);
            }
        }
        return this;
    }

    public final int Wja3o2vx62(char c) {
        if (c <= 127) {
            byte b2 = this.decodabet[c];
            if (b2 != -1) {
                return b2;
            }
            if (c <= ' ' || c == 127) {
                throw new BaseEncoding$DecodingException(C0810OooO0o.OyIbF7L6XB(c, new StringBuilder("Unrecognized character: 0x")));
            }
            throw new BaseEncoding$DecodingException(C0810OooO0o.OooO0OO("Unrecognized character: ", c));
        }
        throw new BaseEncoding$DecodingException(C0810OooO0o.OyIbF7L6XB(c, new StringBuilder("Unrecognized character: 0x")));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5439HISPj7KHQ7)) {
            return false;
        }
        C5439HISPj7KHQ7 hISPj7KHQ7 = (C5439HISPj7KHQ7) obj;
        return this.ignoreCase == hISPj7KHQ7.ignoreCase && Arrays.equals(this.chars, hISPj7KHQ7.chars);
    }

    public final char eyd3OXAZgV(int i) {
        return this.chars[i];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.chars) + (this.ignoreCase ? 1231 : 1237);
    }

    public final String toString() {
        return this.name;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C5439HISPj7KHQ7(java.lang.String r9, char[] r10) {
        /*
            r8 = this;
            r0 = 128(0x80, float:1.794E-43)
            byte[] r1 = new byte[r0]
            r2 = -1
            java.util.Arrays.fill(r1, r2)
            r3 = 0
            r4 = r3
        L_0x000a:
            int r5 = r10.length
            if (r4 >= r5) goto L_0x004d
            char r5 = r10[r4]
            r6 = 1
            if (r5 >= r0) goto L_0x0014
            r7 = r6
            goto L_0x0015
        L_0x0014:
            r7 = r3
        L_0x0015:
            if (r7 == 0) goto L_0x0039
            byte r7 = r1[r5]
            if (r7 != r2) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r6 = r3
        L_0x001d:
            if (r6 == 0) goto L_0x0025
            byte r6 = (byte) r4
            r1[r5] = r6
            int r4 = r4 + 1
            goto L_0x000a
        L_0x0025:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.Character r10 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "Duplicate character: %s"
            java.lang.String r10 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0Oo0oo(r0, r10)
            r9.<init>(r10)
            throw r9
        L_0x0039:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.Character r10 = java.lang.Character.valueOf(r5)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r0 = "Non-ASCII character: %s"
            java.lang.String r10 = oOOO0O0O.o0ooO00o.C6676OooO0o.o0Oo0oo(r0, r10)
            r9.<init>(r10)
            throw r9
        L_0x004d:
            r8.<init>(r9, r10, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oooo.C5439HISPj7KHQ7.<init>(java.lang.String, char[]):void");
    }
}
