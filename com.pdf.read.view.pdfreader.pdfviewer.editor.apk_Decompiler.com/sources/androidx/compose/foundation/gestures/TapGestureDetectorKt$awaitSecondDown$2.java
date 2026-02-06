package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2", f = "TapGestureDetector.kt", l = {191}, m = "invokeSuspend")
final class TapGestureDetectorKt$awaitSecondDown$2 extends RestrictedSuspendLambda implements Function2<Wja3o2vx62, C9872eyd3OXAZgV<? super C1415OooO0oO>, Object> {
    final /* synthetic */ C1415OooO0oO $firstUp;
    long J$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TapGestureDetectorKt$awaitSecondDown$2(C1415OooO0oO oooO0oO, C9872eyd3OXAZgV<? super TapGestureDetectorKt$awaitSecondDown$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$firstUp = oooO0oO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TapGestureDetectorKt$awaitSecondDown$2 tapGestureDetectorKt$awaitSecondDown$2 = new TapGestureDetectorKt$awaitSecondDown$2(this.$firstUp, eyd3oxazgv);
        tapGestureDetectorKt$awaitSecondDown$2.L$0 = obj;
        return tapGestureDetectorKt$awaitSecondDown$2;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0050 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0045 A[RETURN] */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            long r3 = r7.J$0
            java.lang.Object r1 = r7.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0046
        L_0x0013:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x001b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.L$0
            oOOO0O0O.o000OO.Wja3o2vx62 r8 = (oOOO0O0O.o000OO.Wja3o2vx62) r8
            oOOO0O0O.o000OO.OooO0oO r1 = r7.$firstUp
            long r3 = r1.OooO0O0()
            r1 = r8
            androidx.compose.ui.input.pointer.eyd3OXAZgV r1 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r1
            androidx.compose.ui.input.pointer.DxDJysLV5r r1 = r1.o0000OO0
            oOOO0O0O.o0000Oo0.o00O0O r1 = r1.oo000o()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L_0x0039:
            r7.L$0 = r1
            r7.J$0 = r3
            r7.label = r2
            java.lang.Object r8 = androidx.compose.foundation.gestures.C0293OooO0o0.eyd3OXAZgV(r1, r7)
            if (r8 != r0) goto L_0x0046
            return r0
        L_0x0046:
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            long r5 = r8.OooO0O0()
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x0039
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.TapGestureDetectorKt$awaitSecondDown$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super C1415OooO0oO> eyd3oxazgv) {
        return ((TapGestureDetectorKt$awaitSecondDown$2) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
