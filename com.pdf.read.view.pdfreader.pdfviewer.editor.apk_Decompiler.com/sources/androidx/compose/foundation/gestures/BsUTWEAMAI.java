package androidx.compose.foundation.gestures;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.C1420OooOOo0;
import oOOO0O0O.o000OO.OooO0O0;
import oOOO0O0O.o000OO.OooO0o;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class BsUTWEAMAI {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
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
    /* JADX WARNING: type inference failed for: r11v8, types: [oOOO0O0O.o000OO.Wja3o2vx62] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00e9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x011c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object BsUTWEAMAI(oOOO0O0O.o000OO.Wja3o2vx62 r20, long r21, int r23, kotlin.jvm.functions.Function2 r24, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r25) {
        /*
            r0 = r21
            r2 = r25
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1
            if (r3 == 0) goto L_0x0017
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0017
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001c
        L_0x0017:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitVerticalPointerSlopOrCancellation$1
            r3.<init>(r2)
        L_0x001c:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 1
            r8 = 2
            r9 = 0
            if (r5 == 0) goto L_0x0073
            if (r5 == r6) goto L_0x0053
            if (r5 != r8) goto L_0x004b
            float r0 = r3.F$1
            float r1 = r3.F$0
            java.lang.Object r5 = r3.L$3
            oOOO0O0O.o000OO.OooO0oO r5 = (oOOO0O0O.o000OO.C1415OooO0oO) r5
            java.lang.Object r10 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r10 = (kotlin.jvm.internal.Ref$LongRef) r10
            java.lang.Object r11 = r3.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r11 = (oOOO0O0O.o000OO.Wja3o2vx62) r11
            java.lang.Object r12 = r3.L$0
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r2 = r0
            r7 = r8
            r0 = r11
            r11 = r10
            r10 = r3
            r3 = r1
            r1 = r12
            goto L_0x0167
        L_0x004b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0053:
            float r0 = r3.F$1
            float r1 = r3.F$0
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref$LongRef) r5
            java.lang.Object r10 = r3.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r10 = (oOOO0O0O.o000OO.Wja3o2vx62) r10
            java.lang.Object r11 = r3.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r18 = r3
            r3 = r0
            r0 = r10
            r10 = r18
            r19 = r5
            r5 = r1
            r1 = r11
            r11 = r19
            goto L_0x00c0
        L_0x0073:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r2 = r20
            androidx.compose.ui.input.pointer.eyd3OXAZgV r2 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r2
            androidx.compose.ui.input.pointer.DxDJysLV5r r5 = r2.o0000OO0
            oOOO0O0O.o000OO.OooO0O0 r5 = r5.currentEvent
            boolean r5 = OooO00o(r5, r0)
            if (r5 == 0) goto L_0x0088
            goto L_0x0189
        L_0x0088:
            androidx.compose.ui.input.pointer.DxDJysLV5r r2 = r2.o0000OO0
            oOOO0O0O.o0000Oo0.o00O0O r2 = r2.oo000o()
            r5 = r23
            float r2 = OooO0O0(r2, r5)
            kotlin.jvm.internal.Ref$LongRef r5 = new kotlin.jvm.internal.Ref$LongRef
            r5.<init>()
            r5.element = r0
            r0 = r20
            r1 = r24
            r10 = r5
            r5 = r3
            r3 = r2
            r2 = 0
        L_0x00a3:
            r5.L$0 = r1
            r5.L$1 = r0
            r5.L$2 = r10
            r5.L$3 = r9
            r5.F$0 = r3
            r5.F$1 = r2
            r5.label = r6
            java.lang.Object r11 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r0).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r5)
            if (r11 != r4) goto L_0x00b8
            return r4
        L_0x00b8:
            r18 = r3
            r3 = r2
            r2 = r11
            r11 = r10
            r10 = r5
            r5 = r18
        L_0x00c0:
            oOOO0O0O.o000OO.OooO0O0 r2 = (oOOO0O0O.o000OO.OooO0O0) r2
            java.util.List r12 = r2.Wja3o2vx62()
            int r13 = r12.size()
            r14 = 0
            r15 = r14
        L_0x00cc:
            if (r15 >= r13) goto L_0x00e9
            java.lang.Object r16 = r12.get(r15)
            r17 = r16
            oOOO0O0O.o000OO.OooO0oO r17 = (oOOO0O0O.o000OO.C1415OooO0oO) r17
            long r6 = r17.DxDJysLV5r()
            long r8 = r11.element
            boolean r6 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r6, r8)
            if (r6 == 0) goto L_0x00e3
            goto L_0x00eb
        L_0x00e3:
            int r15 = r15 + 1
            r6 = 1
            r8 = 2
            r9 = 0
            goto L_0x00cc
        L_0x00e9:
            r16 = 0
        L_0x00eb:
            r6 = r16
            oOOO0O0O.o000OO.OooO0oO r6 = (oOOO0O0O.o000OO.C1415OooO0oO) r6
            if (r6 != 0) goto L_0x00f4
        L_0x00f1:
            r9 = 0
            goto L_0x0189
        L_0x00f4:
            boolean r7 = r6.OooO0OO()
            if (r7 == 0) goto L_0x00fb
            goto L_0x00f1
        L_0x00fb:
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r6)
            if (r7 == 0) goto L_0x0131
            java.util.List r2 = r2.Wja3o2vx62()
            int r6 = r2.size()
        L_0x0109:
            if (r14 >= r6) goto L_0x011c
            java.lang.Object r7 = r2.get(r14)
            r8 = r7
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            boolean r8 = r8.R7N8DF4OVS()
            if (r8 == 0) goto L_0x0119
            goto L_0x011d
        L_0x0119:
            int r14 = r14 + 1
            goto L_0x0109
        L_0x011c:
            r7 = 0
        L_0x011d:
            oOOO0O0O.o000OO.OooO0oO r7 = (oOOO0O0O.o000OO.C1415OooO0oO) r7
            if (r7 != 0) goto L_0x0122
            goto L_0x00f1
        L_0x0122:
            long r6 = r7.DxDJysLV5r()
            r11.element = r6
            r2 = r3
            r3 = r5
            r5 = r10
            r10 = r11
            r6 = 1
            r8 = 2
        L_0x012e:
            r9 = 0
            goto L_0x00a3
        L_0x0131:
            long r7 = r6.BsUTWEAMAI()
            long r12 = r6.cWbN6pumKk()
            float r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r7)
            float r7 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r12)
            float r2 = r2 - r7
            float r2 = r2 + r3
            float r3 = java.lang.Math.abs(r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x0173
            androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r10.L$0 = r1
            r10.L$1 = r0
            r10.L$2 = r11
            r10.L$3 = r6
            r10.F$0 = r5
            r10.F$1 = r2
            r7 = 2
            r10.label = r7
            androidx.compose.ui.input.pointer.eyd3OXAZgV r0 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r0
            java.lang.Object r3 = r0.Wja3o2vx62(r3, r10)
            if (r3 != r4) goto L_0x0165
            return r4
        L_0x0165:
            r3 = r5
            r5 = r6
        L_0x0167:
            boolean r5 = r5.OooO0OO()
            if (r5 == 0) goto L_0x016e
            goto L_0x00f1
        L_0x016e:
            r8 = r7
            r5 = r10
            r10 = r11
        L_0x0171:
            r6 = 1
            goto L_0x012e
        L_0x0173:
            r7 = 2
            float r3 = java.lang.Math.signum(r2)
            float r3 = r3 * r5
            float r2 = r2 - r3
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r2)
            r1.invoke(r6, r3)
            boolean r2 = r6.OooO0OO()
            if (r2 == 0) goto L_0x018a
            r9 = r6
        L_0x0189:
            return r9
        L_0x018a:
            r3 = r5
            r8 = r7
            r5 = r10
            r10 = r11
            r2 = 0
            goto L_0x0171
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.BsUTWEAMAI.BsUTWEAMAI(oOOO0O0O.o000OO.Wja3o2vx62, long, int, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: oOOO0O0O.o000OO.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: oOOO0O0O.o000OO.Wja3o2vx62} */
    /* JADX WARNING: type inference failed for: r12v12, types: [oOOO0O0O.o000OO.Wja3o2vx62] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ae A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ee A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00df A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object DxDJysLV5r(oOOO0O0O.o000OO.Wja3o2vx62 r19, long r20, int r22, kotlin.jvm.functions.Function2 r23, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r24) {
        /*
            r0 = r20
            r2 = r24
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitPointerSlopOrCancellation$1
            if (r3 == 0) goto L_0x0017
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitPointerSlopOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitPointerSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0017
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001c
        L_0x0017:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitPointerSlopOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitPointerSlopOrCancellation$1
            r3.<init>(r2)
        L_0x001c:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 1
            r7 = 2
            r8 = 0
            if (r5 == 0) goto L_0x006b
            if (r5 == r6) goto L_0x004e
            if (r5 != r7) goto L_0x0046
            float r0 = r3.F$0
            long r9 = r3.J$0
            java.lang.Object r1 = r3.L$3
            oOOO0O0O.o000OO.OooO0oO r1 = (oOOO0O0O.o000OO.C1415OooO0oO) r1
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref$LongRef) r5
            java.lang.Object r11 = r3.L$1
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Object r12 = r3.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r12 = (oOOO0O0O.o000OO.Wja3o2vx62) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r2 = r0
            r0 = r12
            goto L_0x0184
        L_0x0046:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004e:
            float r0 = r3.F$0
            long r9 = r3.J$0
            java.lang.Object r1 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref$LongRef) r1
            java.lang.Object r5 = r3.L$1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            java.lang.Object r11 = r3.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r11 = (oOOO0O0O.o000OO.Wja3o2vx62) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r18 = r3
            r3 = r0
            r0 = r11
            r10 = r9
            r9 = r1
            r1 = r5
        L_0x0068:
            r5 = r18
            goto L_0x00b6
        L_0x006b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r2 = r19
            androidx.compose.ui.input.pointer.eyd3OXAZgV r2 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r2
            androidx.compose.ui.input.pointer.DxDJysLV5r r5 = r2.o0000OO0
            oOOO0O0O.o000OO.OooO0O0 r5 = r5.currentEvent
            boolean r5 = OooO00o(r5, r0)
            if (r5 == 0) goto L_0x007f
            return r8
        L_0x007f:
            long r9 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            androidx.compose.ui.input.pointer.DxDJysLV5r r2 = r2.o0000OO0
            oOOO0O0O.o0000Oo0.o00O0O r2 = r2.oo000o()
            r5 = r22
            float r2 = OooO0O0(r2, r5)
            kotlin.jvm.internal.Ref$LongRef r5 = new kotlin.jvm.internal.Ref$LongRef
            r5.<init>()
            r5.element = r0
            r0 = r19
            r1 = r23
        L_0x009a:
            r3.L$0 = r0
            r3.L$1 = r1
            r3.L$2 = r5
            r3.L$3 = r8
            r3.J$0 = r9
            r3.F$0 = r2
            r3.label = r6
            java.lang.Object r11 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r0).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r3)
            if (r11 != r4) goto L_0x00af
            return r4
        L_0x00af:
            r18 = r3
            r3 = r2
            r2 = r11
            r10 = r9
            r9 = r5
            goto L_0x0068
        L_0x00b6:
            oOOO0O0O.o000OO.OooO0O0 r2 = (oOOO0O0O.o000OO.OooO0O0) r2
            java.util.List r12 = r2.Wja3o2vx62()
            int r13 = r12.size()
            r15 = 0
        L_0x00c1:
            if (r15 >= r13) goto L_0x00df
            java.lang.Object r16 = r12.get(r15)
            r17 = r16
            oOOO0O0O.o000OO.OooO0oO r17 = (oOOO0O0O.o000OO.C1415OooO0oO) r17
            long r6 = r17.DxDJysLV5r()
            r17 = r15
            long r14 = r9.element
            boolean r6 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r6, r14)
            if (r6 == 0) goto L_0x00da
            goto L_0x00e1
        L_0x00da:
            int r15 = r17 + 1
            r6 = 1
            r7 = 2
            goto L_0x00c1
        L_0x00df:
            r16 = r8
        L_0x00e1:
            r6 = r16
            oOOO0O0O.o000OO.OooO0oO r6 = (oOOO0O0O.o000OO.C1415OooO0oO) r6
            if (r6 != 0) goto L_0x00e8
            return r8
        L_0x00e8:
            boolean r7 = r6.OooO0OO()
            if (r7 == 0) goto L_0x00ef
            return r8
        L_0x00ef:
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r6)
            if (r7 == 0) goto L_0x0125
            java.util.List r2 = r2.Wja3o2vx62()
            int r6 = r2.size()
            r14 = 0
        L_0x00fe:
            if (r14 >= r6) goto L_0x0111
            java.lang.Object r7 = r2.get(r14)
            r12 = r7
            oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
            boolean r12 = r12.R7N8DF4OVS()
            if (r12 == 0) goto L_0x010e
            goto L_0x0112
        L_0x010e:
            int r14 = r14 + 1
            goto L_0x00fe
        L_0x0111:
            r7 = r8
        L_0x0112:
            oOOO0O0O.o000OO.OooO0oO r7 = (oOOO0O0O.o000OO.C1415OooO0oO) r7
            if (r7 != 0) goto L_0x0117
            return r8
        L_0x0117:
            long r6 = r7.DxDJysLV5r()
            r9.element = r6
            r2 = r3
            r3 = r5
            r5 = r9
            r9 = r10
            r6 = 1
            r7 = 2
            goto L_0x009a
        L_0x0125:
            r2 = 0
            long r12 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooO0O(r6, r2)
            long r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.OyIbF7L6XB(r10, r12)
            float r7 = oOOO0O0O.o00000OO.eyd3OXAZgV.BsUTWEAMAI(r10)
            int r12 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r12 < 0) goto L_0x0160
            float r12 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r10)
            float r12 = r12 / r7
            float r13 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r10)
            float r13 = r13 / r7
            long r12 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(r12, r13)
            long r12 = oOOO0O0O.o00000OO.eyd3OXAZgV.OooO00o(r12, r3)
            long r12 = oOOO0O0O.o00000OO.eyd3OXAZgV.SJowARcXwM(r10, r12)
            oOOO0O0O.o00000OO.eyd3OXAZgV r7 = new oOOO0O0O.o00000OO.eyd3OXAZgV
            r7.<init>(r12)
            r1.invoke(r6, r7)
            boolean r7 = r6.OooO0OO()
            if (r7 == 0) goto L_0x015c
            r14 = 1
            goto L_0x0161
        L_0x015c:
            long r10 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
        L_0x0160:
            r14 = r2
        L_0x0161:
            if (r14 == 0) goto L_0x0164
            return r6
        L_0x0164:
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r5.L$0 = r0
            r5.L$1 = r1
            r5.L$2 = r9
            r5.L$3 = r6
            r5.J$0 = r10
            r5.F$0 = r3
            r7 = 2
            r5.label = r7
            androidx.compose.ui.input.pointer.eyd3OXAZgV r0 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r0
            java.lang.Object r2 = r0.Wja3o2vx62(r2, r5)
            if (r2 != r4) goto L_0x017e
            return r4
        L_0x017e:
            r2 = r3
            r3 = r5
            r5 = r9
            r9 = r10
            r11 = r1
            r1 = r6
        L_0x0184:
            boolean r1 = r1.OooO0OO()
            if (r1 == 0) goto L_0x018b
            return r8
        L_0x018b:
            r1 = r11
            r6 = 1
            goto L_0x009a
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.BsUTWEAMAI.DxDJysLV5r(oOOO0O0O.o000OO.Wja3o2vx62, long, int, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(oOOO0O0O.o000OO.OooOOOO r8, T r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            boolean r0 = r10 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1 r0 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1 r0 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$1
            r0.<init>(r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r4) goto L_0x0030
            java.lang.Object r8 = r0.L$1
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref$ObjectRef) r8
            java.lang.Object r9 = r0.L$0
            oOOO0O0O.o000OO.OooO0oO r9 = (oOOO0O0O.o000OO.C1415OooO0oO) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ TimeoutCancellationException -> 0x0062 }
            goto L_0x005f
        L_0x0030:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0038:
            kotlin.jvm.internal.Ref$ObjectRef r10 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOOOO(r10)
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            r2.element = r9
            androidx.compose.ui.input.pointer.DxDJysLV5r r8 = (androidx.compose.ui.input.pointer.DxDJysLV5r) r8
            oOOO0O0O.o0000Oo0.o00O0O r5 = r8.oo000o()
            long r5 = r5.Wja3o2vx62()
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2 r7 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitLongPressOrCancellation$2     // Catch:{ TimeoutCancellationException -> 0x0061 }
            r7.<init>(r8, r2, r10, r3)     // Catch:{ TimeoutCancellationException -> 0x0061 }
            r0.L$0 = r9     // Catch:{ TimeoutCancellationException -> 0x0061 }
            r0.L$1 = r10     // Catch:{ TimeoutCancellationException -> 0x0061 }
            r0.label = r4     // Catch:{ TimeoutCancellationException -> 0x0061 }
            java.lang.Object r8 = kotlinx.coroutines.HISPj7KHQ7.OooO0o0(r5, r7, r0)     // Catch:{ TimeoutCancellationException -> 0x0061 }
            if (r8 != r1) goto L_0x005f
            goto L_0x006b
        L_0x005f:
            r1 = r3
            goto L_0x006b
        L_0x0061:
            r8 = r10
        L_0x0062:
            T r8 = r8.element
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            if (r8 != 0) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r9 = r8
        L_0x006a:
            r1 = r9
        L_0x006b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.BsUTWEAMAI.HISPj7KHQ7(oOOO0O0O.o000OO.OooOOOO, oOOO0O0O.o000OO.OooO0oO, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final boolean OooO00o(OooO0O0 oooO0O0, long j) {
        Object obj;
        List Wja3o2vx62 = oooO0O0.Wja3o2vx62();
        int size = Wja3o2vx62.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = Wja3o2vx62.get(i);
            if (OooO0o.HISPj7KHQ7(((C1415OooO0oO) obj).DxDJysLV5r(), j)) {
                break;
            }
            i++;
        }
        C1415OooO0oO oooO0oO = (C1415OooO0oO) obj;
        if (oooO0oO != null && oooO0oO.R7N8DF4OVS()) {
            z = true;
        }
        return true ^ z;
    }

    public static final float OooO0O0(o00O0O o00o0o, int i) {
        C8255OooO0o0.OooOOO0(o00o0o, "$this$pointerSlop");
        return C1420OooOOo0.R7N8DF4OVS(i, C1420OooOOo0.Wja3o2vx62()) ? o00o0o.DxDJysLV5r() * mouseToTouchSlopRatio : o00o0o.DxDJysLV5r();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v0, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f2, code lost:
        if ((r10 ^ 1) != 0) goto L_0x00f4;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00ac A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooO0OO(oOOO0O0O.o000OO.Wja3o2vx62 r17, long r18, kotlin.jvm.functions.Function1 r20, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r21) {
        /*
            r0 = r21
            boolean r1 = r0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1
            if (r1 == 0) goto L_0x0015
            r1 = r0
            androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1 r1 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x001a
        L_0x0015:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1 r1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$verticalDrag$1
            r1.<init>(r0)
        L_0x001a:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L_0x0047
            if (r3 != r4) goto L_0x003f
            java.lang.Object r3 = r1.L$3
            kotlin.jvm.internal.Ref$LongRef r3 = (kotlin.jvm.internal.Ref$LongRef) r3
            java.lang.Object r5 = r1.L$2
            oOOO0O0O.o000OO.Wja3o2vx62 r5 = (oOOO0O0O.o000OO.Wja3o2vx62) r5
            java.lang.Object r6 = r1.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r6 = (oOOO0O0O.o000OO.Wja3o2vx62) r6
            java.lang.Object r7 = r1.L$0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r16 = r3
            r3 = r1
            r1 = r7
            r7 = r16
            goto L_0x0083
        L_0x003f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0047:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r0 = r17
            androidx.compose.ui.input.pointer.eyd3OXAZgV r0 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r0
            androidx.compose.ui.input.pointer.DxDJysLV5r r0 = r0.o0000OO0
            oOOO0O0O.o000OO.OooO0O0 r0 = r0.currentEvent
            r5 = r18
            boolean r0 = OooO00o(r0, r5)
            if (r0 == 0) goto L_0x0060
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x010b
        L_0x0060:
            r0 = r17
            r3 = r1
            r1 = r20
        L_0x0065:
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            r7.element = r5
            r5 = r0
        L_0x006d:
            r3.L$0 = r1
            r3.L$1 = r0
            r3.L$2 = r5
            r3.L$3 = r7
            r3.label = r4
            java.lang.Object r6 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r5).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r3)
            if (r6 != r2) goto L_0x007e
            return r2
        L_0x007e:
            r16 = r6
            r6 = r0
            r0 = r16
        L_0x0083:
            oOOO0O0O.o000OO.OooO0O0 r0 = (oOOO0O0O.o000OO.OooO0O0) r0
            java.util.List r8 = r0.Wja3o2vx62()
            int r9 = r8.size()
            r10 = 0
            r11 = r10
        L_0x008f:
            if (r11 >= r9) goto L_0x00ac
            java.lang.Object r13 = r8.get(r11)
            r14 = r13
            oOOO0O0O.o000OO.OooO0oO r14 = (oOOO0O0O.o000OO.C1415OooO0oO) r14
            long r14 = r14.DxDJysLV5r()
            r18 = r13
            long r12 = r7.element
            boolean r12 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r14, r12)
            if (r12 == 0) goto L_0x00a9
            r13 = r18
            goto L_0x00ad
        L_0x00a9:
            int r11 = r11 + 1
            goto L_0x008f
        L_0x00ac:
            r13 = 0
        L_0x00ad:
            oOOO0O0O.o000OO.OooO0oO r13 = (oOOO0O0O.o000OO.C1415OooO0oO) r13
            if (r13 != 0) goto L_0x00b3
            r12 = 0
            goto L_0x00f5
        L_0x00b3:
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r13)
            if (r8 == 0) goto L_0x00e2
            java.util.List r0 = r0.Wja3o2vx62()
            int r8 = r0.size()
        L_0x00c1:
            if (r10 >= r8) goto L_0x00d5
            java.lang.Object r9 = r0.get(r10)
            r11 = r9
            oOOO0O0O.o000OO.OooO0oO r11 = (oOOO0O0O.o000OO.C1415OooO0oO) r11
            boolean r11 = r11.R7N8DF4OVS()
            if (r11 == 0) goto L_0x00d2
            r12 = r9
            goto L_0x00d6
        L_0x00d2:
            int r10 = r10 + 1
            goto L_0x00c1
        L_0x00d5:
            r12 = 0
        L_0x00d6:
            oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
            if (r12 != 0) goto L_0x00db
            goto L_0x00f4
        L_0x00db:
            long r8 = r12.DxDJysLV5r()
            r7.element = r8
            goto L_0x0117
        L_0x00e2:
            long r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooO0O(r13, r4)
            float r0 = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(r8)
            r8 = 0
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 != 0) goto L_0x00f0
            r10 = r4
        L_0x00f0:
            r0 = r10 ^ 1
            if (r0 == 0) goto L_0x0117
        L_0x00f4:
            r12 = r13
        L_0x00f5:
            if (r12 != 0) goto L_0x00fa
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x010b
        L_0x00fa:
            boolean r0 = r12.OooO0OO()
            if (r0 == 0) goto L_0x0103
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x010b
        L_0x0103:
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r12)
            if (r0 == 0) goto L_0x010c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
        L_0x010b:
            return r0
        L_0x010c:
            r1.invoke(r12)
            long r7 = r12.DxDJysLV5r()
            r0 = r6
            r5 = r7
            goto L_0x0065
        L_0x0117:
            r0 = r6
            goto L_0x006d
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.BsUTWEAMAI.OooO0OO(oOOO0O0O.o000OO.Wja3o2vx62, long, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v0, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v1, resolved type: oOOO0O0O.o000OO.OooO0oO} */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00f2, code lost:
        if ((r10 ^ 1) != 0) goto L_0x00f4;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00ac A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OyIbF7L6XB(oOOO0O0O.o000OO.Wja3o2vx62 r17, long r18, kotlin.jvm.functions.Function1 r20, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r21) {
        /*
            r0 = r21
            boolean r1 = r0 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1
            if (r1 == 0) goto L_0x0015
            r1 = r0
            androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1 r1 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x001a
        L_0x0015:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1 r1 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$horizontalDrag$1
            r1.<init>(r0)
        L_0x001a:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L_0x0047
            if (r3 != r4) goto L_0x003f
            java.lang.Object r3 = r1.L$3
            kotlin.jvm.internal.Ref$LongRef r3 = (kotlin.jvm.internal.Ref$LongRef) r3
            java.lang.Object r5 = r1.L$2
            oOOO0O0O.o000OO.Wja3o2vx62 r5 = (oOOO0O0O.o000OO.Wja3o2vx62) r5
            java.lang.Object r6 = r1.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r6 = (oOOO0O0O.o000OO.Wja3o2vx62) r6
            java.lang.Object r7 = r1.L$0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r16 = r3
            r3 = r1
            r1 = r7
            r7 = r16
            goto L_0x0083
        L_0x003f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0047:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            r0 = r17
            androidx.compose.ui.input.pointer.eyd3OXAZgV r0 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r0
            androidx.compose.ui.input.pointer.DxDJysLV5r r0 = r0.o0000OO0
            oOOO0O0O.o000OO.OooO0O0 r0 = r0.currentEvent
            r5 = r18
            boolean r0 = OooO00o(r0, r5)
            if (r0 == 0) goto L_0x0060
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x010b
        L_0x0060:
            r0 = r17
            r3 = r1
            r1 = r20
        L_0x0065:
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            r7.element = r5
            r5 = r0
        L_0x006d:
            r3.L$0 = r1
            r3.L$1 = r0
            r3.L$2 = r5
            r3.L$3 = r7
            r3.label = r4
            java.lang.Object r6 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r5).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r3)
            if (r6 != r2) goto L_0x007e
            return r2
        L_0x007e:
            r16 = r6
            r6 = r0
            r0 = r16
        L_0x0083:
            oOOO0O0O.o000OO.OooO0O0 r0 = (oOOO0O0O.o000OO.OooO0O0) r0
            java.util.List r8 = r0.Wja3o2vx62()
            int r9 = r8.size()
            r10 = 0
            r11 = r10
        L_0x008f:
            if (r11 >= r9) goto L_0x00ac
            java.lang.Object r13 = r8.get(r11)
            r14 = r13
            oOOO0O0O.o000OO.OooO0oO r14 = (oOOO0O0O.o000OO.C1415OooO0oO) r14
            long r14 = r14.DxDJysLV5r()
            r18 = r13
            long r12 = r7.element
            boolean r12 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r14, r12)
            if (r12 == 0) goto L_0x00a9
            r13 = r18
            goto L_0x00ad
        L_0x00a9:
            int r11 = r11 + 1
            goto L_0x008f
        L_0x00ac:
            r13 = 0
        L_0x00ad:
            oOOO0O0O.o000OO.OooO0oO r13 = (oOOO0O0O.o000OO.C1415OooO0oO) r13
            if (r13 != 0) goto L_0x00b3
            r12 = 0
            goto L_0x00f5
        L_0x00b3:
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r13)
            if (r8 == 0) goto L_0x00e2
            java.util.List r0 = r0.Wja3o2vx62()
            int r8 = r0.size()
        L_0x00c1:
            if (r10 >= r8) goto L_0x00d5
            java.lang.Object r9 = r0.get(r10)
            r11 = r9
            oOOO0O0O.o000OO.OooO0oO r11 = (oOOO0O0O.o000OO.C1415OooO0oO) r11
            boolean r11 = r11.R7N8DF4OVS()
            if (r11 == 0) goto L_0x00d2
            r12 = r9
            goto L_0x00d6
        L_0x00d2:
            int r10 = r10 + 1
            goto L_0x00c1
        L_0x00d5:
            r12 = 0
        L_0x00d6:
            oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
            if (r12 != 0) goto L_0x00db
            goto L_0x00f4
        L_0x00db:
            long r8 = r12.DxDJysLV5r()
            r7.element = r8
            goto L_0x0117
        L_0x00e2:
            long r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooO0O(r13, r4)
            float r0 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r8)
            r8 = 0
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 != 0) goto L_0x00f0
            r10 = r4
        L_0x00f0:
            r0 = r10 ^ 1
            if (r0 == 0) goto L_0x0117
        L_0x00f4:
            r12 = r13
        L_0x00f5:
            if (r12 != 0) goto L_0x00fa
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x010b
        L_0x00fa:
            boolean r0 = r12.OooO0OO()
            if (r0 == 0) goto L_0x0103
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L_0x010b
        L_0x0103:
            boolean r0 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r12)
            if (r0 == 0) goto L_0x010c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
        L_0x010b:
            return r0
        L_0x010c:
            r1.invoke(r12)
            long r7 = r12.DxDJysLV5r()
            r0 = r6
            r5 = r7
            goto L_0x0065
        L_0x0117:
            r0 = r6
            goto L_0x006d
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.BsUTWEAMAI.OyIbF7L6XB(oOOO0O0O.o000OO.Wja3o2vx62, long, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object R7N8DF4OVS(OooOOOO oooOOOO, Function1 function1, Function0 function0, Function0 function02, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO00o = cWbN6pumKk.OooO00o(oooOOOO, new DragGestureDetectorKt$detectDragGestures$5(function1, function2, function02, function0, (C9872eyd3OXAZgV<? super DragGestureDetectorKt$detectDragGestures$5>) null), eyd3oxazgv);
        return OooO00o == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO00o : Unit.INSTANCE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0048 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object SJowARcXwM(oOOO0O0O.o000OO.Wja3o2vx62 r4, long r5, kotlin.jvm.functions.Function1 r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1 r0 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$drag$1
            r0.<init>(r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r5 = r0.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r5 = (oOOO0O0O.o000OO.Wja3o2vx62) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r7 = r4
            r4 = r5
            goto L_0x0049
        L_0x0031:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0039:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
        L_0x003c:
            r0.L$0 = r4
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r8 = Wja3o2vx62(r4, r5, r0)
            if (r8 != r1) goto L_0x0049
            return r1
        L_0x0049:
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            if (r8 != 0) goto L_0x0050
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L_0x0050:
            boolean r5 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r8)
            if (r5 == 0) goto L_0x0059
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L_0x0059:
            r7.invoke(r8)
            long r5 = r8.DxDJysLV5r()
            goto L_0x003c
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.BsUTWEAMAI.SJowARcXwM(oOOO0O0O.o000OO.Wja3o2vx62, long, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d7, code lost:
        if ((!oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooO0O(r11, true), oOOO0O0O.o00000OO.eyd3OXAZgV.Zero)) != false) goto L_0x00d9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0095 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(oOOO0O0O.o000OO.Wja3o2vx62 r17, long r18, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r20) {
        /*
            r0 = r18
            r2 = r20
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1
            if (r3 == 0) goto L_0x0017
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0017
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001c
        L_0x0017:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitDragOrCancellation$1
            r3.<init>(r2)
        L_0x001c:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L_0x0041
            if (r5 != r6) goto L_0x0039
            java.lang.Object r0 = r3.L$1
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref$LongRef) r0
            java.lang.Object r1 = r3.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r16 = r1
            r1 = r0
            r0 = r16
            goto L_0x0070
        L_0x0039:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r2 = r17
            androidx.compose.ui.input.pointer.eyd3OXAZgV r2 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r2
            androidx.compose.ui.input.pointer.DxDJysLV5r r2 = r2.o0000OO0
            oOOO0O0O.o000OO.OooO0O0 r2 = r2.currentEvent
            boolean r2 = OooO00o(r2, r0)
            if (r2 == 0) goto L_0x0055
            return r7
        L_0x0055:
            kotlin.jvm.internal.Ref$LongRef r2 = new kotlin.jvm.internal.Ref$LongRef
            r2.<init>()
            r2.element = r0
            r0 = r17
        L_0x005e:
            r3.L$0 = r0
            r3.L$1 = r2
            r3.label = r6
            java.lang.Object r1 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r0).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r3)
            if (r1 != r4) goto L_0x006b
            return r4
        L_0x006b:
            r16 = r2
            r2 = r1
            r1 = r16
        L_0x0070:
            oOOO0O0O.o000OO.OooO0O0 r2 = (oOOO0O0O.o000OO.OooO0O0) r2
            java.util.List r5 = r2.Wja3o2vx62()
            int r8 = r5.size()
            r9 = 0
            r10 = r9
        L_0x007c:
            if (r10 >= r8) goto L_0x0095
            java.lang.Object r11 = r5.get(r10)
            r12 = r11
            oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
            long r12 = r12.DxDJysLV5r()
            long r14 = r1.element
            boolean r12 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r12, r14)
            if (r12 == 0) goto L_0x0092
            goto L_0x0096
        L_0x0092:
            int r10 = r10 + 1
            goto L_0x007c
        L_0x0095:
            r11 = r7
        L_0x0096:
            oOOO0O0O.o000OO.OooO0oO r11 = (oOOO0O0O.o000OO.C1415OooO0oO) r11
            if (r11 != 0) goto L_0x009c
            r11 = r7
            goto L_0x00d9
        L_0x009c:
            boolean r5 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r11)
            if (r5 == 0) goto L_0x00ca
            java.util.List r2 = r2.Wja3o2vx62()
            int r5 = r2.size()
        L_0x00aa:
            if (r9 >= r5) goto L_0x00bd
            java.lang.Object r8 = r2.get(r9)
            r10 = r8
            oOOO0O0O.o000OO.OooO0oO r10 = (oOOO0O0O.o000OO.C1415OooO0oO) r10
            boolean r10 = r10.R7N8DF4OVS()
            if (r10 == 0) goto L_0x00ba
            goto L_0x00be
        L_0x00ba:
            int r9 = r9 + 1
            goto L_0x00aa
        L_0x00bd:
            r8 = r7
        L_0x00be:
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            if (r8 != 0) goto L_0x00c3
            goto L_0x00d9
        L_0x00c3:
            long r8 = r8.DxDJysLV5r()
            r1.element = r8
            goto L_0x00e3
        L_0x00ca:
            long r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooO0O(r11, r6)
            long r12 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            boolean r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(r8, r12)
            r2 = r2 ^ r6
            if (r2 == 0) goto L_0x00e3
        L_0x00d9:
            if (r11 == 0) goto L_0x00e2
            boolean r0 = r11.OooO0OO()
            if (r0 != 0) goto L_0x00e2
            r7 = r11
        L_0x00e2:
            return r7
        L_0x00e3:
            r2 = r1
            goto L_0x005e
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.BsUTWEAMAI.Wja3o2vx62(oOOO0O0O.o000OO.Wja3o2vx62, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object cWbN6pumKk(OooOOOO oooOOOO, Function1 function1, Function0 function0, Function0 function02, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO00o = cWbN6pumKk.OooO00o(oooOOOO, new DragGestureDetectorKt$detectDragGesturesAfterLongPress$5(function1, function02, function0, function2, (C9872eyd3OXAZgV<? super DragGestureDetectorKt$detectDragGesturesAfterLongPress$5>) null), eyd3oxazgv);
        return OooO00o == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO00o : Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: androidx.compose.ui.input.pointer.eyd3OXAZgV} */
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
    /* JADX WARNING: type inference failed for: r11v8, types: [oOOO0O0O.o000OO.Wja3o2vx62] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x010b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0165  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00e9 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x011c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object eyd3OXAZgV(oOOO0O0O.o000OO.Wja3o2vx62 r20, long r21, int r23, kotlin.jvm.functions.Function2 r24, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r25) {
        /*
            r0 = r21
            r2 = r25
            boolean r3 = r2 instanceof androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1
            if (r3 == 0) goto L_0x0017
            r3 = r2
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = (androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0017
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001c
        L_0x0017:
            androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 r3 = new androidx.compose.foundation.gestures.DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1
            r3.<init>(r2)
        L_0x001c:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 1
            r8 = 2
            r9 = 0
            if (r5 == 0) goto L_0x0073
            if (r5 == r6) goto L_0x0053
            if (r5 != r8) goto L_0x004b
            float r0 = r3.F$1
            float r1 = r3.F$0
            java.lang.Object r5 = r3.L$3
            oOOO0O0O.o000OO.OooO0oO r5 = (oOOO0O0O.o000OO.C1415OooO0oO) r5
            java.lang.Object r10 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r10 = (kotlin.jvm.internal.Ref$LongRef) r10
            java.lang.Object r11 = r3.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r11 = (oOOO0O0O.o000OO.Wja3o2vx62) r11
            java.lang.Object r12 = r3.L$0
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r2 = r0
            r7 = r8
            r0 = r11
            r11 = r10
            r10 = r3
            r3 = r1
            r1 = r12
            goto L_0x0167
        L_0x004b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0053:
            float r0 = r3.F$1
            float r1 = r3.F$0
            java.lang.Object r5 = r3.L$2
            kotlin.jvm.internal.Ref$LongRef r5 = (kotlin.jvm.internal.Ref$LongRef) r5
            java.lang.Object r10 = r3.L$1
            oOOO0O0O.o000OO.Wja3o2vx62 r10 = (oOOO0O0O.o000OO.Wja3o2vx62) r10
            java.lang.Object r11 = r3.L$0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r18 = r3
            r3 = r0
            r0 = r10
            r10 = r18
            r19 = r5
            r5 = r1
            r1 = r11
            r11 = r19
            goto L_0x00c0
        L_0x0073:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            r2 = r20
            androidx.compose.ui.input.pointer.eyd3OXAZgV r2 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r2
            androidx.compose.ui.input.pointer.DxDJysLV5r r5 = r2.o0000OO0
            oOOO0O0O.o000OO.OooO0O0 r5 = r5.currentEvent
            boolean r5 = OooO00o(r5, r0)
            if (r5 == 0) goto L_0x0088
            goto L_0x0189
        L_0x0088:
            androidx.compose.ui.input.pointer.DxDJysLV5r r2 = r2.o0000OO0
            oOOO0O0O.o0000Oo0.o00O0O r2 = r2.oo000o()
            r5 = r23
            float r2 = OooO0O0(r2, r5)
            kotlin.jvm.internal.Ref$LongRef r5 = new kotlin.jvm.internal.Ref$LongRef
            r5.<init>()
            r5.element = r0
            r0 = r20
            r1 = r24
            r10 = r5
            r5 = r3
            r3 = r2
            r2 = 0
        L_0x00a3:
            r5.L$0 = r1
            r5.L$1 = r0
            r5.L$2 = r10
            r5.L$3 = r9
            r5.F$0 = r3
            r5.F$1 = r2
            r5.label = r6
            java.lang.Object r11 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r0).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r5)
            if (r11 != r4) goto L_0x00b8
            return r4
        L_0x00b8:
            r18 = r3
            r3 = r2
            r2 = r11
            r11 = r10
            r10 = r5
            r5 = r18
        L_0x00c0:
            oOOO0O0O.o000OO.OooO0O0 r2 = (oOOO0O0O.o000OO.OooO0O0) r2
            java.util.List r12 = r2.Wja3o2vx62()
            int r13 = r12.size()
            r14 = 0
            r15 = r14
        L_0x00cc:
            if (r15 >= r13) goto L_0x00e9
            java.lang.Object r16 = r12.get(r15)
            r17 = r16
            oOOO0O0O.o000OO.OooO0oO r17 = (oOOO0O0O.o000OO.C1415OooO0oO) r17
            long r6 = r17.DxDJysLV5r()
            long r8 = r11.element
            boolean r6 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r6, r8)
            if (r6 == 0) goto L_0x00e3
            goto L_0x00eb
        L_0x00e3:
            int r15 = r15 + 1
            r6 = 1
            r8 = 2
            r9 = 0
            goto L_0x00cc
        L_0x00e9:
            r16 = 0
        L_0x00eb:
            r6 = r16
            oOOO0O0O.o000OO.OooO0oO r6 = (oOOO0O0O.o000OO.C1415OooO0oO) r6
            if (r6 != 0) goto L_0x00f4
        L_0x00f1:
            r9 = 0
            goto L_0x0189
        L_0x00f4:
            boolean r7 = r6.OooO0OO()
            if (r7 == 0) goto L_0x00fb
            goto L_0x00f1
        L_0x00fb:
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO(r6)
            if (r7 == 0) goto L_0x0131
            java.util.List r2 = r2.Wja3o2vx62()
            int r6 = r2.size()
        L_0x0109:
            if (r14 >= r6) goto L_0x011c
            java.lang.Object r7 = r2.get(r14)
            r8 = r7
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            boolean r8 = r8.R7N8DF4OVS()
            if (r8 == 0) goto L_0x0119
            goto L_0x011d
        L_0x0119:
            int r14 = r14 + 1
            goto L_0x0109
        L_0x011c:
            r7 = 0
        L_0x011d:
            oOOO0O0O.o000OO.OooO0oO r7 = (oOOO0O0O.o000OO.C1415OooO0oO) r7
            if (r7 != 0) goto L_0x0122
            goto L_0x00f1
        L_0x0122:
            long r6 = r7.DxDJysLV5r()
            r11.element = r6
            r2 = r3
            r3 = r5
            r5 = r10
            r10 = r11
            r6 = 1
            r8 = 2
        L_0x012e:
            r9 = 0
            goto L_0x00a3
        L_0x0131:
            long r7 = r6.BsUTWEAMAI()
            long r12 = r6.cWbN6pumKk()
            float r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r7)
            float r7 = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(r12)
            float r2 = r2 - r7
            float r2 = r2 + r3
            float r3 = java.lang.Math.abs(r2)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x0173
            androidx.compose.ui.input.pointer.PointerEventPass r3 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r10.L$0 = r1
            r10.L$1 = r0
            r10.L$2 = r11
            r10.L$3 = r6
            r10.F$0 = r5
            r10.F$1 = r2
            r7 = 2
            r10.label = r7
            androidx.compose.ui.input.pointer.eyd3OXAZgV r0 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r0
            java.lang.Object r3 = r0.Wja3o2vx62(r3, r10)
            if (r3 != r4) goto L_0x0165
            return r4
        L_0x0165:
            r3 = r5
            r5 = r6
        L_0x0167:
            boolean r5 = r5.OooO0OO()
            if (r5 == 0) goto L_0x016e
            goto L_0x00f1
        L_0x016e:
            r8 = r7
            r5 = r10
            r10 = r11
        L_0x0171:
            r6 = 1
            goto L_0x012e
        L_0x0173:
            r7 = 2
            float r3 = java.lang.Math.signum(r2)
            float r3 = r3 * r5
            float r2 = r2 - r3
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r2)
            r1.invoke(r6, r3)
            boolean r2 = r6.OooO0OO()
            if (r2 == 0) goto L_0x018a
            r9 = r6
        L_0x0189:
            return r9
        L_0x018a:
            r3 = r5
            r8 = r7
            r5 = r10
            r10 = r11
            r2 = 0
            goto L_0x0171
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.BsUTWEAMAI.eyd3OXAZgV(oOOO0O0O.o000OO.Wja3o2vx62, long, int, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
