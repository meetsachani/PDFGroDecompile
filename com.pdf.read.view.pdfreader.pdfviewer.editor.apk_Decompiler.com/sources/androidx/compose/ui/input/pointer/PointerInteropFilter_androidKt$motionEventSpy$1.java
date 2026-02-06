package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$motionEventSpy$1", f = "PointerInteropFilter.android.kt", l = {343}, m = "invokeSuspend")
final class PointerInteropFilter_androidKt$motionEventSpy$1 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function1<MotionEvent, Unit> $watcher;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$motionEventSpy$1$1", f = "PointerInteropFilter.android.kt", l = {345}, m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$motionEventSpy$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(function1, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x002f  */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x003a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L_0x0019
                if (r1 != r2) goto L_0x0011
                java.lang.Object r1 = r5.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r1 = (oOOO0O0O.o000OO.Wja3o2vx62) r1
                kotlin.Wja3o2vx62.Wja3o2vx62(r6)
                goto L_0x0032
            L_0x0011:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x0019:
                kotlin.Wja3o2vx62.Wja3o2vx62(r6)
                java.lang.Object r6 = r5.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r6 = (oOOO0O0O.o000OO.Wja3o2vx62) r6
            L_0x0020:
                androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                r5.L$0 = r6
                r5.label = r2
                androidx.compose.ui.input.pointer.eyd3OXAZgV r6 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r6
                java.lang.Object r1 = r6.Wja3o2vx62(r1, r5)
                if (r1 != r0) goto L_0x002f
                return r0
            L_0x002f:
                r4 = r1
                r1 = r6
                r6 = r4
            L_0x0032:
                oOOO0O0O.o000OO.OooO0O0 r6 = (oOOO0O0O.o000OO.OooO0O0) r6
                android.view.MotionEvent r6 = r6.DxDJysLV5r()
                if (r6 == 0) goto L_0x003f
                kotlin.jvm.functions.Function1<android.view.MotionEvent, kotlin.Unit> r3 = r3
                r3.invoke(r6)
            L_0x003f:
                r6 = r1
                goto L_0x0020
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$motionEventSpy$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(oOOO0O0O.o000OO.Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PointerInteropFilter_androidKt$motionEventSpy$1(Function1<? super MotionEvent, Unit> function1, C9872eyd3OXAZgV<? super PointerInteropFilter_androidKt$motionEventSpy$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$watcher = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        PointerInteropFilter_androidKt$motionEventSpy$1 pointerInteropFilter_androidKt$motionEventSpy$1 = new PointerInteropFilter_androidKt$motionEventSpy$1(this.$watcher, eyd3oxazgv);
        pointerInteropFilter_androidKt$motionEventSpy$1.L$0 = obj;
        return pointerInteropFilter_androidKt$motionEventSpy$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) ((OooOOOO) this.L$0);
            dxDJysLV5r.o00oO0O();
            final Function1<MotionEvent, Unit> function1 = this.$watcher;
            AnonymousClass1 r1 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (dxDJysLV5r.o00Oo0(r1, this) == coroutineSingletons) {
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
        return ((PointerInteropFilter_androidKt$motionEventSpy$1) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
