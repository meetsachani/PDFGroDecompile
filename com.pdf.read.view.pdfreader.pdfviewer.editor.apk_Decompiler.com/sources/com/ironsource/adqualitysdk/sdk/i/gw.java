package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import com.ogury.ad.OguryReward;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import io.presage.Presage;

public final class gw extends gi {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2184 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2185;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char[] f2186 = {'v', 237, 235, 241, 243, 242, 232, 198, 208, 237, 235, 241, 243, 242, 248, 214, 213, 243, '3', 'k', 't', 'u', 's'};

    public static class c extends gi {

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static int f2187 = 0;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int f2188 = 1;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static char f2189 = '\u0004';

        /* renamed from: ﾒ  reason: contains not printable characters */
        private static char[] f2190 = {'c', 'o', 'm', '.', 'g', 'u', 'r', 'y', 'a', 'd', 'O', 'R', 'e', 'w', 'f', 'h'};

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final String m3141() {
            byte mirror;
            int indexOf;
            int i = f2188 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f2187 = i % 128;
            if (i % 2 != 0) {
                mirror = (byte) ('_' << AndroidCharacter.getMirror('~'));
                indexOf = 50 - TextUtils.indexOf("", "", 0);
            } else {
                mirror = (byte) ('=' - AndroidCharacter.getMirror('0'));
                indexOf = TextUtils.indexOf("", "", 0) + 24;
            }
            String intern = m3140(mirror, "\u0001\u0002\u0003\u0000\u0000\u0005\u0006\u0007\u000b\u0007\t\n\u0002\u000b\u0005\u0006\u0007\u0004\b\u000f\f\t\u0005\n", indexOf).intern();
            f2188 = (f2187 + 31) % 128;
            return intern;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final String m3142() {
            f2187 = (f2188 + 57) % 128;
            String intern = m3140((byte) (81 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), "\u0000\u0005\u0006\u0007Ê", TextUtils.indexOf("", '0', 0, 0) + 6).intern();
            f2187 = (f2188 + 105) % 128;
            return intern;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final Class m3143() {
            int i = f2187 + 91;
            f2188 = i % 128;
            if (i % 2 != 0) {
                return OguryReward.class;
            }
            Class<OguryReward> cls = OguryReward.class;
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final bg m3144() {
            by byVar = new by(m3142());
            f2188 = (f2187 + 9) % 128;
            return byVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻛ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3140(byte r8, java.lang.String r9, int r10) {
            /*
                if (r9 == 0) goto L_0x0006
                char[] r9 = r9.toCharArray()
            L_0x0006:
                char[] r9 = (char[]) r9
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                monitor-enter(r0)
                char[] r1 = f2190     // Catch:{ all -> 0x001e }
                char r2 = f2189     // Catch:{ all -> 0x001e }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.gw.c.m3140(byte, java.lang.String, int):java.lang.String");
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3136() {
        int i = f2184 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2185 = i % 128;
        String intern = (i % 2 != 0 ? m3135(true, new int[]{0, 18, 135, 0}, "\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000") : m3135(true, new int[]{0, 18, 135, 0}, "\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000")).intern();
        f2184 = (f2185 + 3) % 128;
        return intern;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3137() {
        int i = f2185 + 117;
        f2184 = i % 128;
        return (i % 2 == 0 ? m3135(true, new int[]{18, 5, 0, 2}, "\u0001\u0000\u0000\u0001\u0001") : m3135(true, new int[]{18, 5, 0, 2}, "\u0001\u0000\u0000\u0001\u0001")).intern();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3138() {
        int i = f2184 + 15;
        f2185 = i % 128;
        if (i % 2 == 0) {
            return Presage.class;
        }
        Class<Presage> cls = Presage.class;
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3139() {
        cb cbVar = new cb(m3137());
        f2184 = (f2185 + 19) % 128;
        return cbVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3135(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f2186     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.gw.m3135(boolean, int[], java.lang.String):java.lang.String");
    }
}
