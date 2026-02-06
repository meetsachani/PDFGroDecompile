package com.ironsource.adqualitysdk.sdk.i;

public final class f {

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static int f1975;

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static int f1976;

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static final Object f1977 = new Object();

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static char[] m2954(long j, char[] cArr, int i) {
        int length = cArr.length;
        char[] cArr2 = new char[length];
        int i2 = 0;
        int i3 = 4;
        for (int i4 = 0; i4 < cArr.length; i4++) {
            if ((((j >>> i4) & 1) != ((long) i) || i2 >= 4) && i3 < length) {
                cArr2[i3] = cArr[i4];
                i3++;
            } else {
                cArr2[i2] = cArr[i4];
                i2++;
            }
        }
        return cArr2;
    }
}
