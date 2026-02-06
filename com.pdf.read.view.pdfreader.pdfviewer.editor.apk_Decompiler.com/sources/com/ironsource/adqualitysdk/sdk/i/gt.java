package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import tv.superawesome.sdk.publisher.AwesomeAds;

public final class gt extends gi {

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f2169 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2170 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2171 = -157851946;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static short[] f2172 = null;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static byte[] f2173 = {15, 35, -36, -8, -2, -4, 14, -18, 54, 19, -68, 13, -3, -11, 10, -3, 10, -19, 5, 66, -61, 7, -15, 69, -55, -8, -2, -4, 14, -18, 22, -17, 13, -11, -5, 2, 69, -72, 2, -8, -2, -4, 14, -18, 22, -17, 13, -11, -5, 2, 0, 0};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2174 = 75;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2175 = 409191572;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m3120(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f2174;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f2173;
                    i5 = bArr != null ? (byte) (bArr[f2171 + i2] + i4) : (short) (f2172[f2171 + i2] + i4);
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f2171 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f2175);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f2173;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f2172;
                            int i8 = k.f2858;
                            k.f2858 = i8 - 1;
                            k.f2859 = (char) (k.f2857 + (((short) (sArr[i8] + s)) ^ k.f2856));
                        }
                        sb.append(k.f2859);
                        k.f2857 = k.f2859;
                        k.f2860++;
                    }
                }
                obj = sb.toString();
            } finally {
            }
        }
        return obj;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3121() {
        f2170 = (f2169 + 39) % 128;
        String intern = m3120((byte) (ViewConfiguration.getWindowTouchSlop() >> 8), (short) KeyEvent.normalizeMetaState(0), TextUtils.indexOf("", "") - 35, (ViewConfiguration.getWindowTouchSlop() >> 8) + 157851946, -409191456 - TextUtils.indexOf("", "", 0, 0)).intern();
        int i = f2169 + 69;
        f2170 = i % 128;
        if (i % 2 == 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3122() {
        f2170 = (f2169 + 95) % 128;
        String intern = m3120((byte) (ViewConfiguration.getScrollDefaultDelay() >> 16), (short) (ViewConfiguration.getEdgeSlop() >> 16), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 63, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 157851985, ExpandableListView.getPackedPositionChild(0) - 409191456).intern();
        f2169 = (f2170 + 39) % 128;
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3123() {
        int i = f2170 + 19;
        int i2 = i % 128;
        f2169 = i2;
        if (i % 2 != 0) {
            Class<AwesomeAds> cls = AwesomeAds.class;
            int i3 = i2 + 73;
            f2170 = i3 % 128;
            if (i3 % 2 == 0) {
                return cls;
            }
            throw null;
        }
        Class<AwesomeAds> cls2 = AwesomeAds.class;
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3124() {
        cf cfVar = new cf(m3122());
        f2169 = (f2170 + 9) % 128;
        return cfVar;
    }
}
