package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.smaato.sdk.core.SmaatoSdk;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class gu extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2176 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f2177 = -2780963532871125476L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2178 = 1;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char[] f2179 = {'c', 46707, 27733, 8826, 55299, 36577, 17609, 64165, 45204, 26259, 7478, 54087, 35124, 16135, 62886, 43975, 25007, 6062, 52637, 33850, 14947, 61473, 42505, 23781, 4820, 51411, 32395, 13456, 60283, 62954, 17384, 39360, 55212, 11677, 31610};

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3126() {
        f2178 = (f2176 + 115) % 128;
        String intern = m3125(View.MeasureSpec.getSize(0) + 29, TextUtils.getTrimmedLength(""), (char) Color.blue(0)).intern();
        int i = f2178 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f2176 = i % 128;
        if (i % 2 == 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3127() {
        f2176 = (f2178 + 33) % 128;
        String intern = m3125((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 5, (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 28, (char) (62874 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)))).intern();
        int i = f2178 + 25;
        f2176 = i % 128;
        if (i % 2 != 0) {
            int i2 = 94 / 0;
        }
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3128() {
        int i = (f2178 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        f2176 = i;
        Class<SmaatoSdk> cls = SmaatoSdk.class;
        int i2 = i + 43;
        f2178 = i2 % 128;
        if (i2 % 2 != 0) {
            return cls;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3129() {
        bx bxVar = new bx(m3127());
        f2176 = (f2178 + 63) % 128;
        return bxVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m3125(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f2179[i2 + i3]) ^ (((long) i3) * f2177)) ^ ((long) c)));
                        a.f91 = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
