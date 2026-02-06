package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.jb;

public abstract class gi {

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f2118 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2119 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2120 = 804813432;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2121 = 93;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2122 = 1391136142;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static byte[] f2123 = {-82, 33, -50, -52, 100, -66, 95, 88, -51, 96, -47, -90, 24, 5};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static short[] f2124;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m3059(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f2121;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f2123;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f2122 + i2] + i4);
                    } else {
                        i5 = (short) (f2124[f2122 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f2122 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f2120);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f2123;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f2124;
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
    public abstract String m3060();

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract String m3061();

    /* renamed from: ｋ  reason: contains not printable characters */
    public abstract Class m3062();

    /* renamed from: ﾇ  reason: contains not printable characters */
    public abstract bg m3063();

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final jb.e m3064() {
        StringBuilder sb = new StringBuilder();
        sb.append(m3059((byte) (-74 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), (short) (-23 - (ViewConfiguration.getFadingEdgeLength() >> 16)), (ViewConfiguration.getJumpTapTimeout() >> 16) - 94, -1391136142 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), -804813333 - Drawable.resolveOpacity(0, 0)).intern());
        sb.append(m3061());
        jb.e eVar = new jb.e(sb.toString(), m3059((byte) (TextUtils.indexOf("", '0') + 13), (short) ((SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 11), (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) - 93, Color.red(0) - 1391136131, -804813378 - TextUtils.indexOf("", '0')).intern());
        int i = f2119 + 59;
        f2118 = i % 128;
        if (i % 2 != 0) {
            return eVar;
        }
        throw null;
    }
}
