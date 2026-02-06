package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.widget.ExpandableListView;
import com.applovin.sdk.AppLovinSdk;

public final class fz extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2073 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2074;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int[] f2075 = {876899140, 1146927188, -1953054979, -719796811, -388021839, -1976701550, -1063637205, 1057734438, -1403009777, -1848047982, -1721802586, -713304591, -63562722, 259654117, -1477532573, 1953018498, -200411879, -189040390};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m3010(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2075.clone();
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

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3011() {
        int i = f2074 + 71;
        f2073 = i % 128;
        int[] iArr = {79751219, 1750554455, -1503082718, 277275941, 402294054, 132018325, 973782822, -769394259, 2043948706, -756067783, 1939264458, 1943427811, -1706348852, -1451493715};
        return (i % 2 == 0 ? m3010(iArr, 13 >> ExpandableListView.getPackedPositionGroup(1)) : m3010(iArr, ExpandableListView.getPackedPositionGroup(0) + 28)).intern();
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3012() {
        int i = f2074 + 95;
        f2073 = i % 128;
        return (i % 2 == 0 ? m3010(new int[]{-1503082718, 277275941, 402294054, 132018325}, 16777224 >> Color.rgb(0, 1, 0)) : m3010(new int[]{-1503082718, 277275941, 402294054, 132018325}, Color.rgb(0, 0, 0) + 16777224)).intern();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3013() {
        int i = f2073 + 95;
        f2074 = i % 128;
        if (i % 2 == 0) {
            return AppLovinSdk.class;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3014() {
        bi biVar = new bi(m3012());
        int i = f2073 + 43;
        f2074 = i % 128;
        if (i % 2 != 0) {
            int i2 = 94 / 0;
        }
        return biVar;
    }
}
