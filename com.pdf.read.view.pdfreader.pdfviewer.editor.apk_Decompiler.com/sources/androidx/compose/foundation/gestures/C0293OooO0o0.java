package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.OooooO0.C0915OooO0oO;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o000OO.Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: androidx.compose.foundation.gestures.OooO0o0  reason: case insensitive filesystem */
public abstract class C0293OooO0o0 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final Function3<C0915OooO0oO, eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> NoPressGesture = new TapGestureDetectorKt$NoPressGesture$1((C9872eyd3OXAZgV<? super TapGestureDetectorKt$NoPressGesture$1>) null);

    public static final Object BsUTWEAMAI(OooOOOO oooOOOO, Function3 function3, Function1 function1, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO00o = cWbN6pumKk.OooO00o(oooOOOO, new TapGestureDetectorKt$detectTapAndPress$2(new OyIbF7L6XB(oooOOOO), function3, function1, (C9872eyd3OXAZgV<? super TapGestureDetectorKt$detectTapAndPress$2>) null), eyd3oxazgv);
        return OooO00o == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO00o : Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0076 A[SYNTHETIC] */
    public static final java.lang.Object DxDJysLV5r(oOOO0O0O.o000OO.Wja3o2vx62 r9, androidx.compose.ui.input.pointer.PointerEventPass r10, boolean r11, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r12) {
        /*
            boolean r0 = r12 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1
            if (r0 == 0) goto L_0x0013
            r0 = r12
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitFirstDownOnPass$1
            r0.<init>(r12)
        L_0x0018:
            java.lang.Object r12 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            boolean r9 = r0.Z$0
            java.lang.Object r10 = r0.L$1
            androidx.compose.ui.input.pointer.PointerEventPass r10 = (androidx.compose.ui.input.pointer.PointerEventPass) r10
            java.lang.Object r11 = r0.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r11 = (oOOO0O0O.o000OO.Wja3o2vx62) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            r8 = r11
            r11 = r9
            r9 = r8
            goto L_0x0050
        L_0x0034:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
        L_0x003f:
            r0.L$0 = r9
            r0.L$1 = r10
            r0.Z$0 = r11
            r0.label = r3
            androidx.compose.ui.input.pointer.eyd3OXAZgV r9 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r9
            java.lang.Object r12 = r9.Wja3o2vx62(r10, r0)
            if (r12 != r1) goto L_0x0050
            return r1
        L_0x0050:
            oOOO0O0O.o000OO.OooO0O0 r12 = (oOOO0O0O.o000OO.OooO0O0) r12
            java.util.List r2 = r12.Wja3o2vx62()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L_0x005c:
            if (r6 >= r4) goto L_0x0076
            java.lang.Object r7 = r2.get(r6)
            oOOO0O0O.o000OO.OooO0oO r7 = (oOOO0O0O.o000OO.C1415OooO0oO) r7
            if (r11 == 0) goto L_0x006b
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0o(r7)
            goto L_0x006f
        L_0x006b:
            boolean r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0oO(r7)
        L_0x006f:
            if (r7 != 0) goto L_0x0073
            r2 = r5
            goto L_0x0077
        L_0x0073:
            int r6 = r6 + 1
            goto L_0x005c
        L_0x0076:
            r2 = r3
        L_0x0077:
            if (r2 == 0) goto L_0x003f
            java.util.List r9 = r12.Wja3o2vx62()
            java.lang.Object r9 = r9.get(r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C0293OooO0o0.DxDJysLV5r(oOOO0O0O.o000OO.Wja3o2vx62, androidx.compose.ui.input.pointer.PointerEventPass, boolean, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004f A[LOOP:0: B:16:0x004d->B:17:0x004f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0075 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    public static final java.lang.Object HISPj7KHQ7(oOOO0O0O.o000OO.Wja3o2vx62 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$consumeUntilUp$1
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r8 = r0.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r8 = (oOOO0O0O.o000OO.Wja3o2vx62) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0041
        L_0x002b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
        L_0x0036:
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r9 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r8).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r0)
            if (r9 != r1) goto L_0x0041
            goto L_0x0077
        L_0x0041:
            oOOO0O0O.o000OO.OooO0O0 r9 = (oOOO0O0O.o000OO.OooO0O0) r9
            java.util.List r2 = r9.Wja3o2vx62()
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L_0x004d:
            if (r6 >= r4) goto L_0x005b
            java.lang.Object r7 = r2.get(r6)
            oOOO0O0O.o000OO.OooO0oO r7 = (oOOO0O0O.o000OO.C1415OooO0oO) r7
            r7.HISPj7KHQ7()
            int r6 = r6 + 1
            goto L_0x004d
        L_0x005b:
            java.util.List r9 = r9.Wja3o2vx62()
            int r2 = r9.size()
        L_0x0063:
            if (r5 >= r2) goto L_0x0075
            java.lang.Object r4 = r9.get(r5)
            oOOO0O0O.o000OO.OooO0oO r4 = (oOOO0O0O.o000OO.C1415OooO0oO) r4
            boolean r4 = r4.R7N8DF4OVS()
            if (r4 == 0) goto L_0x0072
            goto L_0x0036
        L_0x0072:
            int r5 = r5 + 1
            goto L_0x0063
        L_0x0075:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x0077:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C0293OooO0o0.HISPj7KHQ7(oOOO0O0O.o000OO.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object R7N8DF4OVS(OooOOOO oooOOOO, Function3 function3, Function1 function1, Function1 function12, Function1 function13, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooOo0O = C6887OooO0oo.OooOo0O(new TapGestureDetectorKt$detectTapGestures$2(oooOOOO, function3, function12, function1, function13, (C9872eyd3OXAZgV<? super TapGestureDetectorKt$detectTapGestures$2>) null), eyd3oxazgv);
        return OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOo0O : Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0052 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c9 A[LOOP:2: B:34:0x00ba->B:38:0x00c9, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00cf A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c8 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0044 A[EDGE_INSN: B:48:0x0044->B:15:0x0044 ?: BREAK  , SYNTHETIC] */
    public static final java.lang.Object SJowARcXwM(oOOO0O0O.o000OO.Wja3o2vx62 r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r14) {
        /*
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1 r0 = (androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1 r0 = new androidx.compose.foundation.gestures.TapGestureDetectorKt$waitForUpOrCancellation$1
            r0.<init>(r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r6) goto L_0x0039
            if (r2 != r4) goto L_0x0031
            java.lang.Object r13 = r0.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r13 = (oOOO0O0O.o000OO.Wja3o2vx62) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x00af
        L_0x0031:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0039:
            java.lang.Object r13 = r0.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r13 = (oOOO0O0O.o000OO.Wja3o2vx62) r13
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0053
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
        L_0x0044:
            androidx.compose.ui.input.pointer.PointerEventPass r14 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            r0.L$0 = r13
            r0.label = r6
            androidx.compose.ui.input.pointer.eyd3OXAZgV r13 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r13
            java.lang.Object r14 = r13.Wja3o2vx62(r14, r0)
            if (r14 != r1) goto L_0x0053
            return r1
        L_0x0053:
            oOOO0O0O.o000OO.OooO0O0 r14 = (oOOO0O0O.o000OO.OooO0O0) r14
            java.util.List r2 = r14.Wja3o2vx62()
            int r7 = r2.size()
            r8 = r5
        L_0x005e:
            if (r8 >= r7) goto L_0x00cf
            java.lang.Object r9 = r2.get(r8)
            oOOO0O0O.o000OO.OooO0oO r9 = (oOOO0O0O.o000OO.C1415OooO0oO) r9
            boolean r9 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0oo(r9)
            if (r9 != 0) goto L_0x00cc
            java.util.List r14 = r14.Wja3o2vx62()
            int r2 = r14.size()
            r7 = r5
        L_0x0075:
            if (r7 >= r2) goto L_0x00a0
            java.lang.Object r8 = r14.get(r7)
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            boolean r9 = r8.OooO0OO()
            if (r9 != 0) goto L_0x009f
            r9 = r13
            androidx.compose.ui.input.pointer.eyd3OXAZgV r9 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r9
            androidx.compose.ui.input.pointer.DxDJysLV5r r9 = r9.o0000OO0
            long r9 = r9.boundsSize
            r11 = r13
            androidx.compose.ui.input.pointer.eyd3OXAZgV r11 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r11
            androidx.compose.ui.input.pointer.DxDJysLV5r r11 = r11.o0000OO0
            long r11 = r11.o00ooo()
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00O(r8, r9, r11)
            if (r8 == 0) goto L_0x009c
            goto L_0x009f
        L_0x009c:
            int r7 = r7 + 1
            goto L_0x0075
        L_0x009f:
            return r3
        L_0x00a0:
            androidx.compose.ui.input.pointer.PointerEventPass r14 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r0.L$0 = r13
            r0.label = r4
            androidx.compose.ui.input.pointer.eyd3OXAZgV r13 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r13
            java.lang.Object r14 = r13.Wja3o2vx62(r14, r0)
            if (r14 != r1) goto L_0x00af
            return r1
        L_0x00af:
            oOOO0O0O.o000OO.OooO0O0 r14 = (oOOO0O0O.o000OO.OooO0O0) r14
            java.util.List r14 = r14.Wja3o2vx62()
            int r2 = r14.size()
            r7 = r5
        L_0x00ba:
            if (r7 >= r2) goto L_0x0044
            java.lang.Object r8 = r14.get(r7)
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            boolean r8 = r8.OooO0OO()
            if (r8 == 0) goto L_0x00c9
            return r3
        L_0x00c9:
            int r7 = r7 + 1
            goto L_0x00ba
        L_0x00cc:
            int r8 = r8 + 1
            goto L_0x005e
        L_0x00cf:
            java.util.List r13 = r14.Wja3o2vx62()
            java.lang.Object r13 = r13.get(r5)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C0293OooO0o0.SJowARcXwM(oOOO0O0O.o000OO.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static /* synthetic */ Object cWbN6pumKk(OooOOOO oooOOOO, Function3<C0915OooO0oO, eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> function3, Function1 function1, C9872eyd3OXAZgV eyd3oxazgv, int i) {
        if ((i & 4) != 0) {
            function3 = NoPressGesture;
        }
        return R7N8DF4OVS(oooOOOO, function3, (Function1) null, (Function1) null, function1, eyd3oxazgv);
    }

    public static Object eyd3OXAZgV(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV eyd3oxazgv) {
        return DxDJysLV5r(wja3o2vx62, PointerEventPass.Main, true, eyd3oxazgv);
    }
}
