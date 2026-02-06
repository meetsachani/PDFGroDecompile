package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class jb {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2628 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2629 = 27;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f2630 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f2631;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String f2632;

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f2633;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String f2634;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private boolean f2635;

    public static class b extends jb {

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static long f2636 = 8586098408368626076L;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static char[] f2637 = {'c', 55795, 45910, 36018, 'j', 55791, 45911, 36026, 26206, 16489, 6598, 62247};

        public b(String str, String str2) {
            super(str, m3581(4 - (ViewConfiguration.getEdgeSlop() >> 16), (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1, (char) View.resolveSize(0, 0)).intern(), str2, m3581(TextUtils.lastIndexOf("", '0', 0, 0) + 9, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 4, (char) (ViewConfiguration.getFadingEdgeLength() >> 16)).intern(), (byte) 0);
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static String m3581(int i, int i2, char c) {
            String str;
            synchronized (a.f90) {
                try {
                    char[] cArr = new char[i];
                    a.f91 = 0;
                    while (true) {
                        int i3 = a.f91;
                        if (i3 < i) {
                            cArr[i3] = (char) ((int) ((((long) f2637[i2 + i3]) ^ (((long) i3) * f2636)) ^ ((long) c)));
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

    public static class e extends jb {

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static long f2638 = 699219486559424016L;

        public e(String str, String str2) {
            super(str, m3582("칳︪껔庁", (ViewConfiguration.getScrollBarSize() >> 8) + 12373).intern(), str2, m3582("칺ゴ㏑㋻㕢㑆㝴㦒", (Process.myTid() >> 22) + 65239).intern(), (byte) 0);
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾒ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3582(java.lang.String r6, int r7) {
            /*
                if (r6 == 0) goto L_0x0006
                char[] r6 = r6.toCharArray()
            L_0x0006:
                char[] r6 = (char[]) r6
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
                monitor-enter(r0)
                com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
                int r7 = r6.length     // Catch:{ all -> 0x002d }
                char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
                r1 = 0
                com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            L_0x0013:
                int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                int r2 = r6.length     // Catch:{ all -> 0x002d }
                if (r1 >= r2) goto L_0x002f
                char r2 = r6[r1]     // Catch:{ all -> 0x002d }
                int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
                int r3 = r3 * r1
                r2 = r2 ^ r3
                long r2 = (long) r2     // Catch:{ all -> 0x002d }
                long r4 = f2638     // Catch:{ all -> 0x002d }
                long r2 = r2 ^ r4
                int r2 = (int) r2     // Catch:{ all -> 0x002d }
                char r2 = (char) r2     // Catch:{ all -> 0x002d }
                r7[r1] = r2     // Catch:{ all -> 0x002d }
                int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                int r1 = r1 + 1
                com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                goto L_0x0013
            L_0x002d:
                r6 = move-exception
                goto L_0x0036
            L_0x002f:
                java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
                r6.<init>(r7)     // Catch:{ all -> 0x002d }
                monitor-exit(r0)     // Catch:{ all -> 0x002d }
                return r6
            L_0x0036:
                monitor-exit(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jb.e.m3582(java.lang.String, int):java.lang.String");
        }
    }

    public /* synthetic */ jb(String str, String str2, String str3, String str4, byte b2) {
        this(str, str2, str3, str4);
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static String m3574() {
        f2630 = (f2628 + 101) % 128;
        String r0 = as.m541().m556();
        f2628 = (f2630 + 3) % 128;
        return r0;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3576() {
        f2630 = (f2628 + 81) % 128;
        String replace = m3580().replace(m3575(-TextUtils.lastIndexOf("", '0', 0), -TextUtils.indexOf("", '0', 0, 0), Color.argb(0, 0, 0, 0) + 74, "\u0000", false).intern(), m3575(TextUtils.indexOf("", "") + 1, (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 73, "\u0000", false).intern());
        int i = f2630 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2628 = i % 128;
        if (i % 2 == 0) {
            return replace;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3577() {
        int i = (f2628 + 83) % 128;
        f2630 = i;
        String str = this.f2633;
        int i2 = i + 95;
        f2628 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 78 / 0;
        }
        return str;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m3578() {
        int i = f2630 + 49;
        f2628 = i % 128;
        this.f2635 = i % 2 != 0;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m3579() {
        int i = (f2630 + 95) % 128;
        f2628 = i;
        String str = this.f2634;
        f2630 = (i + 57) % 128;
        return str;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m3580() {
        f2630 = (f2628 + 5) % 128;
        String intern = m3575(8 - TextUtils.getOffsetAfter("", 0), 8 - TextUtils.lastIndexOf("", '0', 0, 0), 126 - (ViewConfiguration.getTouchSlop() >> 8), "\u0002\n\f\u0011\u0002\u0001￿ￌ\u000f", false).intern();
        String r4 = m3574();
        if (!(!this.f2635)) {
            f2630 = (f2628 + 113) % 128;
            if (!TextUtils.isEmpty(r4)) {
                StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(intern);
                OooOO0O.append(m3575(ExpandableListView.getPackedPositionType(0) + 4, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 3, 121 - TextUtils.getOffsetBefore("", 0), "￑\u0018\u0010\u0007", true).intern());
                OooOO0O.append(r4);
                intern = C5436HISPj7KHQ7.OooOOOo(OooOO0O, m3575(1 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1, 74 - (ViewConfiguration.getTouchSlop() >> 8), "\u0000", false));
            }
        }
        StringBuilder OooOO0O2 = C2371HISPj7KHQ7.OooOO0O(intern);
        OooOO0O2.append(this.f2633);
        OooOO0O2.append(m3575(1 - KeyEvent.keyCodeFromString(""), (ViewConfiguration.getLongPressTimeout() >> 16) + 1, 74 - Color.argb(0, 0, 0, 0), "\u0000", false).intern());
        OooOO0O2.append(this.f2631);
        OooOO0O2.append(m3575(2 - (ViewConfiguration.getFadingEdgeLength() >> 16), TextUtils.indexOf("", "", 0, 0) + 5, Color.alpha(0) + 106, "\u0012￟￟\u0015\u001f", true).intern());
        OooOO0O2.append(this.f2634);
        OooOO0O2.append(m3575((ViewConfiguration.getEdgeSlop() >> 16) + 1, KeyEvent.keyCodeFromString("") + 1, TextUtils.lastIndexOf("", '0') + 74, "\u0000", false).intern());
        OooOO0O2.append(this.f2632);
        String obj = OooOO0O2.toString();
        int i = f2628 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2630 = i % 128;
        if (i % 2 != 0) {
            return obj;
        }
        throw null;
    }

    private jb(String str, String str2, String str3, String str4) {
        this.f2633 = str;
        this.f2631 = str2;
        this.f2634 = str3;
        this.f2632 = str4;
        this.f2635 = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3575(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
            monitor-enter(r0)
            char[] r1 = new char[r7]     // Catch:{ all -> 0x002f }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x0010:
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r3 >= r7) goto L_0x0031
            char r3 = r9[r3]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
            int r4 = r4 + r8
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            char r4 = r1[r3]     // Catch:{ all -> 0x002f }
            int r5 = f2629     // Catch:{ all -> 0x002f }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = r3 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r3     // Catch:{ all -> 0x002f }
            goto L_0x0010
        L_0x002f:
            r6 = move-exception
            goto L_0x0067
        L_0x0031:
            if (r6 <= 0) goto L_0x0048
            com.ironsource.adqualitysdk.sdk.i.b.f696 = r6     // Catch:{ all -> 0x002f }
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            java.lang.System.arraycopy(r1, r2, r6, r2, r7)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r2, r1, r9, r8)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r8, r1, r2, r9)     // Catch:{ all -> 0x002f }
        L_0x0048:
            if (r10 == 0) goto L_0x0060
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x004e:
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r8 >= r7) goto L_0x005f
            int r9 = r7 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x002f }
            r6[r8] = r9     // Catch:{ all -> 0x002f }
            int r8 = r8 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r8     // Catch:{ all -> 0x002f }
            goto L_0x004e
        L_0x005f:
            r1 = r6
        L_0x0060:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002f }
            r6.<init>(r1)     // Catch:{ all -> 0x002f }
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            return r6
        L_0x0067:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jb.m3575(int, int, int, java.lang.String, boolean):java.lang.String");
    }
}
