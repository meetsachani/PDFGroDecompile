package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0848OooOOOO;
import oOOO0O0O.Ooooo00.C0849OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class InfiniteTransitionKt$animateValue$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ C0848OooOOOO $animationSpec;
    final /* synthetic */ Object $initialValue;
    final /* synthetic */ Object $targetValue;
    final /* synthetic */ C0849OooOOOo $transitionAnimation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InfiniteTransitionKt$animateValue$1(Object obj, C0849OooOOOo oooOOOo, Object obj2, C0848OooOOOO oooOOOO) {
        super(0);
        this.$initialValue = obj;
        this.$transitionAnimation = oooOOOo;
        this.$targetValue = obj2;
        this.$animationSpec = oooOOOO;
    }

    public final void invoke() {
        if (!C8255OooO0o0.OooO0o(this.$initialValue, this.$transitionAnimation.Wja3o2vx62()) || !C8255OooO0o0.OooO0o(this.$targetValue, this.$transitionAnimation.eyd3OXAZgV())) {
            this.$transitionAnimation.OyIbF7L6XB(this.$initialValue, this.$targetValue, this.$animationSpec);
        }
    }
}
