package com.ironsource.adqualitysdk.sdk.i;

import com.ironsource.adqualitysdk.sdk.i.cm;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

public final class df extends cz {
    /* renamed from: ﻐ  reason: contains not printable characters */
    public static cm.a m2593(List<Object> list) {
        return new cm.a((List) cz.m2562(list, 0, List.class), ((Integer) cz.m2562(list, 1, Integer.class)).intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: java.lang.Class<java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: java.lang.Class} */
    /* JADX WARNING: type inference failed for: r7v4 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object m2594(java.util.List<java.lang.Object> r11) {
        /*
            int r0 = r11.size()
            java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.hp> r2 = com.ironsource.adqualitysdk.sdk.i.hp.class
            r3 = 2
            r4 = 1
            java.lang.Class<java.lang.Object> r5 = java.lang.Object.class
            r6 = 0
            r7 = 0
            if (r0 == r3) goto L_0x007d
            r8 = 3
            if (r0 == r8) goto L_0x0036
            r9 = 4
            if (r0 == r9) goto L_0x001b
            r11 = r7
            r0 = r11
            r1 = r0
            goto L_0x00a4
        L_0x001b:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r6, r1)
            r7 = r0
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r4, r5)
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r3, r2)
            com.ironsource.adqualitysdk.sdk.i.hp r1 = (com.ironsource.adqualitysdk.sdk.i.hp) r1
            java.lang.Object r11 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r8, r5)
            r10 = r0
            r0 = r11
            r11 = r1
            r1 = r10
            goto L_0x00a4
        L_0x0036:
            java.lang.Object r0 = r11.get(r6)
            boolean r0 = r0 instanceof java.lang.Class
            if (r0 == 0) goto L_0x006a
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r6, r1)
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.Object r1 = r11.get(r4)
            boolean r1 = r1 instanceof com.ironsource.adqualitysdk.sdk.i.hp
            if (r1 == 0) goto L_0x005c
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.hp r1 = (com.ironsource.adqualitysdk.sdk.i.hp) r1
            java.lang.Object r11 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r3, r5)
        L_0x0056:
            r10 = r0
            r0 = r11
            r11 = r1
            r1 = r7
            r7 = r10
            goto L_0x00a4
        L_0x005c:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r4, r5)
            java.lang.Object r11 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r3, r2)
            com.ironsource.adqualitysdk.sdk.i.hp r11 = (com.ironsource.adqualitysdk.sdk.i.hp) r11
        L_0x0066:
            r10 = r7
            r7 = r0
            r0 = r10
            goto L_0x00a4
        L_0x006a:
            java.lang.Object r7 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r6, r5)
            java.lang.Class r0 = r7.getClass()
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.hp r1 = (com.ironsource.adqualitysdk.sdk.i.hp) r1
            java.lang.Object r11 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r3, r5)
            goto L_0x0056
        L_0x007d:
            java.lang.Object r0 = r11.get(r6)
            boolean r0 = r0 instanceof java.lang.Class
            if (r0 == 0) goto L_0x008d
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r6, r1)
            java.lang.Class r0 = (java.lang.Class) r0
            r1 = r7
            goto L_0x009d
        L_0x008d:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r6, r5)
            if (r0 == 0) goto L_0x009b
            java.lang.Class r1 = r0.getClass()
            r10 = r1
            r1 = r0
            r0 = r10
            goto L_0x009d
        L_0x009b:
            r1 = r0
            r0 = r7
        L_0x009d:
            java.lang.Object r11 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r11, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.hp r11 = (com.ironsource.adqualitysdk.sdk.i.hp) r11
            goto L_0x0066
        L_0x00a4:
            com.ironsource.adqualitysdk.sdk.i.hr r2 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()
            r2.m3252()
            java.lang.Object r11 = com.ironsource.adqualitysdk.sdk.i.hw.m3318(r7, r1, r11, r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.df.m2594(java.util.List):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: java.lang.Class<java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v11, resolved type: java.lang.Class} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v12, resolved type: java.lang.Class} */
    /* JADX WARNING: type inference failed for: r7v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<java.lang.Object> m2595(java.util.List<java.lang.Object> r10) {
        /*
            int r0 = r10.size()
            java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
            r2 = 2
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.hp> r4 = com.ironsource.adqualitysdk.sdk.i.hp.class
            r5 = 1
            r6 = 0
            r7 = 0
            if (r0 == r2) goto L_0x0050
            r8 = 3
            if (r0 == r8) goto L_0x0016
            r10 = r7
            r0 = r10
            goto L_0x0072
        L_0x0016:
            java.lang.Object r0 = r10.get(r6)
            boolean r0 = r0 instanceof java.lang.Class
            if (r0 == 0) goto L_0x0041
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r10, r6, r1)
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.Object r1 = r10.get(r5)
            boolean r1 = r1 instanceof com.ironsource.adqualitysdk.sdk.i.hp
            if (r1 == 0) goto L_0x0036
            java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r10, r5, r4)
            com.ironsource.adqualitysdk.sdk.i.hp r10 = (com.ironsource.adqualitysdk.sdk.i.hp) r10
        L_0x0032:
            r9 = r7
            r7 = r0
            r0 = r9
            goto L_0x0072
        L_0x0036:
            java.lang.Object r7 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r10, r5, r3)
            java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r10, r2, r4)
            com.ironsource.adqualitysdk.sdk.i.hp r10 = (com.ironsource.adqualitysdk.sdk.i.hp) r10
            goto L_0x0032
        L_0x0041:
            java.lang.Object r7 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r10, r6, r3)
            java.lang.Class r0 = r7.getClass()
            java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r10, r5, r4)
            com.ironsource.adqualitysdk.sdk.i.hp r10 = (com.ironsource.adqualitysdk.sdk.i.hp) r10
            goto L_0x0032
        L_0x0050:
            java.lang.Object r0 = r10.get(r6)
            boolean r0 = r0 instanceof java.lang.Class
            if (r0 == 0) goto L_0x0062
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r10, r6, r1)
            java.lang.Class r0 = (java.lang.Class) r0
            r9 = r7
            r7 = r0
            r0 = r9
            goto L_0x006c
        L_0x0062:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r10, r6, r3)
            if (r0 == 0) goto L_0x006c
            java.lang.Class r7 = r0.getClass()
        L_0x006c:
            java.lang.Object r10 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r10, r5, r4)
            com.ironsource.adqualitysdk.sdk.i.hp r10 = (com.ironsource.adqualitysdk.sdk.i.hp) r10
        L_0x0072:
            com.ironsource.adqualitysdk.sdk.i.hr r1 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()
            r1.m3252()
            java.util.List r10 = com.ironsource.adqualitysdk.sdk.i.hw.m3311((java.lang.Class) r7, (java.lang.Object) r0, (com.ironsource.adqualitysdk.sdk.i.hp) r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.df.m2595(java.util.List):java.util.List");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final <T> ht<T> m2600(final dr drVar, final cp cpVar, List<Object> list) {
        Object r0 = cz.m2562(list, 0, Object.class);
        final cm cmVar = (cm) cz.m2562(list, 1, cm.class);
        final List<Object> r6 = cz.m2563(list, 2);
        if (cmVar == null) {
            return null;
        }
        return hr.m3249().m3252().m3324(r0, cmVar.m2201(new hy() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final boolean m2601(ht htVar) {
                return cm.this.m2200().m2232(htVar, drVar, cpVar, r6);
            }
        }));
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final List<Object> m2597(dr drVar, cp cpVar, List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (ht next : m2598(drVar, cpVar, list)) {
            if (next != null) {
                arrayList.add(next.m3267());
            }
        }
        return arrayList;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static String m2596(List<Object> list) {
        Class cls = String.class;
        if (list.get(0) instanceof Class) {
            return hr.m3249().m3252().m3323((Class) cz.m2562(list, 0, Class.class), (String) cz.m2562(list, 1, cls));
        }
        Object r0 = cz.m2562(list, 0, Object.class);
        if (list.get(1) instanceof List) {
            return hr.m3249().m3252().m3321(r0, new JSONArray((Collection) cz.m2562(list, 1, List.class)));
        } else if (list.get(1) instanceof JSONArray) {
            return hr.m3249().m3252().m3321(r0, (JSONArray) cz.m2562(list, 1, JSONArray.class));
        } else {
            return hr.m3249().m3252().m3326(r0, (String) cz.m2562(list, 1, cls));
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final Object m2599(dr drVar, cp cpVar, List<Object> list) {
        ht<T> r1 = m2600(drVar, cpVar, list);
        if (r1 != null) {
            return r1.m3267();
        }
        return null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final List<ht> m2598(final dr drVar, final cp cpVar, List<Object> list) {
        Object r0 = cz.m2562(list, 0, Object.class);
        final cm cmVar = (cm) cz.m2562(list, 1, cm.class);
        final List<Object> r6 = cz.m2563(list, 2);
        if (cmVar == null) {
            return null;
        }
        return hr.m3249().m3252().m3327(r0, cmVar.m2201(new hy() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final boolean m2602(ht htVar) {
                return cm.this.m2200().m2232(htVar, drVar, cpVar, r6);
            }
        }));
    }
}
