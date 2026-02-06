package androidx.compose.material;

import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000OO.C1420OooOOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OooOOOO {
    private static final float defaultTouchSlop;
    private static final float mouseSlop;
    private static final float mouseToTouchSlopRatio;

    static {
        float f = (float) 0.125d;
        mouseSlop = f;
        float f2 = (float) 18;
        defaultTouchSlop = f2;
        mouseToTouchSlopRatio = f / f2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: oOOO0O0O.o000OO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: oOOO0O0O.o000OO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v3, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX WARNING: type inference failed for: r12v12, types: [oOOO0O0O.o000OO.Wja3o2vx62] */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0193, code lost:
        if (r5.OooO0OO() == false) goto L_0x0154;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0112 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(oOOO0O0O.o000OO.Wja3o2vx62 r20, long r21, int r23, kotlin.jvm.functions.Function2 r24, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r25) {
        /*
            r0 = r21
            r2 = r25
            boolean r3 = r2 instanceof androidx.compose.material.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1
            if (r3 == 0) goto L_0x0017
            r3 = r2
            androidx.compose.material.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = (androidx.compose.material.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0017
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001c
        L_0x0017:
            androidx.compose.material.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = new androidx.compose.material.DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1
            r3.<init>(r2)
        L_0x001c:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 1
            r8 = 2
            r10 = 0
            if (r5 == 0) goto L_0x0073
            if (r5 == r6) goto L_0x0052
            if (r5 != r8) goto L_0x004a
            float r0 = r3.F$1
            float r1 = r3.F$0
            java.lang.Object r5 = r3.L$3
            oOOO0O0O.o000OO.OooO0oO r5 = (oOOO0O0O.o000OO.C1415OooO0oO) r5
            java.lang.Object r11 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r11 = (kotlin.jvm.internal.Ref$LongRef) r11
            java.lang.Object r12 = r3.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r12 = (oOOO0O0O.o000OO.Wja3o2vx62) r12
            java.lang.Object r13 = r3.L$0
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r2 = r0
            r0 = r12
            r12 = r11
            r11 = r3
            r3 = r1
            r1 = r13
            goto L_0x018f
        L_0x004a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0052:
            float r0 = r3.F$1
            float r1 = r3.F$0
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref$LongRef) r5
            java.lang.Object r11 = r3.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r11 = (oOOO0O0O.o000OO.Wja3o2vx62) r11
            java.lang.Object r12 = r3.L$0
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r18 = r3
            r3 = r0
            r0 = r11
            r11 = r18
            r19 = r5
            r5 = r1
            r1 = r12
            r12 = r19
            goto L_0x00eb
        L_0x0073:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r2 = r20
            androidx.compose.ui.input.pointer.eyd3OXAZgV r2 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r2
            androidx.compose.ui.input.pointer.DxDJysLV5r r5 = r2.o0000OO0
            oOOO0O0O.o000OO.OooO0O0 r5 = r5.currentEvent
            java.util.List r5 = r5.Wja3o2vx62()
            int r11 = r5.size()
            r12 = 0
        L_0x0089:
            if (r12 >= r11) goto L_0x00a0
            java.lang.Object r13 = r5.get(r12)
            r14 = r13
            oOOO0O0O.o000OO.OooO0oO r14 = (oOOO0O0O.o000OO.C1415OooO0oO) r14
            long r14 = r14.DxDJysLV5r()
            boolean r14 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r14, r0)
            if (r14 == 0) goto L_0x009d
            goto L_0x00a1
        L_0x009d:
            int r12 = r12 + 1
            goto L_0x0089
        L_0x00a0:
            r13 = r10
        L_0x00a1:
            oOOO0O0O.o000OO.OooO0oO r13 = (oOOO0O0O.o000OO.C1415OooO0oO) r13
            if (r13 == 0) goto L_0x00ad
            boolean r5 = r13.R7N8DF4OVS()
            if (r5 != r6) goto L_0x00ad
            r5 = r6
            goto L_0x00ae
        L_0x00ad:
            r5 = 0
        L_0x00ae:
            r5 = r5 ^ r6
            if (r5 == 0) goto L_0x00b3
            goto L_0x01ab
        L_0x00b3:
            androidx.compose.ui.input.pointer.DxDJysLV5r r2 = r2.o0000OO0
            oOOO0O0O.o0000Oo0.o00O0O r2 = r2.oo000o()
            r5 = r23
            float r2 = Wja3o2vx62(r2, r5)
            kotlin.jvm.internal.Ref$LongRef r5 = new kotlin.jvm.internal.Ref$LongRef
            r5.<init>()
            r5.element = r0
            r0 = r20
            r1 = r24
            r11 = r5
            r5 = r3
            r3 = r2
            r2 = 0
        L_0x00ce:
            r5.L$0 = r1
            r5.L$1 = r0
            r5.L$2 = r11
            r5.L$3 = r10
            r5.F$0 = r3
            r5.F$1 = r2
            r5.label = r6
            java.lang.Object r12 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r0).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r5)
            if (r12 != r4) goto L_0x00e3
            return r4
        L_0x00e3:
            r18 = r3
            r3 = r2
            r2 = r12
            r12 = r11
            r11 = r5
            r5 = r18
        L_0x00eb:
            oOOO0O0O.o000OO.OooO0O0 r2 = (oOOO0O0O.o000OO.OooO0O0) r2
            java.util.List r13 = r2.Wja3o2vx62()
            int r14 = r13.size()
            r15 = 0
        L_0x00f6:
            if (r15 >= r14) goto L_0x0112
            java.lang.Object r16 = r13.get(r15)
            r17 = r16
            oOOO0O0O.o000OO.OooO0oO r17 = (oOOO0O0O.o000OO.C1415OooO0oO) r17
            long r6 = r17.DxDJysLV5r()
            long r9 = r12.element
            boolean r6 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r6, r9)
            if (r6 == 0) goto L_0x010d
            goto L_0x0114
        L_0x010d:
            int r15 = r15 + 1
            r6 = 1
            r10 = 0
            goto L_0x00f6
        L_0x0112:
            r16 = 0
        L_0x0114:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r16)
            r6 = r16
            oOOO0O0O.o000OO.OooO0oO r6 = (oOOO0O0O.o000OO.C1415OooO0oO) r6
            boolean r7 = r6.OooO0OO()
            if (r7 == 0) goto L_0x0124
        L_0x0121:
            r10 = 0
            goto L_0x01ab
        L_0x0124:
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r6)
            if (r7 == 0) goto L_0x015a
            java.util.List r2 = r2.Wja3o2vx62()
            int r6 = r2.size()
            r7 = 0
        L_0x0133:
            if (r7 >= r6) goto L_0x0146
            java.lang.Object r9 = r2.get(r7)
            r10 = r9
            oOOO0O0O.o000OO.OooO0oO r10 = (oOOO0O0O.o000OO.C1415OooO0oO) r10
            boolean r10 = r10.R7N8DF4OVS()
            if (r10 == 0) goto L_0x0143
            goto L_0x0147
        L_0x0143:
            int r7 = r7 + 1
            goto L_0x0133
        L_0x0146:
            r9 = 0
        L_0x0147:
            oOOO0O0O.o000OO.OooO0oO r9 = (oOOO0O0O.o000OO.C1415OooO0oO) r9
            if (r9 != 0) goto L_0x014c
            goto L_0x0121
        L_0x014c:
            long r6 = r9.DxDJysLV5r()
            r12.element = r6
            r2 = r3
            r3 = r5
        L_0x0154:
            r5 = r11
            r11 = r12
        L_0x0156:
            r6 = 1
            r10 = 0
            goto L_0x00ce
        L_0x015a:
            long r9 = r6.BsUTWEAMAI()
            long r13 = r6.cWbN6pumKk()
            float r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r9)
            float r7 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r13)
            float r2 = r2 - r7
            float r2 = r2 + r3
            float r3 = java.lang.Math.abs(r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x0196
            androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r11.L$0 = r1
            r11.L$1 = r0
            r11.L$2 = r12
            r11.L$3 = r6
            r11.F$0 = r5
            r11.F$1 = r2
            r11.label = r8
            androidx.compose.ui.input.pointer.eyd3OXAZgV r0 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r0
            java.lang.Object r3 = r0.Wja3o2vx62(r3, r11)
            if (r3 != r4) goto L_0x018d
            return r4
        L_0x018d:
            r3 = r5
            r5 = r6
        L_0x018f:
            boolean r5 = r5.OooO0OO()
            if (r5 == 0) goto L_0x0154
            goto L_0x0121
        L_0x0196:
            float r3 = java.lang.Math.signum(r2)
            float r3 = r3 * r5
            float r2 = r2 - r3
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r2)
            r1.invoke(r6, r3)
            boolean r2 = r6.OooO0OO()
            if (r2 == 0) goto L_0x01ac
            r10 = r6
        L_0x01ab:
            return r10
        L_0x01ac:
            r3 = r5
            r5 = r11
            r11 = r12
            r2 = 0
            goto L_0x0156
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.OooOOOO.HISPj7KHQ7(oOOO0O0O.o000OO.Wja3o2vx62, long, int, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final float Wja3o2vx62(o00O0O o00o0o, int i) {
        C8255OooO0o0.OooOOO0(o00o0o, "$this$pointerSlop");
        return C1420OooOOo0.R7N8DF4OVS(i, C1420OooOOo0.Mouse) ? o00o0o.DxDJysLV5r() * mouseToTouchSlopRatio : o00o0o.DxDJysLV5r();
    }
}
