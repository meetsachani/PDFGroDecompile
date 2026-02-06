package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.view.ViewConfiguration;
import com.amazon.device.ads.DTBAdRequest;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class gb extends gi {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2085 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f2086 = 2000707303426420125L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2087;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3021() {
        f2085 = (f2087 + 59) % 128;
        String intern = m3020("俰侓﬇ꗾͥᛵ纩쮜痢彻㐱籔⍷ꇬ㚾泉嬁际㱄႕ꆦ?蛈컄娪ऊ켓葨ಸ늹ᆿ緭씃ﰣ婎", 1 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern();
        int i = f2087 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2085 = i % 128;
        if (i % 2 != 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3022() {
        int i = f2085 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f2087 = i % 128;
        int i2 = i % 2;
        return m3020("㋎㊯顃࿉᠒疳풒킿蓕㰼鸆朩幕", -ImageFormat.getBitsPerPixel(0)).intern();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3023() {
        int i = f2085 + 63;
        f2087 = i % 128;
        if (i % 2 == 0) {
            return DTBAdRequest.class;
        }
        Class<DTBAdRequest> cls = DTBAdRequest.class;
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3024() {
        bj bjVar = new bj(m3022());
        int i = f2085 + 41;
        f2087 = i % 128;
        if (i % 2 != 0) {
            int i2 = 62 / 0;
        }
        return bjVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3020(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f2086     // Catch:{ all -> 0x0034 }
            char[] r9 = com.ironsource.adqualitysdk.sdk.i.f.m2954(r1, r9, r10)     // Catch:{ all -> 0x0034 }
            r10 = 4
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r10     // Catch:{ all -> 0x0034 }
        L_0x0014:
            int r1 = com.ironsource.adqualitysdk.sdk.i.f.f1976     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            if (r1 >= r2) goto L_0x0036
            int r2 = r1 + -4
            com.ironsource.adqualitysdk.sdk.i.f.f1975 = r2     // Catch:{ all -> 0x0034 }
            char r3 = r9[r1]     // Catch:{ all -> 0x0034 }
            int r4 = r1 % 4
            char r4 = r9[r4]     // Catch:{ all -> 0x0034 }
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0034 }
            long r5 = (long) r2     // Catch:{ all -> 0x0034 }
            long r7 = f2086     // Catch:{ all -> 0x0034 }
            long r5 = r5 * r7
            long r2 = r3 ^ r5
            int r2 = (int) r2     // Catch:{ all -> 0x0034 }
            char r2 = (char) r2     // Catch:{ all -> 0x0034 }
            r9[r1] = r2     // Catch:{ all -> 0x0034 }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r1     // Catch:{ all -> 0x0034 }
            goto L_0x0014
        L_0x0034:
            r9 = move-exception
            goto L_0x003f
        L_0x0036:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            int r2 = r2 - r10
            r1.<init>(r9, r10, r2)     // Catch:{ all -> 0x0034 }
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            return r1
        L_0x003f:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.gb.m3020(java.lang.String, int):java.lang.String");
    }
}
