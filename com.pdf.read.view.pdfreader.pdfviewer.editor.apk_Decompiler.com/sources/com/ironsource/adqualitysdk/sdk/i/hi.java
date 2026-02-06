package com.ironsource.adqualitysdk.sdk.i;

public enum hi {
    f2254(-1),
    f2257(0),
    f2255(1),
    f2253(2),
    f2256(3),
    f2250(4),
    f2252(5),
    f2249(6),
    f2251(7);
    

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static int f2245 = 0;

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static int f2247 = 0;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static int f2248 = 1;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private final int f2258;

    static {
        f2248 = (f2247 + 15) % 128;
    }

    private hi(int i) {
        this.f2258 = i;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3194() {
        f2245 = 93;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3195(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
            monitor-enter(r0)
            char[] r1 = new char[r7]     // Catch:{ all -> 0x002f }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x0010:
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r3 >= r7) goto L_0x0031
            char r3 = r9[r3]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
            int r4 = r4 + r8
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            char r4 = r1[r3]     // Catch:{ all -> 0x002f }
            int r5 = f2245     // Catch:{ all -> 0x002f }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = r3 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r3     // Catch:{ all -> 0x002f }
            goto L_0x0010
        L_0x002f:
            r6 = move-exception
            goto L_0x0067
        L_0x0031:
            if (r6 <= 0) goto L_0x0048
            com.ironsource.adqualitysdk.sdk.i.b.f696 = r6     // Catch:{ all -> 0x002f }
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            java.lang.System.arraycopy(r1, r2, r6, r2, r7)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r2, r1, r9, r8)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r8, r1, r2, r9)     // Catch:{ all -> 0x002f }
        L_0x0048:
            if (r10 == 0) goto L_0x0060
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x004e:
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r8 >= r7) goto L_0x005f
            int r9 = r7 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x002f }
            r6[r8] = r9     // Catch:{ all -> 0x002f }
            int r8 = r8 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r8     // Catch:{ all -> 0x002f }
            goto L_0x004e
        L_0x005f:
            r1 = r6
        L_0x0060:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002f }
            r6.<init>(r1)     // Catch:{ all -> 0x002f }
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            return r6
        L_0x0067:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.hi.m3195(int, int, int, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final int m3196() {
        int i = f2247;
        int i2 = this.f2258;
        int i3 = i + 89;
        f2248 = i3 % 128;
        if (i3 % 2 != 0) {
            return i2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static hi m3193(int i) {
        int i2 = f2248;
        int i3 = (i2 + 5) % 128;
        f2247 = i3;
        switch (i) {
            case -1:
                return f2254;
            case 0:
                hi hiVar = f2257;
                f2247 = (i2 + 31) % 128;
                return hiVar;
            case 1:
                hi hiVar2 = f2255;
                int i4 = i3 + 87;
                f2248 = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 84 / 0;
                }
                return hiVar2;
            case 2:
                hi hiVar3 = f2253;
                int i6 = i3 + 9;
                f2248 = i6 % 128;
                if (i6 % 2 != 0) {
                    return hiVar3;
                }
                throw null;
            case 3:
                return f2256;
            case 4:
                return f2250;
            case 5:
                return f2252;
            case 6:
                return f2249;
            case 7:
                return f2251;
            default:
                return null;
        }
    }
}
