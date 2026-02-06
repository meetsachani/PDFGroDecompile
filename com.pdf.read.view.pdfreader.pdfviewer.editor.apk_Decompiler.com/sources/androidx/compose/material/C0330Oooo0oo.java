package androidx.compose.material;

import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;

/* renamed from: androidx.compose.material.Oooo0oo  reason: case insensitive filesystem */
public final class C0330Oooo0oo implements C8510cWbN6pumKk {
    public final /* synthetic */ C0333OoooO00 o0000OO;
    public final /* synthetic */ Object o0000OO0;
    public final /* synthetic */ C0832DxDJysLV5r o0000OOO;

    public C0330Oooo0oo(Object obj, C0333OoooO00 ooooO00, C0832DxDJysLV5r dxDJysLV5r) {
        this.o0000OO0 = obj;
        this.o0000OO = ooooO00;
        this.o0000OOO = dxDJysLV5r;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: Wja3o2vx62 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object emit(java.util.Map r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.compose.material.SwipeableState$animateTo$2$emit$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.compose.material.SwipeableState$animateTo$2$emit$1 r0 = (androidx.compose.material.SwipeableState$animateTo$2$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.material.SwipeableState$animateTo$2$emit$1 r0 = new androidx.compose.material.SwipeableState$animateTo$2$emit$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r4) goto L_0x0034
            java.lang.Object r7 = r0.L$1
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r0 = r0.L$0
            androidx.compose.material.Oooo0oo r0 = (androidx.compose.material.C0330Oooo0oo) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)     // Catch:{ all -> 0x0031 }
            goto L_0x005d
        L_0x0031:
            r8 = move-exception
            goto L_0x00cd
        L_0x0034:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r6.o0000OO0     // Catch:{ all -> 0x00bf }
            java.lang.Float r8 = androidx.compose.material.DxDJysLV5r.OooO0Oo(r8, r7)     // Catch:{ all -> 0x00bf }
            if (r8 == 0) goto L_0x00c1
            androidx.compose.material.OoooO00 r2 = r6.o0000OO     // Catch:{ all -> 0x00bf }
            float r8 = r8.floatValue()     // Catch:{ all -> 0x00bf }
            oOOO0O0O.Ooooo00.DxDJysLV5r r5 = r6.o0000OOO     // Catch:{ all -> 0x00bf }
            r0.L$0 = r6     // Catch:{ all -> 0x00bf }
            r0.L$1 = r7     // Catch:{ all -> 0x00bf }
            r0.label = r4     // Catch:{ all -> 0x00bf }
            java.lang.Object r8 = r2.R7N8DF4OVS(r8, r5, r0)     // Catch:{ all -> 0x00bf }
            if (r8 != r1) goto L_0x005c
            return r1
        L_0x005c:
            r0 = r6
        L_0x005d:
            androidx.compose.material.OoooO00 r8 = r0.o0000OO
            oOOO0O0O.o00oO0o.Oooo0oO r8 = r8.absoluteOffset
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x007a:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L_0x00a5
            java.lang.Object r2 = r7.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r4 = r4 - r8
            float r4 = java.lang.Math.abs(r4)
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 >= 0) goto L_0x007a
            java.lang.Object r4 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            r1.put(r4, r2)
            goto L_0x007a
        L_0x00a5:
            java.util.Collection r7 = r1.values()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Object r7 = oOOO0O0O.oO0oO0.OooOO0.o00000oo(r7)
            androidx.compose.material.OoooO00 r8 = r0.o0000OO
            if (r7 != 0) goto L_0x00b7
            java.lang.Object r7 = r8.OooO0Oo()
        L_0x00b7:
            r8.OooOOo(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x00bd:
            r0 = r6
            goto L_0x00cd
        L_0x00bf:
            r8 = move-exception
            goto L_0x00bd
        L_0x00c1:
            java.lang.String r8 = "The target value must have an associated anchor."
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x00bf }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x00bf }
            r0.<init>(r8)     // Catch:{ all -> 0x00bf }
            throw r0     // Catch:{ all -> 0x00bf }
        L_0x00cd:
            androidx.compose.material.OoooO00 r1 = r0.o0000OO
            oOOO0O0O.o00oO0o.Oooo0oO r1 = r1.absoluteOffset
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x00ea:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L_0x0115
            java.lang.Object r4 = r7.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r5 = r5 - r1
            float r5 = java.lang.Math.abs(r5)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 >= 0) goto L_0x00ea
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            r2.put(r5, r4)
            goto L_0x00ea
        L_0x0115:
            java.util.Collection r7 = r2.values()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Object r7 = oOOO0O0O.oO0oO0.OooOO0.o00000oo(r7)
            androidx.compose.material.OoooO00 r0 = r0.o0000OO
            if (r7 != 0) goto L_0x0127
            java.lang.Object r7 = r0.OooO0Oo()
        L_0x0127:
            r0.OooOOo(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0330Oooo0oo.emit(java.util.Map, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
