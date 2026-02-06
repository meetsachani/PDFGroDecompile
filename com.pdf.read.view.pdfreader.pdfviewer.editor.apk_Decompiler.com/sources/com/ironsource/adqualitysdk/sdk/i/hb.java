package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.cc;
import com.unity3d.services.UnityServices;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class hb extends gi {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2212 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char f2213 = '';

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f2214 = 'ꛧ';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f2215 = 'ṉ';

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f2216 = '⌨';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2217;

    public static class b extends gi {

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static int f2218 = 0;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static char[] f2219 = {'p', 222, 214, 215, 215, 214, 211, 186, 194, 214, 211, 201, 196, 186, 159, 185, 214, 211, 217, 212, 202, 175, 184, 211, 202, 175, 184, 212, 204, 206, 215, 220, 211, 212, 184, 177, 179, 190, 222, 214, 211, 217, 185, 181, 214, 209, 132, 266, 257, 246, 255, 264, 261, 255};

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static int f2220 = 1;

        /* renamed from: ﺙ  reason: contains not printable characters */
        private static boolean m3171() {
            boolean r0 = bc.m985((gi) new hb());
            int i = f2220 + 113;
            f2218 = i % 128;
            if (i % 2 != 0) {
                int i2 = 71 / 0;
            }
            return r0;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x0041, code lost:
            return m3172(true, new int[]{0, 46, 104, 0}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000").intern();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
            if (m3171() != false) goto L_0x001d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x001b, code lost:
            if (m3171() != false) goto L_0x001d;
         */
        /* renamed from: ﻐ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.String m3173() {
            /*
                r3 = this;
                int r0 = f2220
                int r0 = r0 + 125
                int r1 = r0 % 128
                f2218 = r1
                int r0 = r0 % 2
                r1 = 0
                if (r0 == 0) goto L_0x0017
                boolean r0 = m3171()
                r2 = 57
                int r2 = r2 / r1
                if (r0 == 0) goto L_0x002e
                goto L_0x001d
            L_0x0017:
                boolean r0 = m3171()
                if (r0 == 0) goto L_0x002e
            L_0x001d:
                int r0 = f2218
                int r0 = r0 + 65
                int r2 = r0 % 128
                f2220 = r2
                int r0 = r0 % 2
                r2 = 0
                if (r0 != 0) goto L_0x002d
                r0 = 8
                int r0 = r0 / r1
            L_0x002d:
                return r2
            L_0x002e:
                r0 = 46
                r2 = 104(0x68, float:1.46E-43)
                int[] r0 = new int[]{r1, r0, r2, r1}
                java.lang.String r1 = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000"
                r2 = 1
                java.lang.String r0 = m3172(r2, r0, r1)
                java.lang.String r0 = r0.intern()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hb.b.m3173():java.lang.String");
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final String m3174() {
            f2218 = (f2220 + 23) % 128;
            String intern = m3172(false, new int[]{46, 8, 148, 5}, "\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001").intern();
            f2218 = (f2220 + 59) % 128;
            return intern;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final Class m3175() {
            f2218 = (f2220 + 85) % 128;
            if (!m3171()) {
                return AdUnitActivity.class;
            }
            int i = f2220 + 95;
            f2218 = i % 128;
            if (i % 2 == 0) {
                return null;
            }
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final bg m3176() {
            cc.e eVar = new cc.e(m3174());
            f2220 = (f2218 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            return eVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3172(boolean r12, int[] r13, java.lang.String r14) {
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
                char[] r8 = f2219     // Catch:{ all -> 0x0038 }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hb.b.m3172(boolean, int[], java.lang.String):java.lang.String");
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3167() {
        f2217 = (f2212 + 5) % 128;
        String intern = m3166("팇Ƿꋸ絩ႾↁᏥ決䲇ﮡ?䤋髥ḻ濆㻅鬊뼸빓颴맔孬?浸髥ḻ濆㻅鬊뼸", Color.blue(0) + 34).intern();
        int i = f2217 + 39;
        f2212 = i % 128;
        if (i % 2 != 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3168() {
        int i = f2217 + 35;
        f2212 = i % 128;
        int i2 = i % 2;
        long globalActionKeyTimeout = ViewConfiguration.getGlobalActionKeyTimeout();
        return (i2 == 0 ? m3166("絩ႾↁᏥȗ?", 107 % (globalActionKeyTimeout > 0 ? 1 : (globalActionKeyTimeout == 0 ? 0 : -1))) : m3166("絩ႾↁᏥȗ?", 9 - (globalActionKeyTimeout > 0 ? 1 : (globalActionKeyTimeout == 0 ? 0 : -1)))).intern();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3169() {
        int i = (f2212 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        f2217 = i;
        Class<UnityServices> cls = UnityServices.class;
        int i2 = i + 77;
        f2212 = i2 % 128;
        if (i2 % 2 != 0) {
            return cls;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3170() {
        cc ccVar = new cc(m3168());
        f2217 = (f2212 + 47) % 128;
        return ccVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3166(java.lang.String r12, int r13) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.m.f2892
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x005b }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x005b }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r2     // Catch:{ all -> 0x005b }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x005b }
        L_0x0014:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            int r5 = r12.length     // Catch:{ all -> 0x005b }
            if (r4 >= r5) goto L_0x006e
            char r5 = r12[r4]     // Catch:{ all -> 0x005b }
            r3[r2] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x005b }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x005b }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = r2
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005d
            char r7 = r3[r5]     // Catch:{ all -> 0x005b }
            char r8 = r3[r2]     // Catch:{ all -> 0x005b }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = f2213     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f2214     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f2215     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f2216     // Catch:{ all -> 0x005b }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x005b }
            r3[r2] = r7     // Catch:{ all -> 0x005b }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            r12 = move-exception
            goto L_0x0075
        L_0x005d:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            char r6 = r3[r2]     // Catch:{ all -> 0x005b }
            r1[r4] = r6     // Catch:{ all -> 0x005b }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x005b }
            r1[r6] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 2
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r4     // Catch:{ all -> 0x005b }
            goto L_0x0014
        L_0x006e:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x005b }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x005b }
            monitor-exit(r0)     // Catch:{ all -> 0x005b }
            return r12
        L_0x0075:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hb.m3166(java.lang.String, int):java.lang.String");
    }
}
