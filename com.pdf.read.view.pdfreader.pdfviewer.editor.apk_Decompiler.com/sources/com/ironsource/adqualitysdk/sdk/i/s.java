package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;

public final class s {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2990 = 1;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static boolean f2991;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2992;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean f2993;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static final Handler f2994 = m4071();

    /* renamed from: ｋ  reason: contains not printable characters */
    private static final Handler f2995 = new Handler(Looper.getMainLooper());

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f2996;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2997;

    static {
        m4067();
        int i = f2990 + 43;
        f2992 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m4066(it itVar, long j) {
        int i = f2990 + 119;
        f2992 = i % 128;
        if (i % 2 != 0) {
            try {
                m4069().postDelayed(itVar, j);
                int i2 = 6 / 0;
            } catch (Error unused) {
                n.m3955(m4073((int[]) null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), (String) null, "").intern(), m4073((int[]) null, 127 - (ViewConfiguration.getTouchSlop() >> 8), (String) null, "").intern(), false);
            }
        } else {
            m4069().postDelayed(itVar, j);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m4067() {
        f2993 = true;
        f2991 = true;
        f2997 = 299;
        f2996 = new char[]{364, 399, 380, 416, 396, 407, 404, 415, 420, 382, 367, 374, 369, 400, 331, 410, 411, 414, 409, 408, 403, 413, 402, 397, 398, 406, 383, 365, 370, 343, 345};
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static Handler m4069() {
        Handler handler;
        int i = f2990;
        int i2 = i + 61;
        f2992 = i2 % 128;
        if (i2 % 2 != 0) {
            handler = f2995;
            int i3 = 71 / 0;
        } else {
            handler = f2995;
        }
        f2992 = (i + 35) % 128;
        return handler;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static void m4072(it itVar) {
        f2992 = (f2990 + 99) % 128;
        try {
            m4069().post(itVar);
            int i = f2992 + 17;
            f2990 = i % 128;
            if (i % 2 == 0) {
                int i2 = 56 / 0;
            }
        } catch (Error unused) {
            n.m3955(m4073((int[]) null, TextUtils.getOffsetAfter("", 0) + 127, (String) null, "").intern(), m4073((int[]) null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, (String) null, "").intern(), false);
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static void m4074(it itVar) {
        int i = f2992 + 77;
        f2990 = i % 128;
        if (i % 2 == 0) {
            try {
                m4064().post(itVar);
                int i2 = 93 / 0;
            } catch (Error unused) {
                n.m3955(m4073((int[]) null, ExpandableListView.getPackedPositionGroup(0) + 127, (String) null, "").intern(), m4073((int[]) null, 126 - TextUtils.lastIndexOf("", '0', 0), (String) null, "").intern(), false);
            }
        } else {
            m4064().post(itVar);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m4068(it itVar, long j) {
        int i = f2992 + 9;
        f2990 = i % 128;
        if (i % 2 != 0) {
            try {
                m4064().postDelayed(itVar, j);
                f2990 = (f2992 + 1) % 128;
            } catch (Error unused) {
                n.m3955(m4073((int[]) null, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 127, (String) null, "").intern(), m4073((int[]) null, (ViewConfiguration.getScrollBarSize() >> 8) + 127, (String) null, "").intern(), false);
            }
        } else {
            m4064().postDelayed(itVar, j);
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static void m4070(it itVar) {
        int i = f2990 + 19;
        f2992 = i % 128;
        if (i % 2 != 0) {
            m4075();
            throw null;
        } else if (m4075()) {
            itVar.run();
        } else {
            m4072(itVar);
            int i2 = f2992 + 45;
            f2990 = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:6|7|12|13|14|4) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003a, code lost:
        r3 = 2 / 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003b, code lost:
        return r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002f, code lost:
        r0 = f2990 + 11;
        f2992 = r0 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0038, code lost:
        if ((r0 % 2) == 0) goto L_0x003b;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x003c */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.os.Handler m4071() {
        /*
            java.lang.String r0 = ""
            r1 = 48
            r2 = 1
            r3 = 2
            r4 = 0
            android.os.HandlerThread r5 = new android.os.HandlerThread     // Catch:{ Error -> 0x006d }
            r6 = 0
            int r6 = android.widget.ExpandableListView.getPackedPositionGroup(r6)     // Catch:{ Error -> 0x006d }
            int r6 = 127 - r6
            java.lang.String r7 = ""
            java.lang.String r6 = m4073(r4, r6, r4, r7)     // Catch:{ Error -> 0x006d }
            java.lang.String r6 = r6.intern()     // Catch:{ Error -> 0x006d }
            r5.<init>(r6)     // Catch:{ Error -> 0x006d }
            r6 = 0
            r7 = r6
        L_0x0020:
            r8 = 3
            if (r7 >= r8) goto L_0x0064
            r5.start()     // Catch:{ Error -> 0x003c }
            android.os.Handler r8 = new android.os.Handler     // Catch:{ Error -> 0x003c }
            android.os.Looper r9 = r5.getLooper()     // Catch:{ Error -> 0x003c }
            r8.<init>(r9)     // Catch:{ Error -> 0x003c }
            int r0 = f2990
            int r0 = r0 + 11
            int r1 = r0 % 128
            f2992 = r1
            int r0 = r0 % r3
            if (r0 == 0) goto L_0x003b
            int r3 = r3 / r6
        L_0x003b:
            return r8
        L_0x003c:
            int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ Error -> 0x006d }
            int r8 = r8 >> 8
            int r8 = r8 + 127
            java.lang.String r8 = m4073(r4, r8, r4, r0)     // Catch:{ Error -> 0x006d }
            java.lang.String r8 = r8.intern()     // Catch:{ Error -> 0x006d }
            java.lang.String r9 = ""
            int r9 = android.text.TextUtils.lastIndexOf(r9, r1, r6, r6)     // Catch:{ Error -> 0x006d }
            int r9 = r9 + 128
            java.lang.String r10 = ""
            java.lang.String r9 = m4073(r4, r9, r4, r10)     // Catch:{ Error -> 0x006d }
            java.lang.String r9 = r9.intern()     // Catch:{ Error -> 0x006d }
            com.ironsource.adqualitysdk.sdk.i.n.m3955(r8, r9, r2)     // Catch:{ Error -> 0x006d }
            int r7 = r7 + 1
            goto L_0x0020
        L_0x0064:
            int r0 = f2992
            int r0 = r0 + 49
            int r0 = r0 % 128
            f2990 = r0
            goto L_0x0090
        L_0x006d:
            char r1 = android.text.AndroidCharacter.getMirror(r1)
            int r1 = r1 + 79
            java.lang.String r0 = m4073(r4, r1, r4, r0)
            java.lang.String r0 = r0.intern()
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r1 = r1 >> 16
            int r1 = r1 + 127
            java.lang.String r5 = ""
            java.lang.String r1 = m4073(r4, r1, r4, r5)
            java.lang.String r1 = r1.intern()
            com.ironsource.adqualitysdk.sdk.i.n.m3955(r0, r1, r2)
        L_0x0090:
            int r0 = f2990
            int r0 = r0 + 53
            int r1 = r0 % 128
            f2992 = r1
            int r0 = r0 % r3
            if (r0 != 0) goto L_0x009c
            return r4
        L_0x009c:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.s.m4071():android.os.Handler");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m4065(it itVar) {
        f2992 = (f2990 + 107) % 128;
        if (m4075()) {
            f2992 = (f2990 + 53) % 128;
            m4074(itVar);
            f2992 = (f2990 + 15) % 128;
            return;
        }
        itVar.run();
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static boolean m4075() {
        f2992 = (f2990 + 49) % 128;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return false;
        }
        f2990 = (f2992 + 47) % 128;
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m4073(int[] r5, int r6, java.lang.String r7, java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r8 = r8.getBytes(r0)
        L_0x0008:
            byte[] r8 = (byte[]) r8
            if (r7 == 0) goto L_0x0010
            char[] r7 = r7.toCharArray()
        L_0x0010:
            char[] r7 = (char[]) r7
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
            monitor-enter(r0)
            char[] r1 = f2996     // Catch:{ all -> 0x0042 }
            int r2 = f2997     // Catch:{ all -> 0x0042 }
            boolean r3 = f2991     // Catch:{ all -> 0x0042 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r5 = r8.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0025:
            int r7 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r7 >= r3) goto L_0x0044
            int r7 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 + r6
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r7] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0025
        L_0x0042:
            r5 = move-exception
            goto L_0x00a5
        L_0x0044:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x004b:
            boolean r8 = f2993     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x007a
            int r5 = r7.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0056:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            char r3 = r7[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r6
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x007a:
            int r7 = r5.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r7     // Catch:{ all -> 0x0042 }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0081:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x009e
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            r3 = r5[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r6
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r7[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0081
        L_0x009e:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r7)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x00a5:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.s.m4073(int[], int, java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static Handler m4064() {
        int i = f2992 + 31;
        f2990 = i % 128;
        if (i % 2 != 0) {
            return f2994;
        }
        int i2 = 70 / 0;
        return f2994;
    }
}
