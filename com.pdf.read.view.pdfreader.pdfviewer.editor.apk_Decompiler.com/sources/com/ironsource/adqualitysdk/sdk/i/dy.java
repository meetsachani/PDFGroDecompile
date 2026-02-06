package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class dy {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f1843 = 0;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f1844 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f1845 = {':'};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f1846 = -370601061070029443L;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private int f1847;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private e f1848;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f1849;

    public enum e {
        f1859,
        f1858,
        f1861,
        f1860,
        f1857,
        f1852,
        f1855,
        f1853;
        

        /* renamed from: ﭸ  reason: contains not printable characters */
        private static int f1850 = 1;

        /* renamed from: ﮌ  reason: contains not printable characters */
        private static int f1851;

        /* renamed from: ﱡ  reason: contains not printable characters */
        private static char[] f1854;

        static {
            int i = f1850 + 107;
            f1851 = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m2865(boolean r12, int[] r13, java.lang.String r14) {
            /*
                if (r14 == 0) goto L_0x0008
                java.lang.String r0 = "ISO-8859-1"
                byte[] r14 = r14.getBytes(r0)
            L_0x0008:
                byte[] r14 = (byte[]) r14
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
                monitor-enter(r0)
                r1 = 0
                r2 = r13[r1]     // Catch:{ all -> 0x0038 }
                r3 = 1
                r4 = r13[r3]     // Catch:{ all -> 0x0038 }
                r5 = 2
                r6 = r13[r5]     // Catch:{ all -> 0x0038 }
                r7 = 3
                r7 = r13[r7]     // Catch:{ all -> 0x0038 }
                char[] r8 = f1854     // Catch:{ all -> 0x0038 }
                char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
                if (r14 == 0) goto L_0x0049
                char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                r8 = r1
            L_0x0027:
                int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r10 >= r4) goto L_0x0048
                byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
                if (r11 != r3) goto L_0x003a
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 + r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
                goto L_0x0041
            L_0x0038:
                r12 = move-exception
                goto L_0x008b
            L_0x003a:
                char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                int r11 = r11 << r3
                int r11 = r11 - r8
                char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                r2[r10] = r8     // Catch:{ all -> 0x0038 }
            L_0x0041:
                char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
                int r10 = r10 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
                goto L_0x0027
            L_0x0048:
                r9 = r2
            L_0x0049:
                if (r7 <= 0) goto L_0x0058
                char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
                int r2 = r4 - r7
                java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
                java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
            L_0x0058:
                if (r12 == 0) goto L_0x006f
                char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x005e:
                int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r14 >= r4) goto L_0x006e
                int r2 = r4 - r14
                int r2 = r2 - r3
                char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
                r12[r14] = r2     // Catch:{ all -> 0x0038 }
                int r14 = r14 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
                goto L_0x005e
            L_0x006e:
                r9 = r12
            L_0x006f:
                if (r6 <= 0) goto L_0x0084
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            L_0x0073:
                int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                if (r12 >= r4) goto L_0x0084
                char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
                r1 = r13[r5]     // Catch:{ all -> 0x0038 }
                int r14 = r14 - r1
                char r14 = (char) r14     // Catch:{ all -> 0x0038 }
                r9[r12] = r14     // Catch:{ all -> 0x0038 }
                int r12 = r12 + 1
                com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
                goto L_0x0073
            L_0x0084:
                java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
                r12.<init>(r9)     // Catch:{ all -> 0x0038 }
                monitor-exit(r0)     // Catch:{ all -> 0x0038 }
                return r12
            L_0x008b:
                monitor-exit(r0)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dy.e.m2865(boolean, int[], java.lang.String):java.lang.String");
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public static void m2866() {
            f1854 = new char[]{')', 'P', 'S', 'X', 'O', 'H', 'G', 'B', 130, 128, 133, 141, 138, 131, 131, 131, 135, 140, 277, 276, 276, 275, 270, 271, 269, 141, 282, 276, 274, 273, 276, '#', 'F', 'K', 'M', 'K', 'Q', 'L', '4', 'n', 'o', 'k', 'p', 'y', 129, 252, 248, 253, 258, 260, 253, 'b', 191, 195, 203, 194};
        }
    }

    public dy(e eVar, String str, int i) {
        this.f1848 = eVar;
        this.f1849 = str;
        this.f1847 = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1848);
        sb.append(m2851((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), View.resolveSizeAndState(0, 0, 0), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 1)).intern());
        sb.append(this.f1849);
        String obj = sb.toString();
        int i = f1844 + 87;
        f1843 = i % 128;
        if (i % 2 != 0) {
            int i2 = 21 / 0;
        }
        return obj;
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    public final boolean m2852() {
        if (m2862() == e.f1858) {
            int i = f1844 + 13;
            f1843 = i % 128;
            if (i % 2 == 0) {
                return true;
            }
            throw null;
        }
        f1843 = (f1844 + 17) % 128;
        return false;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    public final boolean m2853() {
        f1844 = (f1843 + 63) % 128;
        if (m2862() == e.f1859) {
            int i = f1843 + 43;
            f1844 = i % 128;
            return i % 2 != 0;
        }
        f1843 = (f1844 + 9) % 128;
        return false;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final boolean m2854() {
        f1844 = (f1843 + 75) % 128;
        if (m2862() == e.f1857) {
            int i = f1843 + 15;
            f1844 = i % 128;
            return i % 2 != 0;
        }
        f1843 = (f1844 + 47) % 128;
        return false;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final boolean m2855() {
        int i = f1844 + 39;
        f1843 = i % 128;
        if (i % 2 != 0) {
            int i2 = 55 / 0;
            if (m2862() == e.f1853) {
                return true;
            }
        } else if (m2862() == e.f1853) {
            return true;
        }
        f1844 = (f1843 + 71) % 128;
        return false;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final boolean m2856() {
        if (m2862() == e.f1861) {
            int i = f1844 + 35;
            f1843 = i % 128;
            return i % 2 == 0;
        }
        int i2 = f1844 + 35;
        f1843 = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final boolean m2857() {
        f1844 = (f1843 + 53) % 128;
        if (m2862() != e.f1855) {
            return false;
        }
        int i = f1844 + 33;
        f1843 = i % 128;
        return i % 2 == 0;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final boolean m2858() {
        if (m2862() != e.f1852) {
            return false;
        }
        int i = (f1844 + 55) % 128;
        f1843 = i;
        int i2 = i + 37;
        f1844 = i2 % 128;
        if (i2 % 2 != 0) {
            return true;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final boolean m2860(String str) {
        f1843 = (f1844 + 5) % 128;
        boolean equals = this.f1849.equals(str);
        int i = f1844 + 89;
        f1843 = i % 128;
        if (i % 2 == 0) {
            return equals;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final int m2861() {
        int i = f1844 + 53;
        f1843 = i % 128;
        if (i % 2 == 0) {
            return this.f1847;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final e m2862() {
        int i = f1843;
        e eVar = this.f1848;
        int i2 = i + 21;
        f1844 = i2 % 128;
        if (i2 % 2 != 0) {
            return eVar;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final boolean m2863() {
        int i = f1843 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1844 = i % 128;
        if (i % 2 == 0) {
            m2859();
            throw null;
        } else if (m2859() || m2854()) {
            return true;
        } else {
            int i2 = f1843 + 25;
            f1844 = i2 % 128;
            if (i2 % 2 != 0) {
                return m2858() || m2857();
            }
            m2858();
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2864() {
        int i = f1843;
        int i2 = i + 55;
        f1844 = i2 % 128;
        if (i2 % 2 != 0) {
            String str = this.f1849;
            int i3 = i + 19;
            f1844 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 8 / 0;
            }
            return str;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m2851(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f1845[i2 + i3]) ^ (((long) i3) * f1846)) ^ ((long) c)));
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

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final boolean m2859() {
        f1844 = (f1843 + 63) % 128;
        if (m2862() == e.f1860) {
            return true;
        }
        f1844 = (f1843 + 49) % 128;
        return false;
    }
}
