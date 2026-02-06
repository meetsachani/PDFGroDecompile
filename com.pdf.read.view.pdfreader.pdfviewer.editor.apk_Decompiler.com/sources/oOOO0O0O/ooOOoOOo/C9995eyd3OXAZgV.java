package oOOO0O0O.ooOOoOoO;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.ooOOoOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9995eyd3OXAZgV extends C9991BsUTWEAMAI {
    private static final char[] UPPER_HEX_DIGITS = "0123456789ABCDEF".toCharArray();
    private static final char[] URI_ESCAPED_SPACE = {'+'};
    private final boolean plusForSpace;
    private final boolean[] safeOctets;

    public C9995eyd3OXAZgV(String str, boolean z) {
        if (str.matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        } else if (z && str.contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        } else if (!str.contains("%")) {
            this.plusForSpace = z;
            char[] charArray = str.toCharArray();
            int i = 122;
            for (char max : charArray) {
                i = Math.max(max, i);
            }
            boolean[] zArr = new boolean[(i + 1)];
            for (int i2 = 48; i2 <= 57; i2++) {
                zArr[i2] = true;
            }
            for (int i3 = 65; i3 <= 90; i3++) {
                zArr[i3] = true;
            }
            for (int i4 = 97; i4 <= 122; i4++) {
                zArr[i4] = true;
            }
            for (char c : charArray) {
                zArr[c] = true;
            }
            this.safeOctets = zArr;
        } else {
            throw new IllegalArgumentException("The '%' character cannot be specified as 'safe'");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v11, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v12, resolved type: char} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String HISPj7KHQ7(java.lang.String r13) {
        /*
            r12 = this;
            int r0 = r13.length()
            r1 = 0
            r2 = r1
        L_0x0006:
            if (r2 >= r0) goto L_0x00fa
            char r3 = r13.charAt(r2)
            boolean[] r4 = r12.safeOctets
            int r5 = r4.length
            if (r3 >= r5) goto L_0x0019
            boolean r3 = r4[r3]
            if (r3 != 0) goto L_0x0016
            goto L_0x0019
        L_0x0016:
            int r2 = r2 + 1
            goto L_0x0006
        L_0x0019:
            int r0 = r13.length()
            char[] r3 = oOOO0O0O.ooOOoOoO.C9992DxDJysLV5r.HISPj7KHQ7()
            r4 = r1
            r5 = r4
        L_0x0023:
            if (r2 >= r0) goto L_0x00e1
            if (r2 >= r0) goto L_0x00d9
            int r6 = r2 + 1
            char r7 = r13.charAt(r2)
            r8 = 55296(0xd800, float:7.7486E-41)
            if (r7 < r8) goto L_0x0094
            r8 = 57343(0xdfff, float:8.0355E-41)
            if (r7 <= r8) goto L_0x0038
            goto L_0x0094
        L_0x0038:
            r8 = 56319(0xdbff, float:7.892E-41)
            java.lang.String r9 = " at index "
            java.lang.String r10 = "' with value "
            if (r7 > r8) goto L_0x0074
            if (r6 != r0) goto L_0x0045
            int r7 = -r7
            goto L_0x0094
        L_0x0045:
            char r8 = r13.charAt(r6)
            boolean r11 = java.lang.Character.isLowSurrogate(r8)
            if (r11 == 0) goto L_0x0054
            int r7 = java.lang.Character.toCodePoint(r7, r8)
            goto L_0x0094
        L_0x0054:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected low surrogate but got char '"
            r13.<init>(r0)
            r13.append(r8)
            r13.append(r10)
            r13.append(r8)
            r13.append(r9)
            r13.append(r6)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
        L_0x0074:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected low surrogate character '"
            r13.<init>(r0)
            r13.append(r7)
            r13.append(r10)
            r13.append(r7)
            r13.append(r9)
            r13.append(r2)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
        L_0x0094:
            if (r7 < 0) goto L_0x00d1
            char[] r6 = r12.Wja3o2vx62(r7)
            boolean r7 = java.lang.Character.isSupplementaryCodePoint(r7)
            if (r7 == 0) goto L_0x00a2
            r7 = 2
            goto L_0x00a3
        L_0x00a2:
            r7 = 1
        L_0x00a3:
            int r7 = r7 + r2
            if (r6 == 0) goto L_0x00cb
            int r8 = r2 - r4
            int r9 = r5 + r8
            int r10 = r6.length
            int r10 = r10 + r9
            int r11 = r3.length
            if (r11 >= r10) goto L_0x00bb
            int r10 = r10 + r0
            int r10 = r10 - r2
            int r10 = r10 + 32
            char[] r10 = new char[r10]
            if (r5 <= 0) goto L_0x00ba
            java.lang.System.arraycopy(r3, r1, r10, r1, r5)
        L_0x00ba:
            r3 = r10
        L_0x00bb:
            if (r8 <= 0) goto L_0x00c1
            r13.getChars(r4, r2, r3, r5)
            r5 = r9
        L_0x00c1:
            int r2 = r6.length
            if (r2 <= 0) goto L_0x00ca
            int r2 = r6.length
            java.lang.System.arraycopy(r6, r1, r3, r5, r2)
            int r2 = r6.length
            int r5 = r5 + r2
        L_0x00ca:
            r4 = r7
        L_0x00cb:
            int r2 = r12.eyd3OXAZgV(r7, r0, r13)
            goto L_0x0023
        L_0x00d1:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Trailing high surrogate at end of input"
            r13.<init>(r0)
            throw r13
        L_0x00d9:
            java.lang.IndexOutOfBoundsException r13 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Index exceeds specified range"
            r13.<init>(r0)
            throw r13
        L_0x00e1:
            int r2 = r0 - r4
            if (r2 <= 0) goto L_0x00f5
            int r2 = r2 + r5
            int r6 = r3.length
            if (r6 >= r2) goto L_0x00f1
            char[] r6 = new char[r2]
            if (r5 <= 0) goto L_0x00f0
            java.lang.System.arraycopy(r3, r1, r6, r1, r5)
        L_0x00f0:
            r3 = r6
        L_0x00f1:
            r13.getChars(r4, r0, r3, r5)
            r5 = r2
        L_0x00f5:
            java.lang.String r13 = new java.lang.String
            r13.<init>(r3, r1, r5)
        L_0x00fa:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooOOoOoO.C9995eyd3OXAZgV.HISPj7KHQ7(java.lang.String):java.lang.String");
    }

    public final char[] Wja3o2vx62(int i) {
        int i2 = i;
        boolean[] zArr = this.safeOctets;
        if (i2 < zArr.length && zArr[i2]) {
            return null;
        }
        if (i2 == 32 && this.plusForSpace) {
            return URI_ESCAPED_SPACE;
        }
        if (i2 <= 127) {
            char[] cArr = UPPER_HEX_DIGITS;
            char c = cArr[i2 & 15];
            return new char[]{'%', cArr[i2 >>> 4], c};
        } else if (i2 <= 2047) {
            char[] cArr2 = UPPER_HEX_DIGITS;
            char c2 = cArr2[i2 & 15];
            char c3 = cArr2[8 | ((i2 >>> 4) & 3)];
            char c4 = cArr2[(i2 >>> 6) & 15];
            return new char[]{'%', cArr2[(i2 >>> 10) | 12], c4, '%', c3, c2};
        } else if (i2 <= 65535) {
            char[] cArr3 = UPPER_HEX_DIGITS;
            char c5 = cArr3[i2 & 15];
            char c6 = cArr3[((i2 >>> 4) & 3) | 8];
            char c7 = cArr3[(i2 >>> 6) & 15];
            char c8 = cArr3[((i2 >>> 10) & 3) | 8];
            return new char[]{'%', 'E', cArr3[i2 >>> 12], '%', c8, c7, '%', c6, c5};
        } else if (i2 <= 1114111) {
            char[] cArr4 = UPPER_HEX_DIGITS;
            char c9 = cArr4[i2 & 15];
            char c10 = cArr4[((i2 >>> 4) & 3) | 8];
            char c11 = cArr4[(i2 >>> 6) & 15];
            char c12 = cArr4[((i2 >>> 10) & 3) | 8];
            char c13 = cArr4[(i2 >>> 12) & 15];
            char c14 = cArr4[((i2 >>> 16) & 3) | 8];
            return new char[]{'%', 'F', cArr4[(i2 >>> 18) & 7], '%', c14, c13, '%', c12, c11, '%', c10, c9};
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO(i2, "Invalid unicode character value ").toString());
        }
    }

    public final int eyd3OXAZgV(int i, int i2, CharSequence charSequence) {
        while (i < i2) {
            char charAt = charSequence.charAt(i);
            boolean[] zArr = this.safeOctets;
            if (charAt >= zArr.length || !zArr[charAt]) {
                break;
            }
            i++;
        }
        return i;
    }
}
