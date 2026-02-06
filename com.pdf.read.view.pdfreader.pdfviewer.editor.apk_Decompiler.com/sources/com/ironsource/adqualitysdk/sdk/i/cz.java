package com.ironsource.adqualitysdk.sdk.i;

import java.util.ArrayList;
import java.util.List;

public class cz {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f1603 = 1;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1604;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char[] f1605 = {16, '1', 'R', 'g', 'n', 'n', 'q', 'J', 'A', 'b', 'j', 's', 227, 232, 148, 148};

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static <T> boolean m2561(List<Object> list, int i, Class<T> cls) {
        f1603 = (f1604 + 31) % 128;
        Object obj = list.get(i);
        if (obj == null) {
            return true;
        }
        int i2 = f1604 + 109;
        f1603 = i2 % 128;
        int i3 = i2 % 2;
        Class<?> cls2 = obj.getClass();
        if (i3 != 0) {
            return cls.isAssignableFrom(cls2);
        }
        cls.isAssignableFrom(cls2);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static <T> T m2562(List<Object> list, int i, Class<T> cls) {
        f1603 = (f1604 + 39) % 128;
        T t = list.get(i);
        if (t != null) {
            f1604 = (f1603 + 37) % 128;
            if (!cls.isAssignableFrom(t.getClass())) {
                StringBuilder sb = new StringBuilder();
                sb.append(m2560(false, new int[]{0, 12, 0, 1}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001").intern());
                sb.append(t.getClass().getName());
                sb.append(m2560(true, new int[]{12, 4, 116, 3}, (String) null).intern());
                sb.append(cls.getName());
                throw new ClassCastException(sb.toString());
            }
        }
        int i2 = f1604 + 59;
        f1603 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 24 / 0;
        }
        return t;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2560(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f1605     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cz.m2560(boolean, int[], java.lang.String):java.lang.String");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static List<Object> m2563(List<Object> list, int i) {
        List<Object> list2;
        ArrayList arrayList = new ArrayList();
        if (list.size() <= i) {
            return arrayList;
        }
        int i2 = f1604 + 75;
        f1603 = i2 % 128;
        Class cls = List.class;
        if (i2 % 2 == 0) {
            int i3 = 39 / 0;
            if (!m2561(list, i, cls)) {
                return arrayList;
            }
        } else if (!m2561(list, i, cls)) {
            return arrayList;
        }
        int i4 = f1603 + 81;
        f1604 = i4 % 128;
        if (i4 % 2 != 0) {
            list2 = (List) m2562(list, i, cls);
            int i5 = 67 / 0;
        } else {
            list2 = (List) m2562(list, i, cls);
        }
        return list2;
    }
}
