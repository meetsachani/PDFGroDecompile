package com.ironsource.adqualitysdk.sdk.i;

import java.util.List;

public final class db extends cz {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char[] f1613 = {'\"', '[', 'r', 'p', 'p', 'I', 'A', 'j', 'k', 'c', 'j', 'n', 'k', 'j', 'C', 'F', 'i', 'l', 'n', 'k', 'i', 'B', 'I', 's', 'q', 'n', 'g', 'a', 'g', 'h'};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1614 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f1615 = 1;

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final Object m2573(cp cpVar, List<Object> list, dr drVar) {
        int i = f1614 + 13;
        f1615 = i % 128;
        if (i % 2 == 0) {
            s.m4068(m2576(cpVar, list, drVar), m2572(list));
            int i2 = 53 / 0;
            return null;
        }
        s.m4068(m2576(cpVar, list, drVar), m2572(list));
        return null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final Object m2574(cp cpVar, List<Object> list, dr drVar) {
        f1615 = (f1614 + 17) % 128;
        s.m4074(m2576(cpVar, list, drVar));
        int i = f1614 + 11;
        f1615 = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final Object m2575(cp cpVar, List<Object> list, dr drVar) {
        int i = f1615 + 5;
        f1614 = i % 128;
        if (i % 2 != 0) {
            s.m4070(m2576(cpVar, list, drVar));
            int i2 = 58 / 0;
        } else {
            s.m4070(m2576(cpVar, list, drVar));
        }
        int i3 = f1615 + 59;
        f1614 = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final it m2576(final cp cpVar, List<Object> list, final dr drVar) {
        final List<Object> list2;
        Class cls = it.class;
        try {
            if (cz.m2561(list, 0, cls)) {
                it itVar = (it) cz.m2562(list, 0, cls);
                f1615 = (f1614 + 59) % 128;
                return itVar;
            }
            final dt dtVar = (dt) cz.m2562(list, 0, dt.class);
            if (list.size() > 2) {
                f1615 = (f1614 + 9) % 128;
                list2 = cz.m2563(list, 2);
            } else {
                list2 = cz.m2563(list, 1);
            }
            return new it() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m2580() {
                    list2.add(0, this);
                    dtVar.m2832(drVar, cpVar, list2);
                    list2.remove(0);
                }
            };
        } catch (Exception e) {
            cq.m2437(cpVar.m2291(), m2571(false, new int[]{0, 30, 0, 0}, "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001").intern(), e);
            return null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final Object m2577(cp cpVar, List<Object> list, dr drVar) {
        int i = f1615 + 59;
        f1614 = i % 128;
        if (i % 2 == 0) {
            s.m4065(m2576(cpVar, list, drVar));
            f1614 = (f1615 + 77) % 128;
            return null;
        }
        s.m4065(m2576(cpVar, list, drVar));
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final Object m2578(cp cpVar, List<Object> list, dr drVar) {
        f1615 = (f1614 + 81) % 128;
        s.m4066(m2576(cpVar, list, drVar), m2572(list));
        f1614 = (f1615 + 67) % 128;
        return null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final Object m2579(cp cpVar, List<Object> list, dr drVar) {
        int i = f1614 + 93;
        f1615 = i % 128;
        if (i % 2 != 0) {
            s.m4072(m2576(cpVar, list, drVar));
            int i2 = f1614 + 31;
            f1615 = i2 % 128;
            if (i2 % 2 != 0) {
                return null;
            }
            throw null;
        }
        s.m4072(m2576(cpVar, list, drVar));
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static long m2572(List<Object> list) {
        long j;
        int intValue;
        Class cls = Integer.class;
        if (list.size() > 1 && cz.m2561(list, 1, cls)) {
            intValue = ((Integer) cz.m2562(list, 1, cls)).intValue();
        } else if (list.size() > 2) {
            f1614 = (f1615 + 43) % 128;
            intValue = ((Integer) cz.m2562(list, 2, cls)).intValue();
        } else {
            j = 0;
            f1615 = (f1614 + 95) % 128;
            return j;
        }
        j = (long) intValue;
        f1615 = (f1614 + 95) % 128;
        return j;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2571(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f1613     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.db.m2571(boolean, int[], java.lang.String):java.lang.String");
    }
}
