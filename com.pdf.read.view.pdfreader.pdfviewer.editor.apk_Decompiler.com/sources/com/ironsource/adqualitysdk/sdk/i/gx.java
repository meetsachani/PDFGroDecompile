package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.qq.e.comm.managers.GDTAdSdk;

public final class gx extends gi {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2191 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f2192 = 5719860758020762456L;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2193;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3146() {
        int i = f2191 + 49;
        f2193 = i % 128;
        return m3145("⬻Ǻ纯ꬑ耝ﴨ⮸¦紞ꨎ蜵ﷺ⪩ܟ簃ꤺ蟦ﲤ⥕؊献ꧺ蛨⠤ԉ珋ꢣ蕧⼵", i % 2 != 0 ? TextUtils.lastIndexOf("", '8') + 11395 : 10956 - TextUtils.lastIndexOf("", '0')).intern();
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3147() {
        f2191 = (f2193 + 117) % 128;
        String intern = m3145("⬬洮꜐車㍱畩轞", (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 17938).intern();
        f2193 = (f2191 + 7) % 128;
        return intern;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3148() {
        int i = f2193 + 41;
        f2191 = i % 128;
        if (i % 2 != 0) {
            return GDTAdSdk.class;
        }
        int i2 = 37 / 0;
        return GDTAdSdk.class;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3149() {
        cg cgVar = new cg(m3147());
        int i = f2191 + 89;
        f2193 = i % 128;
        if (i % 2 == 0) {
            return cgVar;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3145(java.lang.String r6, int r7) {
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
            long r4 = f2192     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.gx.m3145(java.lang.String, int):java.lang.String");
    }
}
