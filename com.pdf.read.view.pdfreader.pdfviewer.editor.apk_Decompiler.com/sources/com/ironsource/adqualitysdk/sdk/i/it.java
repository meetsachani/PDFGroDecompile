package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;

public abstract class it implements Runnable {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f2503 = {54883, 57639, 47296, 29600, 2841, 49864, 40329, 21884, 27849, 10171, 65378, 46803, 16771, 6520, 'E', 14112, 28374, 42393, 56634, 5306, 19333, 33616, 47792, 61825, 10584, 24807, 38827, 53081, 1628, 'C', 14142, 28357, 42373, 56635, 5298, 48168, 'D', 14135, 28368, 42391, 56609, 5366, 19359, 33540};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f2504 = 5018789748691646290L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2505 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2506 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m3465(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f2503[i2 + i3]) ^ (((long) i3) * f2504)) ^ ((long) c)));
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

    public final void run() {
        int i = f2506 + 37;
        f2505 = i % 128;
        if (i % 2 == 0) {
            try {
                m3467();
            } catch (Throwable unused) {
            }
        } else {
            m3467();
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public void m3466(Throwable th) {
        String intern = m3465(14 - (ViewConfiguration.getTapTimeout() >> 16), ViewConfiguration.getScrollDefaultDelay() >> 16, (char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 54839)).intern();
        StringBuilder sb = new StringBuilder();
        sb.append(m3465(15 - TextUtils.indexOf("", "", 0), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 13, (char) (ViewConfiguration.getTouchSlop() >> 8)).intern());
        sb.append(getClass().getName());
        String obj = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m3465(6 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 30 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (char) Color.red(0)).intern());
        sb2.append(getClass().getName());
        sb2.append(m3465((ViewConfiguration.getScrollDefaultDelay() >> 16) + 1, 35 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (TextUtils.indexOf("", '0', 0) + 48130)).intern());
        kb.m3851(intern, obj, sb2.toString(), th);
        String intern2 = m3465(View.combineMeasuredStates(0, 0) + 14, ViewConfiguration.getScrollDefaultDelay() >> 16, (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 54839)).intern();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(m3465(TextUtils.indexOf("", '0') + 16, 14 - (ViewConfiguration.getEdgeSlop() >> 16), (char) (-1 - TextUtils.lastIndexOf("", '0'))).intern());
        sb3.append(getClass().getName());
        n.m3961(intern2, sb3.toString());
        n.m3958(m3465(Color.blue(0) + 14, -1 - Process.getGidForName(""), (char) (54839 - Color.alpha(0))).intern(), m3465(7 - ExpandableListView.getPackedPositionChild(0), View.resolveSizeAndState(0, 0, 0) + 36, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern(), th);
        int i = f2505 + 69;
        f2506 = i % 128;
        if (i % 2 == 0) {
            int i2 = 98 / 0;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public abstract void m3467() throws Exception;
}
