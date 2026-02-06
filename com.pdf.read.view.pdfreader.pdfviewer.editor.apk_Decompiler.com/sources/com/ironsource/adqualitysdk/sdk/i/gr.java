package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.my.target.common.MyTargetManager;

public final class gr extends gi {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2159 = 0;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f2160 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static short[] f2161 = null;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2162 = 47;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2163 = 2034834784;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2164 = -1199171301;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static byte[] f2165 = {-80, 67, -69, 78, -80, -87, 100, -78, 67, 72, -84, -80, 102, -111, -94, 125, 66, -65, -67, 67, -79, -120, 7, -78, 67, 72, -84, 80, -5, 8, -79, -126, 124, 67, -79, -53, 58, 49, -43, 41, 63, -56, 0, 0};

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3111() {
        f2160 = (f2159 + 21) % 128;
        String intern = m3110((byte) (-67 - View.combineMeasuredStates(0, 0)), (short) (ExpandableListView.getPackedPositionChild(0) + 1), (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) - 12, 1199171301 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getWindowTouchSlop() >> 8) - 2034834685).intern();
        f2160 = (f2159 + 95) % 128;
        return intern;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3112() {
        f2159 = (f2160 + 37) % 128;
        String intern = m3110((byte) (TextUtils.indexOf("", '0') - 59), (short) Color.argb(0, 0, 0, 0), TextUtils.indexOf("", '0', 0, 0) - 38, 1199171335 - MotionEvent.axisFromString(""), -2034834676 - MotionEvent.axisFromString("")).intern();
        int i = f2160 + 5;
        f2159 = i % 128;
        if (i % 2 == 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3113() {
        int i = f2159 + 9;
        f2160 = i % 128;
        if (i % 2 != 0) {
            return MyTargetManager.class;
        }
        int i2 = 17 / 0;
        return MyTargetManager.class;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3114() {
        ca caVar = new ca(m3112());
        f2160 = (f2159 + 1) % 128;
        return caVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m3110(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f2162;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f2165;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f2164 + i2] + i4);
                    } else {
                        i5 = (short) (f2161[f2164 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f2164 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f2163);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f2165;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f2161;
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
}
