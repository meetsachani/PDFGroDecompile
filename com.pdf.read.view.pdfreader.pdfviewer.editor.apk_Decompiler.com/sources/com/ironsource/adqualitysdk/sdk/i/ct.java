package com.ironsource.adqualitysdk.sdk.i;

import java.util.List;

public final class ct extends cz {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1488 = 0;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f1489 = 1;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long f1490 = 7942923157040349202L;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2479(java.lang.String r6, int r7) {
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
            long r4 = f1490     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ct.m2479(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final Object m2480(cp cpVar, List<Object> list) {
        f1489 = (f1488 + 29) % 128;
        m2482(cpVar, list);
        f1489 = (f1488 + 33) % 128;
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004c, code lost:
        if (r11.size() > 3) goto L_0x004e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006e  */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m2481(com.ironsource.adqualitysdk.sdk.i.cp r10, java.util.List<java.lang.Object> r11) {
        /*
            r9 = this;
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.cp> r0 = com.ironsource.adqualitysdk.sdk.i.cp.class
            java.lang.Class<java.util.List> r1 = java.util.List.class
            r2 = 0
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r2, r1)
            java.util.List r1 = (java.util.List) r1
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.dt> r3 = com.ironsource.adqualitysdk.sdk.i.dt.class
            r4 = 1
            java.lang.Object r3 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r4, r3)     // Catch:{ Exception -> 0x0040 }
            com.ironsource.adqualitysdk.sdk.i.dt r3 = (com.ironsource.adqualitysdk.sdk.i.dt) r3     // Catch:{ Exception -> 0x0040 }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x0040 }
            r5.<init>()     // Catch:{ Exception -> 0x0040 }
            int r6 = r11.size()     // Catch:{ Exception -> 0x0040 }
            r7 = 2
            if (r6 <= r7) goto L_0x0061
            boolean r6 = com.ironsource.adqualitysdk.sdk.i.cz.m2561((java.util.List<java.lang.Object>) r11, (int) r7, r0)     // Catch:{ Exception -> 0x0040 }
            if (r6 == 0) goto L_0x005d
            int r6 = f1489
            int r6 = r6 + 125
            int r8 = r6 % 128
            f1488 = r8
            int r6 = r6 % r7
            r8 = 3
            if (r6 == 0) goto L_0x0042
            r6 = 5
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r6, r0)     // Catch:{ Exception -> 0x0040 }
            com.ironsource.adqualitysdk.sdk.i.cp r0 = (com.ironsource.adqualitysdk.sdk.i.cp) r0     // Catch:{ Exception -> 0x0040 }
            int r6 = r11.size()     // Catch:{ Exception -> 0x0040 }
            if (r6 <= r7) goto L_0x0062
            goto L_0x004e
        L_0x0040:
            r11 = move-exception
            goto L_0x009b
        L_0x0042:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r7, r0)     // Catch:{ Exception -> 0x0040 }
            com.ironsource.adqualitysdk.sdk.i.cp r0 = (com.ironsource.adqualitysdk.sdk.i.cp) r0     // Catch:{ Exception -> 0x0040 }
            int r6 = r11.size()     // Catch:{ Exception -> 0x0040 }
            if (r6 <= r8) goto L_0x0062
        L_0x004e:
            int r5 = f1489
            int r5 = r5 + 37
            int r6 = r5 % 128
            f1488 = r6
            int r5 = r5 % r7
            java.util.List r11 = com.ironsource.adqualitysdk.sdk.i.cz.m2563(r11, r8)     // Catch:{ Exception -> 0x0040 }
            r5 = r11
            goto L_0x0062
        L_0x005d:
            java.util.List r5 = com.ironsource.adqualitysdk.sdk.i.cz.m2563(r11, r7)     // Catch:{ Exception -> 0x0040 }
        L_0x0061:
            r0 = r10
        L_0x0062:
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ Exception -> 0x0040 }
            r11.<init>()     // Catch:{ Exception -> 0x0040 }
            r6 = r2
        L_0x0068:
            int r7 = r1.size()     // Catch:{ Exception -> 0x0040 }
            if (r6 >= r7) goto L_0x009a
            int r7 = f1488
            int r7 = r7 + 93
            int r7 = r7 % 128
            f1489 = r7
            java.lang.Object r7 = r1.get(r6)     // Catch:{ Exception -> 0x0040 }
            r5.add(r2, r7)     // Catch:{ Exception -> 0x0040 }
            com.ironsource.adqualitysdk.sdk.i.dr r7 = r0.m2289()     // Catch:{ Exception -> 0x0040 }
            com.ironsource.adqualitysdk.sdk.i.du r7 = r3.m2832(r7, r0, r5)     // Catch:{ Exception -> 0x0040 }
            boolean r7 = r7.m2843()     // Catch:{ Exception -> 0x0040 }
            r7 = r7 ^ r4
            if (r7 == 0) goto L_0x008d
            goto L_0x0094
        L_0x008d:
            java.lang.Object r7 = r1.get(r6)     // Catch:{ Exception -> 0x0040 }
            r11.add(r7)     // Catch:{ Exception -> 0x0040 }
        L_0x0094:
            r5.remove(r2)     // Catch:{ Exception -> 0x0040 }
            int r6 = r6 + 1
            goto L_0x0068
        L_0x009a:
            return r11
        L_0x009b:
            java.lang.String r10 = r10.m2291()
            int r0 = android.os.Process.myPid()
            int r0 = r0 >> 22
            int r0 = 29851 - r0
            java.lang.String r2 = "䁗㓻꥖ᶬ鈌ܵ﯂灚夏칵䋕㜱꯭‎镮ৎ︭犑尮탊䔮㧟껶⍘韟ి"
            java.lang.String r0 = m2479(r2, r0)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.cq.m2437(r10, r0, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ct.m2481(com.ironsource.adqualitysdk.sdk.i.cp, java.util.List):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003a, code lost:
        if ((true ^ com.ironsource.adqualitysdk.sdk.i.cz.m2561(r11, 2, r7)) != false) goto L_0x003c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005e  */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m2482(com.ironsource.adqualitysdk.sdk.i.cp r10, java.util.List<java.lang.Object> r11) {
        /*
            r9 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            r1 = 0
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r1, r0)
            java.util.List r0 = (java.util.List) r0
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.dt> r2 = com.ironsource.adqualitysdk.sdk.i.dt.class
            r3 = 1
            java.lang.Object r2 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r3, r2)     // Catch:{ Exception -> 0x0033 }
            com.ironsource.adqualitysdk.sdk.i.dt r2 = (com.ironsource.adqualitysdk.sdk.i.dt) r2     // Catch:{ Exception -> 0x0033 }
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ Exception -> 0x0033 }
            r4.<init>()     // Catch:{ Exception -> 0x0033 }
            int r5 = r11.size()     // Catch:{ Exception -> 0x0033 }
            r6 = 2
            if (r5 <= r6) goto L_0x0040
            int r5 = f1488
            int r5 = r5 + 23
            int r7 = r5 % 128
            f1489 = r7
            int r5 = r5 % r6
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.cp> r7 = com.ironsource.adqualitysdk.sdk.i.cp.class
            r8 = 3
            if (r5 != 0) goto L_0x0035
            boolean r3 = com.ironsource.adqualitysdk.sdk.i.cz.m2561((java.util.List<java.lang.Object>) r11, (int) r8, r7)     // Catch:{ Exception -> 0x0033 }
            if (r3 == 0) goto L_0x003c
            goto L_0x0042
        L_0x0033:
            r11 = move-exception
            goto L_0x0083
        L_0x0035:
            boolean r5 = com.ironsource.adqualitysdk.sdk.i.cz.m2561((java.util.List<java.lang.Object>) r11, (int) r6, r7)     // Catch:{ Exception -> 0x0033 }
            r3 = r3 ^ r5
            if (r3 == 0) goto L_0x0042
        L_0x003c:
            java.util.List r4 = com.ironsource.adqualitysdk.sdk.i.cz.m2563(r11, r6)     // Catch:{ Exception -> 0x0033 }
        L_0x0040:
            r3 = r10
            goto L_0x0052
        L_0x0042:
            java.lang.Object r3 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r6, r7)     // Catch:{ Exception -> 0x0033 }
            com.ironsource.adqualitysdk.sdk.i.cp r3 = (com.ironsource.adqualitysdk.sdk.i.cp) r3     // Catch:{ Exception -> 0x0033 }
            int r5 = r11.size()     // Catch:{ Exception -> 0x0033 }
            if (r5 <= r8) goto L_0x0052
            java.util.List r4 = com.ironsource.adqualitysdk.sdk.i.cz.m2563(r11, r8)     // Catch:{ Exception -> 0x0033 }
        L_0x0052:
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ Exception -> 0x0033 }
            r11.<init>()     // Catch:{ Exception -> 0x0033 }
            r5 = r1
        L_0x0058:
            int r6 = r0.size()     // Catch:{ Exception -> 0x0033 }
            if (r5 >= r6) goto L_0x0082
            int r6 = f1489
            int r6 = r6 + 11
            int r6 = r6 % 128
            f1488 = r6
            java.lang.Object r6 = r0.get(r5)     // Catch:{ Exception -> 0x0033 }
            r4.add(r1, r6)     // Catch:{ Exception -> 0x0033 }
            com.ironsource.adqualitysdk.sdk.i.dr r6 = r3.m2289()     // Catch:{ Exception -> 0x0033 }
            com.ironsource.adqualitysdk.sdk.i.du r6 = r2.m2832(r6, r3, r4)     // Catch:{ Exception -> 0x0033 }
            java.lang.Object r6 = r6.m2839()     // Catch:{ Exception -> 0x0033 }
            r11.add(r6)     // Catch:{ Exception -> 0x0033 }
            r4.remove(r1)     // Catch:{ Exception -> 0x0033 }
            int r5 = r5 + 1
            goto L_0x0058
        L_0x0082:
            return r11
        L_0x0083:
            java.lang.String r10 = r10.m2291()
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r1, r1)
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 65146(0xfe7a, float:9.1289E-41)
            int r2 = r2 - r1
            java.lang.String r1 = "䁗븛벖묌릌롕뚂딺뎤눯낵꼵궱갍꫅ꥆ꟒ꘖꓒꍜꇼꁀ黡鵼鯲騱頃隅镆鎑鈑還輆"
            java.lang.String r1 = m2479(r1, r2)
            java.lang.String r1 = r1.intern()
            com.ironsource.adqualitysdk.sdk.i.cq.m2437(r10, r1, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ct.m2482(com.ironsource.adqualitysdk.sdk.i.cp, java.util.List):java.lang.Object");
    }
}
