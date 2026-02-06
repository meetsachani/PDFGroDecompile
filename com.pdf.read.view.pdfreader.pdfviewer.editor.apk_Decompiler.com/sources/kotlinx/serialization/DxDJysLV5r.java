package kotlinx.serialization;

public abstract /* synthetic */ class DxDJysLV5r {
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0095  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final kotlinx.serialization.KSerializer HISPj7KHQ7(oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV r5, kotlin.reflect.KType r6, boolean r7) {
        /*
            kotlin.reflect.KClass r0 = oOOO0O0O.oO0ooO00.C8690OoooOo0.eyd3OXAZgV(r6)
            boolean r1 = r6.isMarkedNullable()
            java.util.List r6 = r6.getArguments()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r6, r3)
            r2.<init>(r3)
            java.util.Iterator r6 = r6.iterator()
        L_0x001d:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L_0x0054
            java.lang.Object r3 = r6.next()
            kotlin.reflect.KTypeProjection r3 = (kotlin.reflect.KTypeProjection) r3
            java.lang.String r4 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r4)
            kotlin.reflect.KType r4 = r3.getType()
            if (r4 == 0) goto L_0x0038
            r2.add(r4)
            goto L_0x001d
        L_0x0038:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Star projections in type arguments are not allowed, but had "
            r5.<init>(r6)
            kotlin.reflect.KType r6 = r3.getType()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L_0x0054:
            boolean r6 = r2.isEmpty()
            r3 = 0
            if (r6 == 0) goto L_0x0060
            kotlinx.serialization.KSerializer r6 = kotlinx.serialization.eyd3OXAZgV.HISPj7KHQ7(r0, r1)
            goto L_0x006d
        L_0x0060:
            java.lang.Object r6 = kotlinx.serialization.eyd3OXAZgV.Wja3o2vx62(r0, r2, r1)
            boolean r4 = kotlin.Result.m4397isFailureimpl(r6)
            if (r4 == 0) goto L_0x006b
            r6 = r3
        L_0x006b:
            kotlinx.serialization.KSerializer r6 = (kotlinx.serialization.KSerializer) r6
        L_0x006d:
            if (r6 == 0) goto L_0x0070
            return r6
        L_0x0070:
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L_0x007d
            kotlin.collections.EmptyList r6 = kotlin.collections.EmptyList.INSTANCE
            r5.Wja3o2vx62(r0, r6)
        L_0x007b:
            r7 = r3
            goto L_0x0093
        L_0x007d:
            java.util.ArrayList r6 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Ooooo0o(r5, r2, r7)
            if (r6 != 0) goto L_0x0084
            return r3
        L_0x0084:
            kotlinx.serialization.SerializersKt__SerializersKt$serializerByKTypeImpl$contextualSerializer$1 r7 = new kotlinx.serialization.SerializersKt__SerializersKt$serializerByKTypeImpl$contextualSerializer$1
            r7.<init>(r2)
            kotlinx.serialization.KSerializer r7 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooO0(r0, r6, r7)
            if (r7 != 0) goto L_0x0093
            r5.Wja3o2vx62(r0, r6)
            goto L_0x007b
        L_0x0093:
            if (r7 == 0) goto L_0x009e
            if (r1 == 0) goto L_0x009d
            kotlinx.serialization.KSerializer r5 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooo00O(r7)
            r3 = r5
            goto L_0x009e
        L_0x009d:
            r3 = r7
        L_0x009e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.DxDJysLV5r.HISPj7KHQ7(oOOO0O0O.oO0ooO0o.eyd3OXAZgV, kotlin.reflect.KType, boolean):kotlinx.serialization.KSerializer");
    }
}
