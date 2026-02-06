package com.ironsource.adqualitysdk.sdk.i;

import android.widget.ExpandableListView;

public final class fn extends ee {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2013 = ((f2014 + 105) % 128);

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f2014 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f2015;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static fn f2016 = new fn();

    static {
        m2974();
    }

    public fn() {
        super(dm.m2736("", -1));
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m2974() {
        f2015 = 2426085221878215170L;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static synchronized fn m2975() {
        synchronized (fn.class) {
            int i = f2013;
            fn fnVar = f2016;
            int i2 = i + 43;
            f2014 = i2 % 128;
            if (i2 % 2 != 0) {
                return fnVar;
            }
            int i3 = 10 / 0;
            return fnVar;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2976(java.lang.String r6, int r7) {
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
            long r4 = f2015     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fn.m2976(java.lang.String, int):java.lang.String");
    }

    public final String toString() {
        f2013 = (f2014 + 37) % 128;
        String intern = m2976("㉬?貉", ExpandableListView.getPackedPositionGroup(0) + 59981).intern();
        int i = f2014 + 5;
        f2013 = i % 128;
        if (i % 2 == 0) {
            return intern;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2977(dr drVar, cp cpVar) {
        du duVar = new du((Object) null);
        f2013 = (f2014 + 41) % 128;
        return duVar;
    }
}
