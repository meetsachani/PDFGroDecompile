package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.widget.ExpandableListView;
import oOOO0O0O.o0OO0Ooo.cWbN6pumKk;

public final class gm extends gi {

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2138 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char f2139 = '樲';

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f2140 = '๿';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2141 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f2142 = '泔';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char f2143 = '꿐';

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m3081() {
        int i = f2141 + 85;
        f2138 = i % 128;
        String intern = (i % 2 == 0 ? m3080("ѱ願Ⱘᇜ꽧袇≂렩麇拤亍➸♉槀㤋錹䬿ၳ䁫", 90 / ExpandableListView.getPackedPositionGroup(1)) : m3080("ѱ願Ⱘᇜ꽧袇≂렩麇拤亍➸♉槀㤋錹䬿ၳ䁫", ExpandableListView.getPackedPositionGroup(0) + 23)).intern();
        int i2 = f2138 + 69;
        f2141 = i2 % 128;
        if (i2 % 2 == 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m3082() {
        int i = f2141 + 1;
        f2138 = i % 128;
        return m3080("ᇜ亍➸", i % 2 == 0 ? 28 % Color.red(1) : Color.red(0) + 6).intern();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Class m3083() {
        int i = f2141 + 85;
        f2138 = i % 128;
        if (i % 2 != 0) {
            return cWbN6pumKk.class;
        }
        int i2 = 60 / 0;
        return cWbN6pumKk.class;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final bg m3084() {
        bp bpVar = new bp(m3082());
        f2141 = (f2138 + 63) % 128;
        return bpVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3080(java.lang.String r12, int r13) {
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
            char r11 = f2140     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f2142     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f2143     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f2139     // Catch:{ all -> 0x005b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.gm.m3080(java.lang.String, int):java.lang.String");
    }
}
