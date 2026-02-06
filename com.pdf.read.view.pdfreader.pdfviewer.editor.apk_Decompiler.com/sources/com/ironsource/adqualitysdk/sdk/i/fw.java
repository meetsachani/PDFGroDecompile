package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.text.AndroidCharacter;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class fw extends gi {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2061 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2062 = 1;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f2063 = 157260195039371603L;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m2995() {
        f2061 = (f2062 + 89) % 128;
        String intern = m2994("愰겯礼ৄ坶拾끎︸ම嬗暘둰쏔ᅁ彷檯렇쟡ᕰ⃛湃밵쮅᤟ⓨ牬臖쿼ᴴ⢐瘂薰퍺ỒⲺ稤覬휃い翈趽?㑆䏱酘?㠄䞜", 52627 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
        f2062 = (f2061 + 119) % 128;
        return intern;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m2996() {
        f2062 = (f2061 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        String intern = m2994("愲ᇰ肬㍵ꈧ勑얋瑇韍۱릨⡤?䯇", 28919 - AndroidCharacter.getMirror('0')).intern();
        f2061 = (f2062 + 59) % 128;
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m2997() {
        int i = f2062 + 41;
        f2061 = i % 128;
        if (i % 2 == 0) {
            return IronSourceAdQuality.class;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m2998() {
        bh bhVar = new bh(m2996());
        int i = f2061 + 53;
        f2062 = i % 128;
        if (i % 2 == 0) {
            int i2 = 95 / 0;
        }
        return bhVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2994(java.lang.String r6, int r7) {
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
            long r4 = f2063     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fw.m2994(java.lang.String, int):java.lang.String");
    }
}
