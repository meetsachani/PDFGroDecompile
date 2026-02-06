package com.ironsource.adqualitysdk.sdk.i;

import android.os.SystemClock;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class ep extends eo {

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1939 = 1;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1940 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f1941 = 1647880768321327986L;

    public ep(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2921(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f1941     // Catch:{ all -> 0x0034 }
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
            long r7 = f1941     // Catch:{ all -> 0x0034 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ep.m2921(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m2922() {
        f1940 = (f1939 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        String intern = m2921("ꈍꈳ읔曞脘", (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) - 1).intern();
        f1939 = (f1940 + 45) % 128;
        return intern;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final boolean m2923(int i) {
        int i2 = f1940;
        int i3 = i2 + 53;
        f1939 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        } else if (i <= 0) {
            return false;
        } else {
            f1939 = (i2 + 101) % 128;
            return true;
        }
    }
}
