package androidx.compose.foundation.gestures;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {829, 867}, m = "awaitVerticalTouchSlopOrCancellation-jO51t88")
final class DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 extends ContinuationImpl {
    float F$0;
    float F$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;

    public DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1(C9872eyd3OXAZgV<? super DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v3, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX WARNING: type inference failed for: r10v7, types: [oOOO0O0O.o000OO.Wja3o2vx62] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0137  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = 1
            r2 = r20
            r0.result = r2
            int r3 = r0.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r4
            r0.label = r3
            int r5 = androidx.compose.foundation.gestures.BsUTWEAMAI.HISPj7KHQ7
            int r3 = r3 - r4
            r0.label = r3
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r3 == 0) goto L_0x013b
            r6 = 2
            if (r3 == r1) goto L_0x0040
            if (r3 != r6) goto L_0x0038
            float r3 = r0.F$1
            float r7 = r0.F$0
            java.lang.Object r8 = r0.L$3
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            java.lang.Object r9 = r0.L$2
            kotlin.jvm.internal.Ref$LongRef r9 = (kotlin.jvm.internal.Ref$LongRef) r9
            java.lang.Object r10 = r0.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r10 = (oOOO0O0O.o000OO.Wja3o2vx62) r10
            java.lang.Object r11 = r0.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            r5 = r6
            r6 = r10
            r10 = r0
            goto L_0x00fe
        L_0x0038:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0040:
            float r3 = r0.F$1
            float r7 = r0.F$0
            java.lang.Object r8 = r0.L$2
            kotlin.jvm.internal.Ref$LongRef r8 = (kotlin.jvm.internal.Ref$LongRef) r8
            java.lang.Object r9 = r0.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r9 = (oOOO0O0O.o000OO.Wja3o2vx62) r9
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            r11 = r10
            r10 = r0
            r18 = r9
            r9 = r8
            r8 = r18
        L_0x005a:
            oOOO0O0O.o000OO.OooO0O0 r2 = (oOOO0O0O.o000OO.OooO0O0) r2
            java.util.List r12 = r2.Wja3o2vx62()
            int r13 = r12.size()
            r14 = 0
            r15 = r14
        L_0x0066:
            if (r15 >= r13) goto L_0x0085
            java.lang.Object r16 = r12.get(r15)
            r17 = r16
            oOOO0O0O.o000OO.OooO0oO r17 = (oOOO0O0O.o000OO.C1415OooO0oO) r17
            long r5 = r17.DxDJysLV5r()
            r20 = r2
            long r1 = r9.element
            boolean r1 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r5, r1)
            if (r1 == 0) goto L_0x007f
            goto L_0x0089
        L_0x007f:
            r1 = 1
            int r15 = r15 + r1
            r2 = r20
            r6 = 2
            goto L_0x0066
        L_0x0085:
            r20 = r2
            r16 = 0
        L_0x0089:
            r1 = r16
            oOOO0O0O.o000OO.OooO0oO r1 = (oOOO0O0O.o000OO.C1415OooO0oO) r1
            if (r1 != 0) goto L_0x0092
        L_0x008f:
            r4 = 0
            goto L_0x0136
        L_0x0092:
            boolean r2 = r1.OooO0OO()
            if (r2 == 0) goto L_0x0099
            goto L_0x008f
        L_0x0099:
            boolean r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r1)
            if (r2 == 0) goto L_0x00c8
            java.util.List r1 = r20.Wja3o2vx62()
            int r2 = r1.size()
        L_0x00a7:
            if (r14 >= r2) goto L_0x00ba
            java.lang.Object r5 = r1.get(r14)
            r6 = r5
            oOOO0O0O.o000OO.OooO0oO r6 = (oOOO0O0O.o000OO.C1415OooO0oO) r6
            boolean r6 = r6.R7N8DF4OVS()
            if (r6 == 0) goto L_0x00b7
            goto L_0x00bb
        L_0x00b7:
            r5 = 1
            int r14 = r14 + r5
            goto L_0x00a7
        L_0x00ba:
            r5 = 0
        L_0x00bb:
            oOOO0O0O.o000OO.OooO0oO r5 = (oOOO0O0O.o000OO.C1415OooO0oO) r5
            if (r5 != 0) goto L_0x00c0
            goto L_0x008f
        L_0x00c0:
            long r1 = r5.DxDJysLV5r()
            r9.element = r1
            r5 = 2
            goto L_0x0120
        L_0x00c8:
            long r5 = r1.BsUTWEAMAI()
            long r12 = r1.cWbN6pumKk()
            float r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r5)
            float r5 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r12)
            float r2 = r2 - r5
            float r3 = r3 + r2
            float r2 = java.lang.Math.abs(r3)
            int r2 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r2 >= 0) goto L_0x0107
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r10.L$0 = r11
            r10.L$1 = r8
            r10.L$2 = r9
            r10.L$3 = r1
            r10.F$0 = r7
            r10.F$1 = r3
            r5 = 2
            r10.label = r5
            r6 = r8
            androidx.compose.ui.input.pointer.eyd3OXAZgV r6 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r6
            java.lang.Object r2 = r6.Wja3o2vx62(r2, r10)
            if (r2 != r4) goto L_0x00fd
            goto L_0x0136
        L_0x00fd:
            r8 = r1
        L_0x00fe:
            boolean r1 = r8.OooO0OO()
            if (r1 == 0) goto L_0x0105
            goto L_0x008f
        L_0x0105:
            r8 = r6
            goto L_0x0120
        L_0x0107:
            r5 = 2
            float r2 = java.lang.Math.signum(r3)
            float r2 = r2 * r7
            float r3 = r3 - r2
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r3)
            r11.invoke(r1, r2)
            boolean r2 = r1.OooO0OO()
            if (r2 == 0) goto L_0x011e
            r4 = r1
            goto L_0x0136
        L_0x011e:
            r1 = 0
            r3 = r1
        L_0x0120:
            r10.L$0 = r11
            r10.L$1 = r8
            r10.L$2 = r9
            r1 = 0
            r10.L$3 = r1
            r10.F$0 = r7
            r10.F$1 = r3
            r6 = 1
            r10.label = r6
            java.lang.Object r2 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r8).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r10)
            if (r2 != r4) goto L_0x0137
        L_0x0136:
            return r4
        L_0x0137:
            r1 = r6
            r6 = r5
            goto L_0x005a
        L_0x013b:
            r1 = 0
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
