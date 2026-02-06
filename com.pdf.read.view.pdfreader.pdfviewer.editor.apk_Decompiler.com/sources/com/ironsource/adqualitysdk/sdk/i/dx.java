package com.ironsource.adqualitysdk.sdk.i;

public final class dx extends ee {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f1838 = {16, ' ', '.'};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1839 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1840 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private el f1841;

    /* renamed from: ｋ  reason: contains not printable characters */
    private ee f1842;

    public dx(el elVar, ee eeVar, dm dmVar) {
        super(dmVar);
        this.f1841 = elVar;
        this.f1842 = eeVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003c, code lost:
        if (r5.f1841 != null) goto L_0x003e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = f1839
            int r1 = r0 + 115
            int r1 = r1 % 128
            f1840 = r1
            r1 = 1
            r2 = 0
            if (r4 != r5) goto L_0x0018
            int r0 = r0 + 43
            int r5 = r0 % 128
            f1840 = r5
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0017
            return r2
        L_0x0017:
            return r1
        L_0x0018:
            if (r5 == 0) goto L_0x0057
            java.lang.Class r0 = r5.getClass()
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.dx> r3 = com.ironsource.adqualitysdk.sdk.i.dx.class
            if (r3 == r0) goto L_0x0023
            goto L_0x0057
        L_0x0023:
            com.ironsource.adqualitysdk.sdk.i.dx r5 = (com.ironsource.adqualitysdk.sdk.i.dx) r5
            com.ironsource.adqualitysdk.sdk.i.el r0 = r4.f1841
            if (r0 == 0) goto L_0x003a
            com.ironsource.adqualitysdk.sdk.i.el r3 = r5.f1841
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x003f
            int r5 = f1840
            int r5 = r5 + 77
            int r5 = r5 % 128
            f1839 = r5
            goto L_0x003e
        L_0x003a:
            com.ironsource.adqualitysdk.sdk.i.el r0 = r5.f1841
            if (r0 == 0) goto L_0x003f
        L_0x003e:
            return r2
        L_0x003f:
            com.ironsource.adqualitysdk.sdk.i.ee r0 = r4.f1842
            if (r0 == 0) goto L_0x0052
            int r1 = f1840
            int r1 = r1 + 29
            int r1 = r1 % 128
            f1839 = r1
            com.ironsource.adqualitysdk.sdk.i.ee r5 = r5.f1842
            boolean r5 = r0.equals(r5)
            return r5
        L_0x0052:
            com.ironsource.adqualitysdk.sdk.i.ee r5 = r5.f1842
            if (r5 != 0) goto L_0x0057
            return r1
        L_0x0057:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dx.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        el elVar = this.f1841;
        int i = 0;
        int hashCode = (elVar != null ? elVar.hashCode() : 0) * 31;
        ee eeVar = this.f1842;
        if (eeVar != null) {
            int i2 = f1839 + 43;
            f1840 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 58 / 0;
                i = eeVar.hashCode();
            } else {
                i = eeVar.hashCode();
            }
        } else {
            f1839 = (f1840 + 11) % 128;
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1841);
        sb.append(m2848(true, new int[]{0, 3, 0, 1}, "\u0000\u0000\u0001").intern());
        sb.append(this.f1842);
        String obj = sb.toString();
        int i = f1839 + 37;
        f1840 = i % 128;
        if (i % 2 != 0) {
            return obj;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2849(dr drVar, cp cpVar) {
        f1839 = (f1840 + 35) % 128;
        du r4 = this.f1842.m2890(drVar, cpVar);
        drVar.m2772(this.f1841.m2912(), r4.m2839());
        f1839 = (f1840 + 113) % 128;
        return r4;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final el m2850() {
        int i = f1840 + 15;
        f1839 = i % 128;
        if (i % 2 == 0) {
            return this.f1841;
        }
        int i2 = 41 / 0;
        return this.f1841;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2848(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f1838     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dx.m2848(boolean, int[], java.lang.String):java.lang.String");
    }
}
