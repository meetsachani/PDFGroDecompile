package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import net.pubnative.lite.sdk.HyBid;

public final class gs extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2166 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2167 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int[] f2168 = {2013760218, 934759908, 1557682066, -308299489, -1257502641, 224526825, -471246202, -213778916, 1753786807, -1794159897, -766658886, -764257837, -2048462426, 890836688, 702450842, 264781632, 2082252847, 76831733};

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3116() {
        f2166 = (f2167 + 53) % 128;
        String intern = m3115(new int[]{-2124760158, 111146802, 565358376, -483624199, 1281634192, -1276368609, 1146758292, 1037720993, -338308489, 416421076, 2008065100, 1445628070, 1037282153, 776900434}, 28 - TextUtils.indexOf("", "", 0, 0)).intern();
        f2166 = (f2167 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return intern;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3117() {
        f2166 = (f2167 + 43) % 128;
        String intern = m3115(new int[]{565358376, -483624199, 1281634192, -1276368609, -353276556, 828725604}, 9 - ExpandableListView.getPackedPositionType(0)).intern();
        int i = f2166 + 35;
        f2167 = i % 128;
        if (i % 2 == 0) {
            int i2 = 87 / 0;
        }
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3118() {
        int i = f2166 + 79;
        f2167 = i % 128;
        if (i % 2 != 0) {
            return HyBid.class;
        }
        Class<HyBid> cls = HyBid.class;
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3119() {
        bz bzVar = new bz(m3117());
        int i = f2167 + 15;
        f2166 = i % 128;
        if (i % 2 != 0) {
            int i2 = 8 / 0;
        }
        return bzVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m3115(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2168.clone();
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
