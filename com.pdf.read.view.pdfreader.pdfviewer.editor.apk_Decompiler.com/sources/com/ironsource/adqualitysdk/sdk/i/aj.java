package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import com.ironsource.dc;

public final class aj {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int f296 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f297 = ((f296 + 91) % 128);

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f298;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f299;

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f300 = m469((byte) (28 - View.MeasureSpec.getMode(0)), "\u0001\u0002\u0002\u0003\u0004\u0005KK\u0007\b\t\n\u000b\u0006\r\u000e\n\u0007\u0007\u0002\b\f\u0011\t\u0011\u0010\u0007\u0000\f\u0017\n\u0006\u0014\r", 34 - Process.getGidForName("")).intern();

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String f301 = m469((byte) (79 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0001\u0002\u0002\u0003\u0004\u0005~~\r\b\t\n\u000b\u0006\r\u000e\n\u0007\u0007\u0002\b\f\u0011\t\u0011\u0010\u0007\u0000\f\u0017\n\u0006\u0014\r¼", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 34).intern();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f302 = m469((byte) (TextUtils.indexOf("", '0') + 33), "\u0001\u0002\u0002\u0003\u0004\u0005OO\t\b\t\n\u000b\u0006\r\u000e\n\u0007\u0007\u0002\b\f\u0011\t\u0011\u0010\u0007\u0000\f\u0017\n\u0006\u0014\r", 35 - TextUtils.indexOf("", "")).intern();

    static {
        m470();
        m469((byte) (((Process.getThreadPriority(0) + 20) >> 6) + 112), "\u001b\u0006\u001a\u0007\b\u001b\u000f\u001a\u001d\u0018\u001f !\"", 15 - (ViewConfiguration.getTapTimeout() >> 16)).intern();
    }

    public aj() {
        m469((byte) (60 - View.resolveSize(0, 0)), "\u0002\u0013\u0007\u0014\u000f\u0013\u0007\u0014\u0017\n\u0017\u0012\u0006\n", 14 - ImageFormat.getBitsPerPixel(0)).intern();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m469(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f298     // Catch:{ all -> 0x001e }
            char r2 = f299     // Catch:{ all -> 0x001e }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x0021
            int r10 = r10 + -1
            char r4 = r9[r10]     // Catch:{ all -> 0x001e }
            int r4 = r4 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x001e }
            r3[r10] = r4     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00e8
        L_0x0021:
            r4 = 1
            if (r10 <= r4) goto L_0x00e1
            r5 = 0
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
        L_0x0027:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            if (r5 >= r10) goto L_0x00e1
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x004f
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x004f:
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x0092
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x0092:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x00c1
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x00c1:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
        L_0x00d9:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + 2
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
            goto L_0x0027
        L_0x00e1:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
            r8.<init>(r3)     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r8
        L_0x00e8:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.aj.m469(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static void m470() {
        f299 = 6;
        f298 = new char[]{'h', 't', 'p', 's', ':', '/', 'i', '-', 'a', 'd', 'q', '.', 'm', 'e', 'o', 'n', 'u', 'y', '3', 'c', 'r', 'b', 'k', 'v', '1', 'E', 'C', 'w', dc.T, 'O', 'R', '7', 'D', '!', ',', 'j'};
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m473() {
        int i = f297 + 113;
        f296 = i % 128;
        if (i % 2 != 0) {
            return this.f300;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m475(String str) {
        int i = f296 + 89;
        f297 = i % 128;
        if (i % 2 == 0) {
            String r3 = m471(this.f301, str);
            f297 = (f296 + 97) % 128;
            return r3;
        }
        m471(this.f301, str);
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m476(String str) {
        int i = f296 + 113;
        f297 = i % 128;
        if (i % 2 == 0) {
            String r3 = m471(this.f300, str);
            int i2 = f297 + 49;
            f296 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 51 / 0;
            }
            return r3;
        }
        m471(this.f300, str);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m471(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            f297 = (f296 + 81) % 128;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(m469((byte) (116 - TextUtils.getTrimmedLength("")), "£", -Process.getGidForName("")).intern());
        int i = f297;
        if (str2 != null) {
            f296 = (i + 105) % 128;
        } else {
            f296 = (i + 19) % 128;
            str2 = "";
        }
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static String m472() {
        f296 = (f297 + 105) % 128;
        String intern = m469((byte) (60 - Gravity.getAbsoluteGravity(0, 0)), "\u0002\u0013\u0007\u0014\u000f\u0013\u0007\u0014\u0017\n\u0017\u0012\u0006\n", 15 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
        int i = f297 + 53;
        f296 = i % 128;
        if (i % 2 != 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m474() {
        int i = f297 + 111;
        f296 = i % 128;
        if (i % 2 != 0) {
            return this.f302;
        }
        throw null;
    }
}
