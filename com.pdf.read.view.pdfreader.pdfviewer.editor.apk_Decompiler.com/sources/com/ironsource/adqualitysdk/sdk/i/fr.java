package com.ironsource.adqualitysdk.sdk.i;

public final class fr extends fq {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2033 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2034;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f2035 = {'i', 215, 221, 182, 145, 'w', 225, 20, '$'};

    /* renamed from: ﻐ  reason: contains not printable characters */
    private ee f2036;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private fq f2037;

    /* renamed from: ｋ  reason: contains not printable characters */
    private ee f2038;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private ee f2039;

    public fr(ee eeVar, ee eeVar2, ee eeVar3, fq fqVar) {
        this.f2036 = eeVar;
        this.f2038 = eeVar2;
        this.f2039 = eeVar3;
        this.f2037 = fqVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static du m2983(ee eeVar, dr drVar, cp cpVar) {
        int i = f2033 + 79;
        f2034 = i % 128;
        if (i % 2 != 0) {
            throw null;
        } else if (eeVar != null) {
            return eeVar.m2890(drVar, cpVar);
        } else {
            du duVar = new du((Object) null);
            f2034 = (f2033 + 73) % 128;
            return duVar;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2984(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f2035     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.fr.m2984(boolean, int[], java.lang.String):java.lang.String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            f2033 = (f2034 + 3) % 128;
            if (fr.class == obj.getClass()) {
                fr frVar = (fr) obj;
                ee eeVar = this.f2036;
                if (eeVar == null ? frVar.f2036 != null : !eeVar.equals(frVar.f2036)) {
                    return false;
                }
                ee eeVar2 = this.f2038;
                if (eeVar2 == null ? frVar.f2038 != null : !eeVar2.equals(frVar.f2038)) {
                    return false;
                }
                ee eeVar3 = this.f2039;
                if (eeVar3 == null ? frVar.f2039 != null : !eeVar3.equals(frVar.f2039)) {
                    return false;
                }
                fq fqVar = this.f2037;
                if (fqVar != null) {
                    f2034 = (f2033 + 67) % 128;
                    return fqVar.equals(frVar.f2037);
                } else if (frVar.f2037 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        ee eeVar = this.f2036;
        int i3 = 0;
        if (eeVar != null) {
            f2033 = (f2034 + 13) % 128;
            i = eeVar.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        ee eeVar2 = this.f2038;
        if (eeVar2 != null) {
            i2 = eeVar2.hashCode();
        } else {
            f2034 = (f2033 + 17) % 128;
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        ee eeVar3 = this.f2039;
        int hashCode = (i5 + (eeVar3 != null ? eeVar3.hashCode() : 0)) * 31;
        fq fqVar = this.f2037;
        if (fqVar != null) {
            f2034 = (f2033 + 91) % 128;
            i3 = fqVar.hashCode();
        }
        return hashCode + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m2984(false, new int[]{0, 5, 109, 0}, "\u0001\u0001\u0001\u0000\u0000").intern());
        ee eeVar = this.f2036;
        if (eeVar != null) {
            sb.append(eeVar);
            f2034 = (f2033 + 67) % 128;
        }
        sb.append(m2984(false, new int[]{5, 2, 180, 0}, "\u0001\u0001").intern());
        sb.append(this.f2038);
        sb.append(m2984(false, new int[]{5, 2, 180, 0}, "\u0001\u0001").intern());
        ee eeVar2 = this.f2039;
        if (eeVar2 != null) {
            f2033 = (f2034 + 63) % 128;
            sb.append(eeVar2);
        }
        sb.append(m2984(false, new int[]{7, 2, 0, 2}, "\u0001\u0001").intern());
        sb.append(this.f2037);
        return sb.toString();
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2985(dr drVar, cp cpVar) {
        m2983(this.f2036, drVar, cpVar);
        while (this.f2038.m2890(drVar, cpVar).m2843()) {
            du r0 = this.f2037.m2982(drVar, cpVar);
            if (r0.m2840()) {
                break;
            }
            int i = f2034 + 45;
            f2033 = i % 128;
            if (i % 2 == 0) {
                r0.m2842();
                throw null;
            } else if (r0.m2842()) {
                return r0;
            } else {
                m2983(this.f2039, drVar, cpVar);
                f2034 = (f2033 + 95) % 128;
            }
        }
        return new du((Object) null);
    }
}
