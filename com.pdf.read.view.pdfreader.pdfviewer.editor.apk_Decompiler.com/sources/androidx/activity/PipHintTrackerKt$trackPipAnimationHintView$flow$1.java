package androidx.activity;

import android.graphics.Rect;
import android.view.View;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Oooo000.C0601OooOoOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1", f = "PipHintTracker.kt", l = {86}, m = "invokeSuspend")
final class PipHintTrackerKt$trackPipAnimationHintView$flow$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ View $view;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PipHintTrackerKt$trackPipAnimationHintView$flow$1(View view, C9872eyd3OXAZgV<? super PipHintTrackerKt$trackPipAnimationHintView$flow$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$view = view;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(C8524OooO0o0 oooO0o0, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i != i5 || i3 != i7 || i2 != i6 || i4 != i8) {
            C8255OooO0o0.OooOO0o(view, "v");
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            ((C8529R7N8DF4OVS) oooO0o0).SJowARcXwM(rect);
        }
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(C8524OooO0o0 oooO0o0, View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        ((C8529R7N8DF4OVS) oooO0o0).SJowARcXwM(rect);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        PipHintTrackerKt$trackPipAnimationHintView$flow$1 pipHintTrackerKt$trackPipAnimationHintView$flow$1 = new PipHintTrackerKt$trackPipAnimationHintView$flow$1(this.$view, eyd3oxazgv);
        pipHintTrackerKt$trackPipAnimationHintView$flow$1.L$0 = obj;
        return pipHintTrackerKt$trackPipAnimationHintView$flow$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8524OooO0o0 oooO0o0 = (C8524OooO0o0) this.L$0;
            final BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(oooO0o0);
            View view = this.$view;
            final R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(oooO0o0, view);
            final C0601OooOoOO oooOoOO = new C0601OooOoOO(oooO0o0, view, r7n8df4ovs, bsUTWEAMAI);
            if (view.isAttachedToWindow()) {
                View view2 = this.$view;
                Rect rect = new Rect();
                view2.getGlobalVisibleRect(rect);
                ((C8529R7N8DF4OVS) oooO0o0).SJowARcXwM(rect);
                this.$view.getViewTreeObserver().addOnScrollChangedListener(r7n8df4ovs);
                this.$view.addOnLayoutChangeListener(bsUTWEAMAI);
            }
            this.$view.addOnAttachStateChangeListener(oooOoOO);
            final View view3 = this.$view;
            AnonymousClass1 r3 = new Function0<Unit>() {
                public final void invoke() {
                    view3.getViewTreeObserver().removeOnScrollChangedListener(r7n8df4ovs);
                    view3.removeOnLayoutChangeListener(bsUTWEAMAI);
                    view3.removeOnAttachStateChangeListener(oooOoOO);
                }
            };
            this.label = 1;
            if (kotlinx.coroutines.channels.Wja3o2vx62.eyd3OXAZgV(oooO0o0, r3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((PipHintTrackerKt$trackPipAnimationHintView$flow$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
