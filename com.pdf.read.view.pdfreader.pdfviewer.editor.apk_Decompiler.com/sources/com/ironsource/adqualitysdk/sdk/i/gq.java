package com.ironsource.adqualitysdk.sdk.i;

import com.moloco.sdk.publisher.Moloco;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class gq extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2156 = 1;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f2157 = {'g', 201, 201, 205, 205, 190, 157, 176, 203, 198, 205, 206, 202, 199, 203, 210, 175, 172, 199, 203, 176, 174, 201, 201, 205, 205, 206, 173, 173, 206, 201, 's', 232, 231, 231, 227, 227};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2158;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3105(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f2157     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.gq.m3105(boolean, int[], java.lang.String):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3106() {
        f2158 = (f2156 + 101) % 128;
        String intern = m3105(true, new int[]{0, 31, 96, 0}, "\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000").intern();
        f2158 = (f2156 + 119) % 128;
        return intern;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3107() {
        f2158 = (f2156 + 87) % 128;
        String intern = m3105(false, new int[]{31, 6, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 0}, "\u0001\u0000\u0001\u0001\u0000\u0000").intern();
        f2158 = (f2156 + 35) % 128;
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3108() {
        int i = f2156 + 115;
        f2158 = i % 128;
        if (i % 2 == 0) {
            return Moloco.class;
        }
        int i2 = 49 / 0;
        return Moloco.class;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3109() {
        bs bsVar = new bs(m3107());
        f2156 = (f2158 + 117) % 128;
        return bsVar;
    }
}
