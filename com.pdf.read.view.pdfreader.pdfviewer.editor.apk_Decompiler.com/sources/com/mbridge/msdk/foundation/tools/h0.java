package com.mbridge.msdk.foundation.tools;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class h0 {
    public static final char[] a;

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f5633b;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        a = charArray;
        int[] iArr = new int[256];
        f5633b = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i = 0; i < length; i++) {
            f5633b[a[i]] = i;
        }
        f5633b[61] = 0;
    }

    public static String a(String str) {
        byte[] b2 = b(str);
        return (b2 == null || b2.length == 0) ? "" : new String(b2, StandardCharsets.UTF_8);
    }

    public static byte[] b(String str) {
        int i;
        int i2;
        String str2 = str;
        int length = str.length();
        if (length == 0) {
            return new byte[0];
        }
        int i3 = length - 1;
        int i4 = 0;
        while (i < i3 && f5633b[str2.charAt(i) & 255] < 0) {
            i4 = i + 1;
        }
        while (i3 > 0 && f5633b[str2.charAt(i3) & 255] < 0) {
            i3--;
        }
        int i5 = str2.charAt(i3) == '=' ? str2.charAt(i3 + -1) == '=' ? 2 : 1 : 0;
        int i6 = (i3 - i) + 1;
        if (length > 76) {
            i2 = (str2.charAt(76) == 13 ? i6 / 78 : 0) << 1;
        } else {
            i2 = 0;
        }
        int i7 = (((i6 - i2) * 6) >> 3) - i5;
        byte[] bArr = new byte[i7];
        int i8 = (i7 / 3) * 3;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i8) {
            int[] iArr = f5633b;
            int i11 = i + 4;
            int i12 = iArr[str2.charAt(i + 3)] | (iArr[str2.charAt(i + 1)] << 12) | (iArr[str2.charAt(i)] << 18) | (iArr[str2.charAt(i + 2)] << 6);
            bArr[i9] = (byte) (i12 >> 16);
            int i13 = i9 + 2;
            bArr[i9 + 1] = (byte) (i12 >> 8);
            i9 += 3;
            bArr[i13] = (byte) i12;
            if (i2 <= 0 || (i10 = i10 + 1) != 19) {
                i = i11;
            } else {
                i += 6;
                i10 = 0;
            }
        }
        if (i9 < i7) {
            int i14 = 0;
            int i15 = 0;
            while (i <= i3 - i5) {
                i14 |= f5633b[str2.charAt(i)] << (18 - (i15 * 6));
                i15++;
                i++;
            }
            int i16 = 16;
            while (i9 < i7) {
                bArr[i9] = (byte) (i14 >> i16);
                i16 -= 8;
                i9++;
            }
        }
        return bArr;
    }
}
