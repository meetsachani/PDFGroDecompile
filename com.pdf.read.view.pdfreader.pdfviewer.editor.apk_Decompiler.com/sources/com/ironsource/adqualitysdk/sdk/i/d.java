package com.ironsource.adqualitysdk.sdk.i;

public final class d {

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static int f1606;

    /* renamed from: ｋ  reason: contains not printable characters */
    public static int f1607;

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static final Object f1608 = new Object();

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static int f1609;

    /* renamed from: ｋ  reason: contains not printable characters */
    public static int m2564(int i) {
        int[][] iArr = c.f1186.f1189;
        return ((iArr[0][i >>> 24] + iArr[1][(i >>> 16) & 255]) ^ iArr[2][(i >>> 8) & 255]) + iArr[3][i & 255];
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m2565(int[] iArr) {
        for (int i = 0; i < iArr.length / 2; i++) {
            int i2 = iArr[i];
            iArr[i] = iArr[(iArr.length - i) - 1];
            iArr[(iArr.length - i) - 1] = i2;
        }
    }
}
