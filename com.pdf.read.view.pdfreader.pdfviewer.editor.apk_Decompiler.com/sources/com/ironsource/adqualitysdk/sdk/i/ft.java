package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class ft extends fq {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2046 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2047 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static boolean f2048 = true;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f2049 = 260;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f2050 = {378, 357, 374, 292, 304, 319};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static boolean f2051 = true;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private List<ee> f2052;

    public ft(List<ee> list) {
        this.f2052 = list;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2989(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r8 = r8.getBytes(r0)
        L_0x0008:
            byte[] r8 = (byte[]) r8
            if (r5 == 0) goto L_0x0010
            char[] r5 = r5.toCharArray()
        L_0x0010:
            char[] r5 = (char[]) r5
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
            monitor-enter(r0)
            char[] r1 = f2050     // Catch:{ all -> 0x0042 }
            int r2 = f2049     // Catch:{ all -> 0x0042 }
            boolean r3 = f2048     // Catch:{ all -> 0x0042 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r5 = r8.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0025:
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r6 >= r3) goto L_0x0044
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r6] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0025
        L_0x0042:
            r5 = move-exception
            goto L_0x00a5
        L_0x0044:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x004b:
            boolean r8 = f2051     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x007a
            int r6 = r5.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0056:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r6[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r6)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x007a:
            int r5 = r6.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0081:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x009e
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            r3 = r6[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0081
        L_0x009e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x00a5:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ft.m2989(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }

    public final String toString() {
        f2046 = (f2047 + 87) % 128;
        if (this.f2052 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(m2989((String) null, (int[]) null, 127 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "").intern());
            sb.append(TextUtils.join(m2989((String) null, (int[]) null, 127 - Color.blue(0), "").intern(), this.f2052));
            return C5436HISPj7KHQ7.OooOOOo(sb, m2989((String) null, (int[]) null, TextUtils.indexOf("", "", 0, 0) + 127, ""));
        }
        String intern = m2989((String) null, (int[]) null, 127 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), "").intern();
        int i = f2047 + 9;
        f2046 = i % 128;
        if (i % 2 == 0) {
            int i2 = 2 / 0;
        }
        return intern;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.ironsource.adqualitysdk.sdk.i.ee} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: com.ironsource.adqualitysdk.sdk.i.dx} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: com.ironsource.adqualitysdk.sdk.i.el} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.ironsource.adqualitysdk.sdk.i.du m2990(com.ironsource.adqualitysdk.sdk.i.dr r6, com.ironsource.adqualitysdk.sdk.i.cp r7) {
        /*
            r5 = this;
            int r0 = f2046
            int r0 = r0 + 101
            int r1 = r0 % 128
            f2047 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0017
            java.util.List<com.ironsource.adqualitysdk.sdk.i.ee> r0 = r5.f2052
            java.util.Iterator r0 = r0.iterator()
            r1 = 83
            int r1 = r1 / 0
            goto L_0x001d
        L_0x0017:
            java.util.List<com.ironsource.adqualitysdk.sdk.i.ee> r0 = r5.f2052
            java.util.Iterator r0 = r0.iterator()
        L_0x001d:
            boolean r1 = r0.hasNext()
            r2 = 1
            r1 = r1 ^ r2
            r3 = 0
            if (r1 == 0) goto L_0x002c
            com.ironsource.adqualitysdk.sdk.i.du r6 = new com.ironsource.adqualitysdk.sdk.i.du
            r6.<init>(r3)
            return r6
        L_0x002c:
            java.lang.Object r1 = r0.next()
            com.ironsource.adqualitysdk.sdk.i.ee r1 = (com.ironsource.adqualitysdk.sdk.i.ee) r1
            boolean r4 = r1 instanceof com.ironsource.adqualitysdk.sdk.i.el
            if (r4 == 0) goto L_0x0042
            r3 = r1
            com.ironsource.adqualitysdk.sdk.i.el r3 = (com.ironsource.adqualitysdk.sdk.i.el) r3
            int r2 = f2047
            int r2 = r2 + 91
            int r2 = r2 % 128
            f2046 = r2
            goto L_0x004e
        L_0x0042:
            boolean r4 = r1 instanceof com.ironsource.adqualitysdk.sdk.i.dx
            if (r4 == r2) goto L_0x0047
            goto L_0x004e
        L_0x0047:
            r2 = r1
            com.ironsource.adqualitysdk.sdk.i.dx r2 = (com.ironsource.adqualitysdk.sdk.i.dx) r2
            com.ironsource.adqualitysdk.sdk.i.el r3 = r2.m2850()
        L_0x004e:
            if (r3 == 0) goto L_0x0067
            int r2 = f2047
            int r2 = r2 + 43
            int r2 = r2 % 128
            f2046 = r2
            java.lang.String r2 = r3.m2912()
            java.lang.String[] r2 = new java.lang.String[]{r2}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r6.m2773(r2)
        L_0x0067:
            r1.m2888(r6, r7)
            goto L_0x001d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ft.m2990(com.ironsource.adqualitysdk.sdk.i.dr, com.ironsource.adqualitysdk.sdk.i.cp):com.ironsource.adqualitysdk.sdk.i.du");
    }
}
