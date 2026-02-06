package com.inmobi.media;

import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class U5 {

    /* renamed from: b  reason: collision with root package name */
    public static boolean f4427b;
    public final HashMap a = new HashMap();

    public static final boolean a(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
        return T5.a(jSONObject, jSONObject2);
    }

    public static final /* synthetic */ String b() {
        return "U5";
    }

    public static final void a(@NotNull Object obj, @NotNull Object obj2) {
        T5.b(obj, obj2);
    }

    public static final void b(boolean z) {
        f4427b = z;
    }

    @NotNull
    public final U5 a(@NotNull C6036ub ubVar, @NotNull C6022tb tbVar) {
        C8255OooO0o0.OooOOO0(ubVar, "key");
        C8255OooO0o0.OooOOO0(tbVar, "types");
        this.a.put(ubVar, tbVar);
        return this;
    }

    /* JADX WARNING: Removed duplicated region for block: B:121:0x0208 A[Catch:{ Exception -> 0x02b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0210 A[Catch:{ Exception -> 0x02b2 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject a(java.lang.Object r14, java.lang.Class r15) {
        /*
            r13 = this;
            r0 = 0
            java.lang.Class r1 = r15.getSuperclass()     // Catch:{ Exception -> 0x02b2 }
            if (r1 == 0) goto L_0x001b
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            boolean r1 = r2.equals(r1)     // Catch:{ Exception -> 0x02b2 }
            if (r1 != 0) goto L_0x001b
            java.lang.Class r1 = r15.getSuperclass()     // Catch:{ Exception -> 0x02b2 }
            r1.getClass()     // Catch:{ Exception -> 0x02b2 }
            org.json.JSONObject r1 = r13.a((java.lang.Object) r14, (java.lang.Class) r1)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x001c
        L_0x001b:
            r1 = r0
        L_0x001c:
            if (r1 != 0) goto L_0x0023
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ Exception -> 0x02b2 }
            r1.<init>()     // Catch:{ Exception -> 0x02b2 }
        L_0x0023:
            java.lang.reflect.Field[] r2 = r15.getDeclaredFields()     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r3 = "getDeclaredFields(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)     // Catch:{ Exception -> 0x02b2 }
            int r3 = r2.length     // Catch:{ Exception -> 0x02b2 }
            r4 = 0
        L_0x002e:
            if (r4 >= r3) goto L_0x02b1
            r5 = r2[r4]     // Catch:{ Exception -> 0x02b2 }
            r6 = 1
            r5.setAccessible(r6)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Object r6 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            if (r6 != 0) goto L_0x0041
            r5.getName()     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x0041:
            java.lang.Class r6 = r5.getType()     // Catch:{ Exception -> 0x02b2 }
            int r7 = r5.getModifiers()     // Catch:{ Exception -> 0x02b2 }
            boolean r7 = java.lang.reflect.Modifier.isStatic(r7)     // Catch:{ Exception -> 0x02b2 }
            if (r7 == 0) goto L_0x0051
            goto L_0x02ad
        L_0x0051:
            java.lang.Class<com.inmobi.media.H4> r7 = com.inmobi.media.H4.class
            boolean r7 = r5.isAnnotationPresent(r7)     // Catch:{ Exception -> 0x02b2 }
            if (r7 == 0) goto L_0x005b
            goto L_0x02ad
        L_0x005b:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)     // Catch:{ Exception -> 0x02b2 }
            int r7 = r15.getModifiers()     // Catch:{ Exception -> 0x02b2 }
            boolean r7 = java.lang.reflect.Modifier.isStatic(r7)     // Catch:{ Exception -> 0x02b2 }
            if (r7 != 0) goto L_0x0074
            java.lang.Class r7 = r15.getEnclosingClass()     // Catch:{ Exception -> 0x02b2 }
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r7 == 0) goto L_0x0074
            goto L_0x02ad
        L_0x0074:
            java.lang.String r7 = r5.getName()     // Catch:{ Exception -> 0x02b2 }
            java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x02b2 }
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r9 != 0) goto L_0x029b
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x029b
            java.lang.Class<java.lang.Integer> r8 = java.lang.Integer.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x0090
            goto L_0x029b
        L_0x0090:
            java.lang.Class r8 = java.lang.Boolean.TYPE     // Catch:{ Exception -> 0x02b2 }
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r9 != 0) goto L_0x0288
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x0288
            java.lang.Class<java.lang.Boolean> r8 = java.lang.Boolean.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x00a8
            goto L_0x0288
        L_0x00a8:
            java.lang.Class r8 = java.lang.Double.TYPE     // Catch:{ Exception -> 0x02b2 }
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r9 != 0) goto L_0x0275
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x0275
            java.lang.Class<java.lang.Double> r8 = java.lang.Double.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x00c0
            goto L_0x0275
        L_0x00c0:
            java.lang.Class r8 = java.lang.Float.TYPE     // Catch:{ Exception -> 0x02b2 }
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r9 != 0) goto L_0x0266
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x0266
            java.lang.Class<java.lang.Float> r8 = java.lang.Float.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x00d8
            goto L_0x0266
        L_0x00d8:
            java.lang.Class r8 = java.lang.Long.TYPE     // Catch:{ Exception -> 0x02b2 }
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r9 != 0) goto L_0x0253
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x0253
            java.lang.Class<java.lang.Long> r8 = java.lang.Long.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x00f0
            goto L_0x0253
        L_0x00f0:
            java.lang.Class r8 = java.lang.Byte.TYPE     // Catch:{ Exception -> 0x02b2 }
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r9 != 0) goto L_0x0244
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x0244
            java.lang.Class<java.lang.Byte> r8 = java.lang.Byte.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x0108
            goto L_0x0244
        L_0x0108:
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x023c
            java.lang.Class<org.json.JSONObject> r8 = org.json.JSONObject.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x023c
            java.lang.Class<org.json.JSONArray> r8 = org.json.JSONArray.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x0122
            goto L_0x023c
        L_0x0122:
            java.lang.Class r8 = java.lang.Short.TYPE     // Catch:{ Exception -> 0x02b2 }
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r9 != 0) goto L_0x022c
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x022c
            java.lang.Class<java.lang.Short> r8 = java.lang.Short.class
            boolean r8 = r8.equals(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x013a
            goto L_0x022c
        L_0x013a:
            java.lang.Class<java.util.Map> r8 = java.util.Map.class
            boolean r8 = r8.isAssignableFrom(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x01aa
            java.util.HashMap r6 = r13.a     // Catch:{ Exception -> 0x02b2 }
            com.inmobi.media.ub r8 = new com.inmobi.media.ub     // Catch:{ Exception -> 0x02b2 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ Exception -> 0x02b2 }
            r8.<init>(r7, r15)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Object r6 = r6.get(r8)     // Catch:{ Exception -> 0x02b2 }
            com.inmobi.media.tb r6 = (com.inmobi.media.C6022tb) r6     // Catch:{ Exception -> 0x02b2 }
            boolean r8 = r6 instanceof com.inmobi.media.Q6     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x02ad
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch:{ Exception -> 0x02b2 }
            r8.<init>()     // Catch:{ Exception -> 0x02b2 }
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            if (r5 == 0) goto L_0x01a5
            java.util.Map r5 = (java.util.Map) r5     // Catch:{ Exception -> 0x02b2 }
            com.inmobi.media.Q6 r6 = (com.inmobi.media.Q6) r6     // Catch:{ Exception -> 0x02b2 }
            java.util.Set r9 = r5.keySet()     // Catch:{ Exception -> 0x02b2 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ Exception -> 0x02b2 }
        L_0x016d:
            boolean r10 = r9.hasNext()     // Catch:{ Exception -> 0x02b2 }
            if (r10 == 0) goto L_0x01a5
            java.lang.Object r10 = r9.next()     // Catch:{ Exception -> 0x02b2 }
            r6.getClass()     // Catch:{ Exception -> 0x02b2 }
            java.lang.Object r11 = r5.get(r10)     // Catch:{ Exception -> 0x02b2 }
            if (r11 == 0) goto L_0x016d
            java.lang.Class r12 = r11.getClass()     // Catch:{ Exception -> 0x02b2 }
            boolean r12 = com.inmobi.media.T5.b(r12)     // Catch:{ Exception -> 0x02b2 }
            if (r12 != 0) goto L_0x019d
            java.lang.Class r12 = r11.getClass()     // Catch:{ Exception -> 0x02b2 }
            boolean r12 = com.inmobi.media.T5.a(r12)     // Catch:{ Exception -> 0x02b2 }
            if (r12 == 0) goto L_0x0195
            goto L_0x019d
        L_0x0195:
            java.lang.Class r12 = r11.getClass()     // Catch:{ Exception -> 0x02b2 }
            org.json.JSONObject r11 = r13.a((java.lang.Object) r11, (java.lang.Class) r12)     // Catch:{ Exception -> 0x02b2 }
        L_0x019d:
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x02b2 }
            r8.put(r10, r11)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x016d
        L_0x01a5:
            r1.put(r7, r8)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x01aa:
            java.lang.Class<java.util.List> r8 = java.util.List.class
            boolean r6 = r8.isAssignableFrom(r6)     // Catch:{ Exception -> 0x02b2 }
            if (r6 == 0) goto L_0x0219
            java.util.HashMap r6 = r13.a     // Catch:{ Exception -> 0x02b2 }
            com.inmobi.media.ub r8 = new com.inmobi.media.ub     // Catch:{ Exception -> 0x02b2 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ Exception -> 0x02b2 }
            r8.<init>(r7, r15)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Object r6 = r6.get(r8)     // Catch:{ Exception -> 0x02b2 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)     // Catch:{ Exception -> 0x02b2 }
            com.inmobi.media.tb r6 = (com.inmobi.media.C6022tb) r6     // Catch:{ Exception -> 0x02b2 }
            boolean r6 = r6 instanceof com.inmobi.media.C6045v6     // Catch:{ Exception -> 0x02b2 }
            if (r6 == 0) goto L_0x02ad
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch:{ Exception -> 0x02b2 }
            r6.<init>()     // Catch:{ Exception -> 0x02b2 }
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            if (r5 == 0) goto L_0x0214
            java.util.List r5 = (java.util.List) r5     // Catch:{ Exception -> 0x02b2 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ Exception -> 0x02b2 }
        L_0x01da:
            boolean r8 = r5.hasNext()     // Catch:{ Exception -> 0x02b2 }
            if (r8 == 0) goto L_0x0214
            java.lang.Object r8 = r5.next()     // Catch:{ Exception -> 0x02b2 }
            if (r8 != 0) goto L_0x01e7
            goto L_0x01da
        L_0x01e7:
            java.lang.Class r9 = r8.getClass()     // Catch:{ Exception -> 0x02b2 }
            boolean r9 = com.inmobi.media.T5.b(r9)     // Catch:{ Exception -> 0x02b2 }
            if (r9 != 0) goto L_0x0205
            java.lang.Class r9 = r8.getClass()     // Catch:{ Exception -> 0x02b2 }
            boolean r9 = com.inmobi.media.T5.a(r9)     // Catch:{ Exception -> 0x02b2 }
            if (r9 == 0) goto L_0x01fc
            goto L_0x0205
        L_0x01fc:
            java.lang.Class r9 = r8.getClass()     // Catch:{ Exception -> 0x02b2 }
            org.json.JSONObject r9 = r13.a((java.lang.Object) r8, (java.lang.Class) r9)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x0206
        L_0x0205:
            r9 = r8
        L_0x0206:
            if (r9 != 0) goto L_0x0210
            java.lang.Class r8 = r8.getClass()     // Catch:{ Exception -> 0x02b2 }
            r8.toString()     // Catch:{ Exception -> 0x02b2 }
            goto L_0x01da
        L_0x0210:
            r6.put(r9)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x01da
        L_0x0214:
            r1.put(r7, r6)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x0219:
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            if (r5 == 0) goto L_0x02ad
            java.lang.Class r6 = r5.getClass()     // Catch:{ Exception -> 0x02b2 }
            org.json.JSONObject r5 = r13.a((java.lang.Object) r5, (java.lang.Class) r6)     // Catch:{ Exception -> 0x02b2 }
            r1.put(r7, r5)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x022c:
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Short"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r6)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Short r5 = (java.lang.Short) r5     // Catch:{ Exception -> 0x02b2 }
            r1.put(r7, r5)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x023c:
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            r1.put(r7, r5)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x0244:
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Byte"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r6)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Byte r5 = (java.lang.Byte) r5     // Catch:{ Exception -> 0x02b2 }
            r1.put(r7, r5)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x0253:
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Long"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r6)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ Exception -> 0x02b2 }
            long r5 = r5.longValue()     // Catch:{ Exception -> 0x02b2 }
            r1.put(r7, r5)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x0266:
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Float"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r6)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Float r5 = (java.lang.Float) r5     // Catch:{ Exception -> 0x02b2 }
            r1.put(r7, r5)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x0275:
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Double"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r6)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Double r5 = (java.lang.Double) r5     // Catch:{ Exception -> 0x02b2 }
            double r5 = r5.doubleValue()     // Catch:{ Exception -> 0x02b2 }
            r1.put(r7, r5)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x0288:
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Boolean"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r6)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x02b2 }
            boolean r5 = r5.booleanValue()     // Catch:{ Exception -> 0x02b2 }
            r1.put(r7, r5)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02ad
        L_0x029b:
            java.lang.Object r5 = r5.get(r14)     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Int"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r6)     // Catch:{ Exception -> 0x02b2 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ Exception -> 0x02b2 }
            int r5 = r5.intValue()     // Catch:{ Exception -> 0x02b2 }
            r1.put(r7, r5)     // Catch:{ Exception -> 0x02b2 }
        L_0x02ad:
            int r4 = r4 + 1
            goto L_0x002e
        L_0x02b1:
            r0 = r1
        L_0x02b2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.U5.a(java.lang.Object, java.lang.Class):org.json.JSONObject");
    }

    @Nullable
    public final JSONObject a(@NotNull Object obj) {
        C8255OooO0o0.OooOOO0(obj, "obj");
        return a(obj, (Class) obj.getClass());
    }

    @Nullable
    public final Object a(@NotNull JSONObject jSONObject, @NotNull Class<Object> cls) {
        C8255OooO0o0.OooOOO0(jSONObject, "jsonObject");
        C8255OooO0o0.OooOOO0(cls, "type");
        return cls.cast(a(jSONObject, cls, (Object) null, (Object) null));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:204|205|263) */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:32|33|34) */
    /* JADX WARNING: Code restructure failed: missing block: B:179:?, code lost:
        r10.getName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:?, code lost:
        r10.getName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:?, code lost:
        r10.getName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:?, code lost:
        r10.getName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:?, code lost:
        r10.getName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x0446, code lost:
        if (r0.getInt(r3) != 0) goto L_0x0448;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x0448, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x044a, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:?, code lost:
        r10.getName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:237:?, code lost:
        r10.getName();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r20.toString();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0099, code lost:
        return null;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:178:0x0398 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:187:0x03c0 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:195:0x03e7 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:204:0x040f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:212:0x0435 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:217:0x0442 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:228:0x045f */
    /* JADX WARNING: Missing exception handler attribute for start block: B:236:0x0483 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x0096 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(org.json.JSONObject r19, java.lang.Class r20, java.lang.Object r21, java.lang.Object r22) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            r2 = r20
            r3 = 0
            r20.getClass()     // Catch:{ Exception -> 0x009a }
            r20.toString()     // Catch:{ Exception -> 0x009a }
            java.util.Objects.toString(r21)     // Catch:{ Exception -> 0x009a }
            r4 = 1
            r5 = 0
            if (r22 != 0) goto L_0x009e
            java.lang.reflect.Constructor[] r6 = r20.getDeclaredConstructors()     // Catch:{ Exception -> 0x0096 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)     // Catch:{ Exception -> 0x0096 }
            int r7 = r6.length     // Catch:{ Exception -> 0x0096 }
            if (r7 != 0) goto L_0x0024
            java.lang.Object r6 = r20.newInstance()     // Catch:{ Exception -> 0x0096 }
            goto L_0x00a0
        L_0x0024:
            r6 = r6[r5]     // Catch:{ Exception -> 0x0096 }
            r6.setAccessible(r4)     // Catch:{ Exception -> 0x0096 }
            java.lang.Class[] r7 = r6.getParameterTypes()     // Catch:{ Exception -> 0x0096 }
            int r7 = r7.length     // Catch:{ Exception -> 0x0096 }
            if (r7 != 0) goto L_0x0036
            java.lang.Object r6 = r6.newInstance(r3)     // Catch:{ Exception -> 0x0096 }
            goto L_0x00a0
        L_0x0036:
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x0096 }
            java.lang.Class[] r9 = r6.getParameterTypes()     // Catch:{ Exception -> 0x0096 }
            java.lang.String r10 = "getParameterTypes(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r9, r10)     // Catch:{ Exception -> 0x0096 }
            int r10 = r9.length     // Catch:{ Exception -> 0x0096 }
            r11 = r5
            r12 = r11
        L_0x0044:
            if (r11 >= r10) goto L_0x008d
            r13 = r9[r11]     // Catch:{ Exception -> 0x0096 }
            int r14 = r12 + 1
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r13)     // Catch:{ Exception -> 0x0096 }
            java.lang.Class r15 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x0096 }
            boolean r15 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r13)     // Catch:{ Exception -> 0x0096 }
            if (r15 != 0) goto L_0x0083
            java.lang.Class r15 = java.lang.Long.TYPE     // Catch:{ Exception -> 0x0096 }
            boolean r15 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r13)     // Catch:{ Exception -> 0x0096 }
            if (r15 == 0) goto L_0x005e
            goto L_0x0083
        L_0x005e:
            java.lang.Class r15 = java.lang.Boolean.TYPE     // Catch:{ Exception -> 0x0096 }
            boolean r15 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r13)     // Catch:{ Exception -> 0x0096 }
            if (r15 == 0) goto L_0x0069
            java.lang.Boolean r13 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0096 }
            goto L_0x0087
        L_0x0069:
            java.lang.Class r15 = java.lang.Double.TYPE     // Catch:{ Exception -> 0x0096 }
            boolean r15 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r13)     // Catch:{ Exception -> 0x0096 }
            if (r15 != 0) goto L_0x007c
            java.lang.Class r15 = java.lang.Float.TYPE     // Catch:{ Exception -> 0x0096 }
            boolean r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r13)     // Catch:{ Exception -> 0x0096 }
            if (r13 == 0) goto L_0x007a
            goto L_0x007c
        L_0x007a:
            r13 = r3
            goto L_0x0087
        L_0x007c:
            r15 = 0
            java.lang.Double r13 = java.lang.Double.valueOf(r15)     // Catch:{ Exception -> 0x0096 }
            goto L_0x0087
        L_0x0083:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x0096 }
        L_0x0087:
            r8[r12] = r13     // Catch:{ Exception -> 0x0096 }
            int r11 = r11 + 1
            r12 = r14
            goto L_0x0044
        L_0x008d:
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r8, r7)     // Catch:{ Exception -> 0x0096 }
            java.lang.Object r6 = r6.newInstance(r7)     // Catch:{ Exception -> 0x0096 }
            goto L_0x00a0
        L_0x0096:
            r20.toString()     // Catch:{ Exception -> 0x009a }
            return r3
        L_0x009a:
            r0 = move-exception
            r4 = r3
            goto L_0x04b8
        L_0x009e:
            r6 = r22
        L_0x00a0:
            java.lang.Class r7 = r20.getSuperclass()     // Catch:{ Exception -> 0x009a }
            if (r7 == 0) goto L_0x00b3
            java.lang.Class r7 = r20.getSuperclass()     // Catch:{ Exception -> 0x009a }
            r7.getClass()     // Catch:{ Exception -> 0x009a }
            r8 = r21
            java.lang.Object r6 = r1.a(r0, r7, r8, r6)     // Catch:{ Exception -> 0x009a }
        L_0x00b3:
            java.lang.reflect.Field[] r7 = r20.getDeclaredFields()     // Catch:{ Exception -> 0x009a }
            java.lang.String r8 = "getDeclaredFields(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r8)     // Catch:{ Exception -> 0x009a }
            int r8 = r7.length     // Catch:{ Exception -> 0x009a }
            r9 = r5
        L_0x00be:
            if (r9 >= r8) goto L_0x04b6
            r10 = r7[r9]     // Catch:{ Exception -> 0x009a }
            r10.setAccessible(r4)     // Catch:{ Exception -> 0x009a }
            java.lang.String r11 = r10.getName()     // Catch:{ Exception -> 0x009a }
            java.lang.String r12 = "shadow$_klass_"
            boolean r12 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r12)     // Catch:{ Exception -> 0x009a }
            if (r12 == 0) goto L_0x00d8
        L_0x00d1:
            r4 = r3
            r21 = r7
            r17 = r8
            goto L_0x048f
        L_0x00d8:
            int r12 = r10.getModifiers()     // Catch:{ Exception -> 0x009a }
            boolean r12 = java.lang.reflect.Modifier.isStatic(r12)     // Catch:{ Exception -> 0x009a }
            if (r12 == 0) goto L_0x00e3
            goto L_0x00d1
        L_0x00e3:
            java.lang.Class<com.inmobi.media.H4> r12 = com.inmobi.media.H4.class
            boolean r12 = r10.isAnnotationPresent(r12)     // Catch:{ Exception -> 0x009a }
            if (r12 == 0) goto L_0x00ec
            goto L_0x00d1
        L_0x00ec:
            boolean r12 = r0.has(r11)     // Catch:{ Exception -> 0x009a }
            if (r12 == 0) goto L_0x00f8
            boolean r12 = r0.isNull(r11)     // Catch:{ Exception -> 0x009a }
            if (r12 == 0) goto L_0x00ff
        L_0x00f8:
            r4 = r3
            r21 = r7
            r17 = r8
            goto L_0x0487
        L_0x00ff:
            java.lang.Class r12 = r10.getType()     // Catch:{ Exception -> 0x009a }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x009a }
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x0119
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x0119
            java.lang.Class<java.lang.Integer> r14 = java.lang.Integer.class
            boolean r14 = r14.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r14 == 0) goto L_0x0120
        L_0x0119:
            r4 = r3
            r21 = r7
            r17 = r8
            goto L_0x0463
        L_0x0120:
            java.lang.Class r13 = java.lang.Boolean.TYPE     // Catch:{ Exception -> 0x009a }
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x0136
            boolean r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r13 != 0) goto L_0x0136
            java.lang.Class<java.lang.Boolean> r13 = java.lang.Boolean.class
            boolean r13 = r13.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r13 == 0) goto L_0x013d
        L_0x0136:
            r4 = r3
            r21 = r7
            r17 = r8
            goto L_0x0439
        L_0x013d:
            java.lang.Class r13 = java.lang.Double.TYPE     // Catch:{ Exception -> 0x009a }
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x0153
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x0153
            java.lang.Class<java.lang.Double> r14 = java.lang.Double.class
            boolean r14 = r14.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r14 == 0) goto L_0x015a
        L_0x0153:
            r4 = r3
            r21 = r7
            r17 = r8
            goto L_0x0414
        L_0x015a:
            java.lang.Class r13 = java.lang.Float.TYPE     // Catch:{ Exception -> 0x009a }
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x0170
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x0170
            java.lang.Class<java.lang.Float> r14 = java.lang.Float.class
            boolean r14 = r14.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r14 == 0) goto L_0x0177
        L_0x0170:
            r4 = r3
            r21 = r7
            r17 = r8
            goto L_0x03ec
        L_0x0177:
            java.lang.Class r13 = java.lang.Long.TYPE     // Catch:{ Exception -> 0x009a }
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x018d
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x018d
            java.lang.Class<java.lang.Long> r14 = java.lang.Long.class
            boolean r14 = r14.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r14 == 0) goto L_0x0194
        L_0x018d:
            r4 = r3
            r21 = r7
            r17 = r8
            goto L_0x03c5
        L_0x0194:
            java.lang.Class r13 = java.lang.Byte.TYPE     // Catch:{ Exception -> 0x009a }
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x01aa
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x01aa
            java.lang.Class<java.lang.Byte> r14 = java.lang.Byte.class
            boolean r14 = r14.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r14 == 0) goto L_0x01b1
        L_0x01aa:
            r4 = r3
            r21 = r7
            r17 = r8
            goto L_0x039d
        L_0x01b1:
            java.lang.Class<java.lang.String> r13 = java.lang.String.class
            boolean r13 = r13.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r13 == 0) goto L_0x01c2
            java.lang.String r11 = r0.getString(r11)     // Catch:{ Exception -> 0x009a }
            r10.set(r6, r11)     // Catch:{ Exception -> 0x009a }
            goto L_0x00d1
        L_0x01c2:
            java.lang.Class r13 = java.lang.Short.TYPE     // Catch:{ Exception -> 0x009a }
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x01d8
            boolean r14 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r12)     // Catch:{ Exception -> 0x009a }
            if (r14 != 0) goto L_0x01d8
            java.lang.Class<java.lang.Short> r14 = java.lang.Short.class
            boolean r14 = r14.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r14 == 0) goto L_0x01df
        L_0x01d8:
            r4 = r3
            r21 = r7
            r17 = r8
            goto L_0x0375
        L_0x01df:
            java.lang.Class<org.json.JSONObject> r13 = org.json.JSONObject.class
            boolean r13 = r13.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r13 == 0) goto L_0x01fc
            java.lang.String r11 = r10.getName()     // Catch:{ Exception -> 0x009a }
            org.json.JSONObject r11 = r0.getJSONObject(r11)     // Catch:{ Exception -> 0x009a }
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ Exception -> 0x009a }
            r12.<init>()     // Catch:{ Exception -> 0x009a }
            if (r11 != 0) goto L_0x01f7
            r11 = r12
        L_0x01f7:
            r10.set(r6, r11)     // Catch:{ Exception -> 0x009a }
            goto L_0x00d1
        L_0x01fc:
            java.lang.Class<org.json.JSONArray> r13 = org.json.JSONArray.class
            boolean r13 = r13.equals(r12)     // Catch:{ Exception -> 0x009a }
            if (r13 == 0) goto L_0x020d
            org.json.JSONArray r11 = r0.getJSONArray(r11)     // Catch:{ Exception -> 0x009a }
            r10.set(r6, r11)     // Catch:{ Exception -> 0x009a }
            goto L_0x00d1
        L_0x020d:
            java.lang.Class<java.util.Map> r13 = java.util.Map.class
            boolean r13 = r13.isAssignableFrom(r12)     // Catch:{ Exception -> 0x009a }
            java.lang.String r14 = "null cannot be cast to non-null type java.lang.Class<T of com.inmobi.commons.utils.json.JSONConverter>"
            java.lang.String r15 = "getJSONObject(...)"
            if (r13 == 0) goto L_0x02d0
            java.util.HashMap r13 = r1.a     // Catch:{ Exception -> 0x0286 }
            com.inmobi.media.ub r4 = new com.inmobi.media.ub     // Catch:{ Exception -> 0x0286 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)     // Catch:{ Exception -> 0x0286 }
            r4.<init>(r11, r2)     // Catch:{ Exception -> 0x0286 }
            java.lang.Object r4 = r13.get(r4)     // Catch:{ Exception -> 0x0286 }
            com.inmobi.media.tb r4 = (com.inmobi.media.C6022tb) r4     // Catch:{ Exception -> 0x0286 }
            boolean r13 = r4 instanceof com.inmobi.media.Q6     // Catch:{ Exception -> 0x0286 }
            if (r13 == 0) goto L_0x02c8
            org.json.JSONObject r11 = r0.optJSONObject(r11)     // Catch:{ Exception -> 0x0286 }
            r12 = r4
            com.inmobi.media.Q6 r12 = (com.inmobi.media.Q6) r12     // Catch:{ Exception -> 0x0286 }
            if (r11 == 0) goto L_0x02c1
            r11.toString()     // Catch:{ Exception -> 0x0286 }
            r13 = r4
            com.inmobi.media.Q6 r13 = (com.inmobi.media.Q6) r13     // Catch:{ Exception -> 0x0286 }
            com.inmobi.commons.utils.json.Constructor r13 = r13.a()     // Catch:{ Exception -> 0x0286 }
            java.lang.Object r13 = r13.construct()     // Catch:{ Exception -> 0x0286 }
            java.util.Map r13 = (java.util.Map) r13     // Catch:{ Exception -> 0x0286 }
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Any, kotlin.Any?>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r13, r5)     // Catch:{ Exception -> 0x0286 }
            java.util.Map r5 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooO0O0(r13)     // Catch:{ Exception -> 0x0286 }
            java.util.Iterator r13 = r11.keys()     // Catch:{ Exception -> 0x0286 }
        L_0x0253:
            boolean r17 = r13.hasNext()     // Catch:{ Exception -> 0x0286 }
            if (r17 == 0) goto L_0x02b7
            java.lang.Object r17 = r13.next()     // Catch:{ Exception -> 0x0286 }
            r3 = r17
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0286 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)     // Catch:{ Exception -> 0x0286 }
            r21 = r7
            r7 = r4
            com.inmobi.media.Q6 r7 = (com.inmobi.media.Q6) r7     // Catch:{ Exception -> 0x0286 }
            java.lang.Class r7 = r7.f4410b     // Catch:{ Exception -> 0x0286 }
            java.lang.Object r7 = com.inmobi.media.T5.a((org.json.JSONObject) r11, (java.lang.String) r3, (java.lang.Class) r7)     // Catch:{ Exception -> 0x0286 }
            r17 = r8
            r8 = r4
            com.inmobi.media.Q6 r8 = (com.inmobi.media.Q6) r8     // Catch:{ Exception -> 0x0286 }
            java.lang.Class r8 = r8.f4410b     // Catch:{ Exception -> 0x0286 }
            boolean r8 = com.inmobi.media.T5.b(r8)     // Catch:{ Exception -> 0x0286 }
            if (r8 == 0) goto L_0x028a
            r8 = r4
            com.inmobi.media.Q6 r8 = (com.inmobi.media.Q6) r8     // Catch:{ Exception -> 0x0286 }
            java.lang.Class r8 = r8.f4410b     // Catch:{ Exception -> 0x0286 }
            java.lang.Object r7 = r8.cast(r7)     // Catch:{ Exception -> 0x0286 }
            goto L_0x02a6
        L_0x0286:
            r0 = move-exception
            r4 = 0
            goto L_0x04b8
        L_0x028a:
            r8 = r4
            com.inmobi.media.Q6 r8 = (com.inmobi.media.Q6) r8     // Catch:{ Exception -> 0x0286 }
            java.lang.Class r8 = r8.f4410b     // Catch:{ Exception -> 0x0286 }
            boolean r8 = com.inmobi.media.T5.a(r8)     // Catch:{ Exception -> 0x0286 }
            if (r8 == 0) goto L_0x0296
            goto L_0x02a6
        L_0x0296:
            org.json.JSONObject r7 = r11.getJSONObject(r3)     // Catch:{ Exception -> 0x0286 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r15)     // Catch:{ Exception -> 0x0286 }
            java.lang.Class r8 = r12.f4410b     // Catch:{ Exception -> 0x0286 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r8, r14)     // Catch:{ Exception -> 0x0286 }
            java.lang.Object r7 = r1.a((org.json.JSONObject) r7, (java.lang.Class<java.lang.Object>) r8)     // Catch:{ Exception -> 0x0286 }
        L_0x02a6:
            r12.getClass()     // Catch:{ Exception -> 0x0286 }
            java.lang.String r8 = "map"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r8)     // Catch:{ Exception -> 0x0286 }
            r5.put(r3, r7)     // Catch:{ Exception -> 0x0286 }
            r7 = r21
            r8 = r17
            r3 = 0
            goto L_0x0253
        L_0x02b7:
            r21 = r7
            r17 = r8
            r10.set(r6, r5)     // Catch:{ Exception -> 0x0286 }
        L_0x02be:
            r4 = 0
            goto L_0x048f
        L_0x02c1:
            r21 = r7
            r17 = r8
            r4 = r3
            goto L_0x048f
        L_0x02c8:
            r21 = r7
            r17 = r8
            r12.getClass()     // Catch:{ Exception -> 0x0286 }
            goto L_0x02be
        L_0x02d0:
            r21 = r7
            r17 = r8
            java.lang.Class<java.util.List> r3 = java.util.List.class
            boolean r3 = r3.isAssignableFrom(r12)     // Catch:{ Exception -> 0x0286 }
            if (r3 == 0) goto L_0x035c
            java.util.HashMap r3 = r1.a     // Catch:{ Exception -> 0x0286 }
            com.inmobi.media.ub r4 = new com.inmobi.media.ub     // Catch:{ Exception -> 0x0286 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)     // Catch:{ Exception -> 0x0286 }
            r4.<init>(r11, r2)     // Catch:{ Exception -> 0x0286 }
            java.lang.Object r3 = r3.get(r4)     // Catch:{ Exception -> 0x0286 }
            com.inmobi.media.tb r3 = (com.inmobi.media.C6022tb) r3     // Catch:{ Exception -> 0x0286 }
            boolean r4 = r3 instanceof com.inmobi.media.C6045v6     // Catch:{ Exception -> 0x0286 }
            if (r4 == 0) goto L_0x02be
            org.json.JSONArray r4 = r0.optJSONArray(r11)     // Catch:{ Exception -> 0x0286 }
            if (r4 == 0) goto L_0x02be
            r5 = r3
            com.inmobi.media.v6 r5 = (com.inmobi.media.C6045v6) r5     // Catch:{ Exception -> 0x0286 }
            java.util.List r5 = r5.b()     // Catch:{ Exception -> 0x0286 }
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r7)     // Catch:{ Exception -> 0x0286 }
            java.util.List r5 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooO00o(r5)     // Catch:{ Exception -> 0x0286 }
            int r7 = r4.length()     // Catch:{ Exception -> 0x0286 }
            r8 = 0
        L_0x030b:
            if (r8 >= r7) goto L_0x0357
            r11 = r3
            com.inmobi.media.v6 r11 = (com.inmobi.media.C6045v6) r11     // Catch:{ Exception -> 0x0286 }
            java.lang.Class r11 = r11.c()     // Catch:{ Exception -> 0x0286 }
            java.lang.Object r11 = com.inmobi.media.T5.a((org.json.JSONArray) r4, (int) r8, (java.lang.Class) r11)     // Catch:{ Exception -> 0x0286 }
            java.lang.Class r12 = r11.getClass()     // Catch:{ Exception -> 0x0286 }
            boolean r12 = com.inmobi.media.T5.b(r12)     // Catch:{ Exception -> 0x0286 }
            if (r12 == 0) goto L_0x032e
            r12 = r3
            com.inmobi.media.v6 r12 = (com.inmobi.media.C6045v6) r12     // Catch:{ Exception -> 0x0286 }
            java.lang.Class r12 = r12.c()     // Catch:{ Exception -> 0x0286 }
            java.lang.Object r11 = r12.cast(r11)     // Catch:{ Exception -> 0x0286 }
            goto L_0x034e
        L_0x032e:
            java.lang.Class r12 = r11.getClass()     // Catch:{ Exception -> 0x0286 }
            boolean r12 = com.inmobi.media.T5.a(r12)     // Catch:{ Exception -> 0x0286 }
            if (r12 == 0) goto L_0x0339
            goto L_0x034e
        L_0x0339:
            org.json.JSONObject r11 = r4.getJSONObject(r8)     // Catch:{ Exception -> 0x0286 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r15)     // Catch:{ Exception -> 0x0286 }
            r12 = r3
            com.inmobi.media.v6 r12 = (com.inmobi.media.C6045v6) r12     // Catch:{ Exception -> 0x0286 }
            java.lang.Class r12 = r12.c()     // Catch:{ Exception -> 0x0286 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r12, r14)     // Catch:{ Exception -> 0x0286 }
            java.lang.Object r11 = r1.a((org.json.JSONObject) r11, (java.lang.Class<java.lang.Object>) r12)     // Catch:{ Exception -> 0x0286 }
        L_0x034e:
            if (r11 != 0) goto L_0x0351
            goto L_0x0354
        L_0x0351:
            r5.add(r11)     // Catch:{ Exception -> 0x0286 }
        L_0x0354:
            int r8 = r8 + 1
            goto L_0x030b
        L_0x0357:
            r10.set(r6, r5)     // Catch:{ Exception -> 0x0286 }
            goto L_0x02be
        L_0x035c:
            org.json.JSONObject r3 = r0.optJSONObject(r11)     // Catch:{ Exception -> 0x0286 }
            if (r3 == 0) goto L_0x02be
            java.util.Objects.toString(r6)     // Catch:{ Exception -> 0x0286 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r12)     // Catch:{ Exception -> 0x0286 }
            r4 = 0
            java.lang.Object r3 = r1.a(r3, r12, r6, r4)     // Catch:{ Exception -> 0x0372 }
            r10.set(r6, r3)     // Catch:{ Exception -> 0x0372 }
            goto L_0x048f
        L_0x0372:
            r0 = move-exception
            goto L_0x04b8
        L_0x0375:
            java.lang.String r3 = r10.getName()     // Catch:{ Exception -> 0x0372 }
            int r3 = r0.getInt(r3)     // Catch:{ Exception -> 0x0372 }
            short r3 = (short) r3
            java.lang.Class r5 = r10.getType()     // Catch:{ Exception -> 0x0398 }
            if (r5 != r13) goto L_0x038c
            r10.getName()     // Catch:{ Exception -> 0x0398 }
            r10.setShort(r6, r3)     // Catch:{ Exception -> 0x0398 }
            goto L_0x048f
        L_0x038c:
            r10.getName()     // Catch:{ Exception -> 0x0398 }
            java.lang.Short r3 = java.lang.Short.valueOf(r3)     // Catch:{ Exception -> 0x0398 }
            r10.set(r6, r3)     // Catch:{ Exception -> 0x0398 }
            goto L_0x048f
        L_0x0398:
            r10.getName()     // Catch:{ Exception -> 0x0372 }
            goto L_0x048f
        L_0x039d:
            java.lang.String r3 = r10.getName()     // Catch:{ Exception -> 0x0372 }
            int r3 = r0.getInt(r3)     // Catch:{ Exception -> 0x0372 }
            byte r3 = (byte) r3
            java.lang.Class r5 = r10.getType()     // Catch:{ Exception -> 0x03c0 }
            if (r5 != r13) goto L_0x03b4
            r10.getName()     // Catch:{ Exception -> 0x03c0 }
            r10.setByte(r6, r3)     // Catch:{ Exception -> 0x03c0 }
            goto L_0x048f
        L_0x03b4:
            r10.getName()     // Catch:{ Exception -> 0x03c0 }
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)     // Catch:{ Exception -> 0x03c0 }
            r10.set(r6, r3)     // Catch:{ Exception -> 0x03c0 }
            goto L_0x048f
        L_0x03c0:
            r10.getName()     // Catch:{ Exception -> 0x0372 }
            goto L_0x048f
        L_0x03c5:
            java.lang.String r3 = r10.getName()     // Catch:{ Exception -> 0x0372 }
            long r7 = r0.getLong(r3)     // Catch:{ Exception -> 0x0372 }
            java.lang.Class r3 = r10.getType()     // Catch:{ Exception -> 0x03e7 }
            if (r3 != r13) goto L_0x03db
            r10.getName()     // Catch:{ Exception -> 0x03e7 }
            r10.setLong(r6, r7)     // Catch:{ Exception -> 0x03e7 }
            goto L_0x048f
        L_0x03db:
            r10.getName()     // Catch:{ Exception -> 0x03e7 }
            java.lang.Long r3 = java.lang.Long.valueOf(r7)     // Catch:{ Exception -> 0x03e7 }
            r10.set(r6, r3)     // Catch:{ Exception -> 0x03e7 }
            goto L_0x048f
        L_0x03e7:
            r10.getName()     // Catch:{ Exception -> 0x0372 }
            goto L_0x048f
        L_0x03ec:
            java.lang.String r3 = r10.getName()     // Catch:{ Exception -> 0x0372 }
            double r7 = r0.getDouble(r3)     // Catch:{ Exception -> 0x0372 }
            float r3 = (float) r7
            java.lang.Class r5 = r10.getType()     // Catch:{ Exception -> 0x040f }
            if (r5 != r13) goto L_0x0403
            r10.getName()     // Catch:{ Exception -> 0x040f }
            r10.setFloat(r6, r3)     // Catch:{ Exception -> 0x040f }
            goto L_0x048f
        L_0x0403:
            r10.getName()     // Catch:{ Exception -> 0x040f }
            java.lang.Float r3 = java.lang.Float.valueOf(r3)     // Catch:{ Exception -> 0x040f }
            r10.set(r6, r3)     // Catch:{ Exception -> 0x040f }
            goto L_0x048f
        L_0x040f:
            r10.getName()     // Catch:{ Exception -> 0x0372 }
            goto L_0x048f
        L_0x0414:
            java.lang.String r3 = r10.getName()     // Catch:{ Exception -> 0x0372 }
            double r7 = r0.getDouble(r3)     // Catch:{ Exception -> 0x0372 }
            java.lang.Class r3 = r10.getType()     // Catch:{ Exception -> 0x0435 }
            if (r3 != r13) goto L_0x042a
            r10.getName()     // Catch:{ Exception -> 0x0435 }
            r10.setDouble(r6, r7)     // Catch:{ Exception -> 0x0435 }
            goto L_0x048f
        L_0x042a:
            r10.getName()     // Catch:{ Exception -> 0x0435 }
            java.lang.Double r3 = java.lang.Double.valueOf(r7)     // Catch:{ Exception -> 0x0435 }
            r10.set(r6, r3)     // Catch:{ Exception -> 0x0435 }
            goto L_0x048f
        L_0x0435:
            r10.getName()     // Catch:{ Exception -> 0x0372 }
            goto L_0x048f
        L_0x0439:
            java.lang.String r3 = r10.getName()     // Catch:{ Exception -> 0x0372 }
            boolean r3 = r0.getBoolean(r3)     // Catch:{ JSONException -> 0x0442 }
            goto L_0x044b
        L_0x0442:
            int r3 = r0.getInt(r3)     // Catch:{ Exception -> 0x0372 }
            if (r3 == 0) goto L_0x044a
            r3 = 1
            goto L_0x044b
        L_0x044a:
            r3 = 0
        L_0x044b:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)     // Catch:{ Exception -> 0x0372 }
            java.lang.Class r7 = r10.getType()     // Catch:{ Exception -> 0x045f }
            java.lang.Class r8 = java.lang.Boolean.TYPE     // Catch:{ Exception -> 0x045f }
            if (r7 != r8) goto L_0x045b
            r10.setBoolean(r6, r3)     // Catch:{ Exception -> 0x045f }
            goto L_0x048f
        L_0x045b:
            r10.set(r6, r5)     // Catch:{ Exception -> 0x045f }
            goto L_0x048f
        L_0x045f:
            r10.getName()     // Catch:{ Exception -> 0x0372 }
            goto L_0x048f
        L_0x0463:
            java.lang.String r3 = r10.getName()     // Catch:{ Exception -> 0x0372 }
            int r3 = r0.getInt(r3)     // Catch:{ Exception -> 0x0372 }
            java.lang.Class r5 = r10.getType()     // Catch:{ Exception -> 0x0483 }
            if (r5 != r13) goto L_0x0478
            r10.getName()     // Catch:{ Exception -> 0x0483 }
            r10.setInt(r6, r3)     // Catch:{ Exception -> 0x0483 }
            goto L_0x048f
        L_0x0478:
            r10.getName()     // Catch:{ Exception -> 0x0483 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x0483 }
            r10.set(r6, r3)     // Catch:{ Exception -> 0x0483 }
            goto L_0x048f
        L_0x0483:
            r10.getName()     // Catch:{ Exception -> 0x0372 }
            goto L_0x048f
        L_0x0487:
            java.lang.Class<com.inmobi.media.q9> r3 = com.inmobi.media.C5979q9.class
            boolean r3 = r10.isAnnotationPresent(r3)     // Catch:{ Exception -> 0x0372 }
            if (r3 != 0) goto L_0x049a
        L_0x048f:
            int r9 = r9 + 1
            r7 = r21
            r3 = r4
            r8 = r17
            r4 = 1
            r5 = 0
            goto L_0x00be
        L_0x049a:
            org.json.JSONException r0 = new org.json.JSONException     // Catch:{ Exception -> 0x0372 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0372 }
            r2.<init>()     // Catch:{ Exception -> 0x0372 }
            java.lang.String r3 = "NonNullable field "
            r2.append(r3)     // Catch:{ Exception -> 0x0372 }
            r2.append(r11)     // Catch:{ Exception -> 0x0372 }
            java.lang.String r3 = " is not present or null in the JSONObject"
            r2.append(r3)     // Catch:{ Exception -> 0x0372 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0372 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0372 }
            throw r0     // Catch:{ Exception -> 0x0372 }
        L_0x04b6:
            r3 = r6
            goto L_0x04bc
        L_0x04b8:
            android.util.Log.getStackTraceString(r0)
            r3 = r4
        L_0x04bc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.U5.a(org.json.JSONObject, java.lang.Class, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
