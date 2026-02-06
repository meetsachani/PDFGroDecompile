package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.warren.VungleApiClient;

public abstract class gz extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f2195 = {'v', 19255, 38634, 57761, 11620, 30767};

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f2196 = 976425894902778690L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2197 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2198 = 1;

    public static class c extends gz {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static long f2199 = 0;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static int f2200 = 0;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static char f2201 = '펇';

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static int f2202 = 1;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static int f2203;

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3153(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
            /*
                if (r11 == 0) goto L_0x0006
                char[] r11 = r11.toCharArray()
            L_0x0006:
                char[] r11 = (char[]) r11
                if (r10 == 0) goto L_0x000e
                char[] r10 = r10.toCharArray()
            L_0x000e:
                char[] r10 = (char[]) r10
                if (r9 == 0) goto L_0x0016
                char[] r9 = r9.toCharArray()
            L_0x0016:
                char[] r9 = (char[]) r9
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.j.f2591
                monitor-enter(r0)
                java.lang.Object r9 = r9.clone()     // Catch:{ all -> 0x007c }
                char[] r9 = (char[]) r9     // Catch:{ all -> 0x007c }
                java.lang.Object r11 = r11.clone()     // Catch:{ all -> 0x007c }
                char[] r11 = (char[]) r11     // Catch:{ all -> 0x007c }
                r1 = 0
                char r2 = r9[r1]     // Catch:{ all -> 0x007c }
                r8 = r8 ^ r2
                char r8 = (char) r8     // Catch:{ all -> 0x007c }
                r9[r1] = r8     // Catch:{ all -> 0x007c }
                r8 = 2
                char r2 = r11[r8]     // Catch:{ all -> 0x007c }
                char r7 = (char) r7     // Catch:{ all -> 0x007c }
                int r2 = r2 + r7
                char r7 = (char) r2     // Catch:{ all -> 0x007c }
                r11[r8] = r7     // Catch:{ all -> 0x007c }
                int r7 = r10.length     // Catch:{ all -> 0x007c }
                char[] r8 = new char[r7]     // Catch:{ all -> 0x007c }
                com.ironsource.adqualitysdk.sdk.i.j.f2589 = r1     // Catch:{ all -> 0x007c }
            L_0x003b:
                int r1 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
                if (r1 >= r7) goto L_0x007e
                int r2 = r1 + 2
                int r2 = r2 % 4
                int r3 = r1 + 3
                int r3 = r3 % 4
                int r1 = r1 % 4
                char r1 = r9[r1]     // Catch:{ all -> 0x007c }
                int r1 = r1 * 32718
                char r2 = r11[r2]     // Catch:{ all -> 0x007c }
                int r1 = r1 + r2
                r4 = 65535(0xffff, float:9.1834E-41)
                int r1 = r1 % r4
                char r1 = (char) r1     // Catch:{ all -> 0x007c }
                com.ironsource.adqualitysdk.sdk.i.j.f2590 = r1     // Catch:{ all -> 0x007c }
                char r5 = r9[r3]     // Catch:{ all -> 0x007c }
                int r5 = r5 * 32718
                int r5 = r5 + r2
                int r5 = r5 / r4
                char r2 = (char) r5     // Catch:{ all -> 0x007c }
                r11[r3] = r2     // Catch:{ all -> 0x007c }
                r9[r3] = r1     // Catch:{ all -> 0x007c }
                int r2 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
                char r3 = r10[r2]     // Catch:{ all -> 0x007c }
                r1 = r1 ^ r3
                long r3 = (long) r1     // Catch:{ all -> 0x007c }
                long r5 = f2199     // Catch:{ all -> 0x007c }
                long r3 = r3 ^ r5
                int r1 = f2200     // Catch:{ all -> 0x007c }
                long r5 = (long) r1     // Catch:{ all -> 0x007c }
                long r3 = r3 ^ r5
                char r1 = f2201     // Catch:{ all -> 0x007c }
                long r5 = (long) r1     // Catch:{ all -> 0x007c }
                long r3 = r3 ^ r5
                int r1 = (int) r3     // Catch:{ all -> 0x007c }
                char r1 = (char) r1     // Catch:{ all -> 0x007c }
                r8[r2] = r1     // Catch:{ all -> 0x007c }
                int r2 = r2 + 1
                com.ironsource.adqualitysdk.sdk.i.j.f2589 = r2     // Catch:{ all -> 0x007c }
                goto L_0x003b
            L_0x007c:
                r7 = move-exception
                goto L_0x0085
            L_0x007e:
                java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x007c }
                r7.<init>(r8)     // Catch:{ all -> 0x007c }
                monitor-exit(r0)     // Catch:{ all -> 0x007c }
                return r7
            L_0x0085:
                monitor-exit(r0)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.gz.c.m3153(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final String m3154() {
            f2202 = (f2203 + 21) % 128;
            String intern = m3153(1562235182 - MotionEvent.axisFromString(""), (char) ((Process.getThreadPriority(0) + 20) >> 6), "⿅᷑陝捱", "읫㹞圪䚞蟃賻쾇⥪맅祜渻嗇꫐廗㉴㵹⬻炟耸㫶㭤ວ渹秲訚ⵛ쮹➀య⯶", "\u0000\u0000\u0000\u0000").intern();
            int i = f2203 + 37;
            f2202 = i % 128;
            if (i % 2 != 0) {
                return intern;
            }
            throw null;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final Class m3155() {
            int i = f2203 + 9;
            int i2 = i % 128;
            f2202 = i2;
            if (i % 2 != 0) {
                Class<VungleApiClient> cls = VungleApiClient.class;
                int i3 = i2 + 51;
                f2203 = i3 % 128;
                if (i3 % 2 == 0) {
                    return cls;
                }
                throw null;
            }
            Class<VungleApiClient> cls2 = VungleApiClient.class;
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final bg m3156() {
            cd cdVar = new cd(m3153(-16777216 - Color.rgb(0, 0, 0), (char) (TextUtils.indexOf("", '0') + 18431), "鍢︲﹪㭇", "そ╉꬚驇퓢", "\u0000\u0000\u0000\u0000").intern());
            int i = f2202 + 7;
            f2203 = i % 128;
            if (i % 2 == 0) {
                return cdVar;
            }
            throw null;
        }
    }

    public static class e extends gz {

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static int f2204 = 1;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static int f2205;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int[] f2206 = {-166519512, 771190380, -1021251276, 2002935051, -384155315, 1720935986, -1420635925, 447681101, -2006366280, -868082003, 2124188974, -604079263, -1036450136, -769972014, -1674965777, 1926117700, -72276627, -1956067187};

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static String m3157(int[] iArr, int i) {
            String str;
            synchronized (d.f1608) {
                try {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[(iArr.length << 1)];
                    int[] iArr2 = (int[]) f2206.clone();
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
        public final String m3158() {
            int i = f2205 + 93;
            f2204 = i % 128;
            return (i % 2 == 0 ? m3157(new int[]{-1671615976, -356356412, 63039004, -1432051197, 646148875, 908773823, -712483812, -1148860541, 1804087072, 517514856, -1865104729, -991014761, -196292485, -2048437421, 82813273, -974088893, 1861605489, 750244452, -1216066011, 2029038506, -720223063, -432728645, -1138143007, -285953095}, 62 - KeyEvent.keyCodeFromString("")) : m3157(new int[]{-1671615976, -356356412, 63039004, -1432051197, 646148875, 908773823, -712483812, -1148860541, 1804087072, 517514856, -1865104729, -991014761, -196292485, -2048437421, 82813273, -974088893, 1861605489, 750244452, -1216066011, 2029038506, -720223063, -432728645, -1138143007, -285953095}, 47 - KeyEvent.keyCodeFromString(""))).intern();
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final Class m3159() {
            int i = f2204;
            int i2 = i + 9;
            f2205 = i2 % 128;
            if (i2 % 2 == 0) {
                f2205 = (i + 37) % 128;
                return com.vungle.ads.internal.network.VungleApiClient.class;
            }
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final bg m3160() {
            ci ciVar = new ci(m3152());
            int i = f2205 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f2204 = i % 128;
            if (i % 2 == 0) {
                int i2 = 24 / 0;
            }
            return ciVar;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m3151(int i, int i2, char c2) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f2195[i2 + i3]) ^ (((long) i3) * f2196)) ^ ((long) c2)));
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

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3152() {
        f2198 = (f2197 + 63) % 128;
        String intern = m3151((ViewConfiguration.getEdgeSlop() >> 16) + 6, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern();
        int i = f2198 + 101;
        f2197 = i % 128;
        if (i % 2 == 0) {
            return intern;
        }
        throw null;
    }
}
