package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class eu extends en {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static long f1953 = 5534326972105450709L;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1954 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1955 = 1;

    public eu(ee eeVar, ee eeVar2, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2936(java.lang.String r6, int r7) {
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
            long r4 = f1953     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.eu.m2936(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m2937() {
        int i = f1955 + 35;
        f1954 = i % 128;
        return m2936("擸", i % 2 != 0 ? 24862 << TextUtils.indexOf("", "") : TextUtils.indexOf("", "") + 6637).intern();
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final Number m2938(Number number, Number number2) {
        int i = (f1954 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        f1955 = i;
        if (!(number instanceof Double)) {
            f1954 = (i + 97) % 128;
            if (!(number2 instanceof Double)) {
                if (!(number instanceof Long)) {
                    int i2 = i + 77;
                    f1954 = i2 % 128;
                    if (i2 % 2 != 0) {
                        boolean z = number2 instanceof Long;
                        throw null;
                    } else if (!(number2 instanceof Long)) {
                        Integer valueOf = Integer.valueOf(number.intValue() - number2.intValue());
                        int i3 = f1955 + 75;
                        f1954 = i3 % 128;
                        if (i3 % 2 == 0) {
                            return valueOf;
                        }
                        throw null;
                    }
                }
                return Long.valueOf(number.longValue() - number2.longValue());
            }
        }
        return Double.valueOf(number.doubleValue() - number2.doubleValue());
    }
}
