package com.ironsource.adqualitysdk.sdk.i;

import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.chartboost.sdk.Chartboost;

public final class gf extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2109 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int[] f2110 = {-434099454, -1457314231, -771968179, 2109500617, 2083488763, 70541128, -1564886261, 1065077304, 2146015993, 1994559323, 413903266, -11670557, 1987381323, -1999253732, 504038993, 1866668567, -297737277, -1383919022};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2111;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3045() {
        int i = f2111 + 93;
        f2109 = i % 128;
        String intern = (i % 2 == 0 ? m3044(new int[]{1554642595, 579330174, 1046953025, 1122549119, -774843644, -118747119, -438133716, 839537002, 42495053, -1163823665, 965989419, 207482137, 540021634, 1949288395, -1254625314, 876548152}, 85 / (ViewConfiguration.getFadingEdgeLength() * 109)) : m3044(new int[]{1554642595, 579330174, 1046953025, 1122549119, -774843644, -118747119, -438133716, 839537002, 42495053, -1163823665, 965989419, 207482137, 540021634, 1949288395, -1254625314, 876548152}, 29 - (ViewConfiguration.getFadingEdgeLength() >> 16))).intern();
        f2109 = (f2111 + 57) % 128;
        return intern;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3046() {
        int i = f2111 + 107;
        f2109 = i % 128;
        int[] iArr = {1046953025, 1122549119, -774843644, -118747119, 469757485, 948759487};
        String intern = (i % 2 == 0 ? m3044(iArr, 2 >>> (KeyEvent.getMaxKeyCode() % 96)) : m3044(iArr, 10 - (KeyEvent.getMaxKeyCode() >> 16))).intern();
        f2109 = (f2111 + 5) % 128;
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3047() {
        int i = f2109 + 33;
        f2111 = i % 128;
        if (i % 2 == 0) {
            return Chartboost.class;
        }
        Class<Chartboost> cls = Chartboost.class;
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3048() {
        bk bkVar = new bk(m3046());
        int i = f2109 + 27;
        f2111 = i % 128;
        if (i % 2 == 0) {
            return bkVar;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m3044(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2110.clone();
                d.f1606 = 0;
                while (true) {
                    int i2 = d.f1606;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.f1609 = (c << 16) + c2;
                        d.f1607 = (c3 << 16) + c4;
                        d.m2565(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.f1609 ^ iArr2[i4];
                            d.f1609 = i5;
                            int r7 = d.m2564(i5) ^ d.f1607;
                            int i6 = d.f1609;
                            d.f1609 = r7;
                            d.f1607 = i6;
                        }
                        int i7 = d.f1609;
                        int i8 = d.f1607;
                        d.f1609 = i8;
                        d.f1607 = i7;
                        int i9 = i7 ^ iArr2[16];
                        d.f1607 = i9;
                        int i10 = i8 ^ iArr2[17];
                        d.f1609 = i10;
                        cArr[0] = (char) (i10 >>> 16);
                        cArr[1] = (char) i10;
                        cArr[2] = (char) (i9 >>> 16);
                        cArr[3] = (char) i9;
                        d.m2565(iArr2);
                        int i11 = d.f1606;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        d.f1606 = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
