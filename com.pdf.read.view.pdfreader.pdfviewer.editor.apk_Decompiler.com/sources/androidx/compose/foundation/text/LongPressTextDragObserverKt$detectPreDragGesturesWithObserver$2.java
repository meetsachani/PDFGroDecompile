package androidx.compose.foundation.text;

import androidx.compose.ui.input.pointer.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00O0O.OooO0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", l = {98}, m = "invokeSuspend")
final class LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ OooO0OO $observer;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2$1", f = "LongPressTextDragObserver.kt", l = {99, 103}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(oooO0OO, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: oOOO0O0O.o000OO.Wja3o2vx62} */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0053 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0061  */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x007f A[SYNTHETIC] */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L_0x0028
                if (r1 == r2) goto L_0x0020
                if (r1 != r3) goto L_0x0018
                java.lang.Object r1 = r11.L$1
                oOOO0O0O.o000OO.OooO0oO r1 = (oOOO0O0O.o000OO.C1415OooO0oO) r1
                java.lang.Object r2 = r11.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r2 = (oOOO0O0O.o000OO.Wja3o2vx62) r2
                kotlin.Wja3o2vx62.Wja3o2vx62(r12)
                goto L_0x0054
            L_0x0018:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L_0x0020:
                java.lang.Object r1 = r11.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r12)
                goto L_0x003b
            L_0x0028:
                kotlin.Wja3o2vx62.Wja3o2vx62(r12)
                java.lang.Object r12 = r11.L$0
                r1 = r12
                oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
                r11.L$0 = r1
                r11.label = r2
                java.lang.Object r12 = androidx.compose.foundation.gestures.C0293OooO0o0.eyd3OXAZgV(r1, r11)
                if (r12 != r0) goto L_0x003b
                return r0
            L_0x003b:
                oOOO0O0O.o000OO.OooO0oO r12 = (oOOO0O0O.o000OO.C1415OooO0oO) r12
                oOOO0O0O.o00O0O.OooO0OO r2 = r3
                r12.getClass()
                r2.HISPj7KHQ7()
                r2 = r1
                r1 = r12
            L_0x0047:
                r11.L$0 = r2
                r11.L$1 = r1
                r11.label = r3
                java.lang.Object r12 = ((androidx.compose.ui.input.pointer.eyd3OXAZgV) r2).Wja3o2vx62(androidx.compose.ui.input.pointer.PointerEventPass.Main, r11)
                if (r12 != r0) goto L_0x0054
                return r0
            L_0x0054:
                oOOO0O0O.o000OO.OooO0O0 r12 = (oOOO0O0O.o000OO.OooO0O0) r12
                java.util.List r12 = r12.Wja3o2vx62()
                int r4 = r12.size()
                r5 = 0
            L_0x005f:
                if (r5 >= r4) goto L_0x007f
                java.lang.Object r6 = r12.get(r5)
                oOOO0O0O.o000OO.OooO0oO r6 = (oOOO0O0O.o000OO.C1415OooO0oO) r6
                long r7 = r6.DxDJysLV5r()
                long r9 = r1.DxDJysLV5r()
                boolean r7 = oOOO0O0O.o000OO.OooO0o.HISPj7KHQ7(r7, r9)
                if (r7 == 0) goto L_0x007c
                boolean r6 = r6.R7N8DF4OVS()
                if (r6 == 0) goto L_0x007c
                goto L_0x0047
            L_0x007c:
                int r5 = r5 + 1
                goto L_0x005f
            L_0x007f:
                oOOO0O0O.o00O0O.OooO0OO r12 = r3
                r12.eyd3OXAZgV()
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(oOOO0O0O.o000OO.Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2(OooO0OO oooO0OO, C9872eyd3OXAZgV<? super LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$observer = oooO0OO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 longPressTextDragObserverKt$detectPreDragGesturesWithObserver$2 = new LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2(this.$observer, eyd3oxazgv);
        longPressTextDragObserverKt$detectPreDragGesturesWithObserver$2.L$0 = obj;
        return longPressTextDragObserverKt$detectPreDragGesturesWithObserver$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final OooO0OO oooO0OO = this.$observer;
            AnonymousClass1 r1 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (((DxDJysLV5r) ((OooOOOO) this.L$0)).o00Oo0(r1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(OooOOOO oooOOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
