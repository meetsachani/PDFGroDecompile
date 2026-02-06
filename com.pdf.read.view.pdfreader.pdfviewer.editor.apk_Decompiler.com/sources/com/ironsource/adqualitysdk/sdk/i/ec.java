package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONException;
import org.json.JSONObject;

public final class ec extends ee {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1882 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1883 = 1;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static char[] f1884 = {'A', 128, 128, 'Y', 'Y', '|', '|', 132, '~', '{', 'z', 'S', 'U', '~', 129, '~', 'W', '[', '{', 'v', 128, '}', 'R', 'B', 'k', 'o', 16, '&', 'i', 16, '-', '-', '!', 'z'};

    /* renamed from: ﻛ  reason: contains not printable characters */
    private Map<String, ee> f1885 = new HashMap();

    public ec(Map<String, ee> map, dm dmVar) {
        super(dmVar);
        for (String next : map.keySet()) {
            this.f1885.put(dw.m2847(next), map.get(next));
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
    private static java.lang.String m2879(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f1884     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ec.m2879(boolean, int[], java.lang.String):java.lang.String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            f1883 = (f1882 + 107) % 128;
            return true;
        }
        if (obj != null && ec.class == obj.getClass()) {
            Map<String, ee> map = this.f1885;
            Map<String, ee> map2 = ((ec) obj).f1885;
            if (map != null) {
                return map.equals(map2);
            }
            if (map2 == null) {
                int i = (f1882 + 85) % 128;
                f1883 = i;
                f1882 = (i + 7) % 128;
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (f1883 + 101) % 128;
        f1882 = i;
        Map<String, ee> map = this.f1885;
        if (map == null) {
            return 0;
        }
        f1883 = (i + 25) % 128;
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m2879(false, new int[]{25, 1, 100, 0}, "\u0001").intern());
        boolean z = true;
        for (String next : this.f1885.keySet()) {
            if (!z) {
                f1882 = (f1883 + 57) % 128;
                sb.append(m2879(false, new int[]{26, 2, 0, 1}, "\u0000\u0000").intern());
                f1883 = (f1882 + 69) % 128;
            }
            sb.append(m2879(true, new int[]{28, 1, 176, 0}, "\u0000").intern());
            sb.append(next);
            sb.append(m2879(true, new int[]{29, 4, 0, 4}, "\u0000\u0000\u0000\u0000").intern());
            sb.append(this.f1885.get(next));
            z = false;
        }
        return C5436HISPj7KHQ7.OooOOOo(sb, m2879(true, new int[]{33, 1, 119, 0}, "\u0000"));
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2880(dr drVar, cp cpVar) {
        JSONObject jSONObject = new JSONObject();
        Iterator<String> it2 = this.f1885.keySet().iterator();
        while (!(!it2.hasNext())) {
            f1883 = (f1882 + 11) % 128;
            String next = it2.next();
            try {
                jSONObject.put(next, this.f1885.get(next).m2890(drVar, cpVar).m2839());
            } catch (JSONException e) {
                String r3 = cpVar.m2291();
                StringBuilder sb = new StringBuilder();
                sb.append(m2879(false, new int[]{0, 25, 16, 23}, "\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001").intern());
                sb.append(m2889());
                cq.m2437(r3, sb.toString(), e);
            }
        }
        du duVar = new du(jSONObject);
        int i = f1882 + 49;
        f1883 = i % 128;
        if (i % 2 != 0) {
            return duVar;
        }
        throw null;
    }
}
