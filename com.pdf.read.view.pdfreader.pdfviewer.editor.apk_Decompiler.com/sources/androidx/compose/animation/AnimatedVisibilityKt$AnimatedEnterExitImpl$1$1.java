package androidx.compose.animation;

import androidx.compose.animation.core.cWbN6pumKk;
import androidx.compose.runtime.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$1$1", f = "AnimatedVisibility.kt", l = {748}, m = "invokeSuspend")
final class AnimatedVisibilityKt$AnimatedEnterExitImpl$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ cWbN6pumKk $childTransition;
    final /* synthetic */ C3036Oooo0oO $isAnimationVisible;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedEnterExitImpl$1$1(cWbN6pumKk cwbn6pumkk, C3036Oooo0oO oooo0oO, C9872eyd3OXAZgV<? super AnimatedVisibilityKt$AnimatedEnterExitImpl$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$childTransition = cwbn6pumkk;
        this.$isAnimationVisible = oooo0oO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AnimatedVisibilityKt$AnimatedEnterExitImpl$1$1(this.$childTransition, this.$isAnimationVisible, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final cWbN6pumKk cwbn6pumkk = this.$childTransition;
            C8493OoooOOo OooO0O0 = BsUTWEAMAI.OooO0O0(new Function0<Boolean>() {
                public final Boolean invoke() {
                    Object cWbN6pumKk = cwbn6pumkk.cWbN6pumKk();
                    EnterExitState enterExitState = EnterExitState.Visible;
                    return Boolean.valueOf(cWbN6pumKk == enterExitState || cwbn6pumkk.OooO0OO() == enterExitState);
                }
            });
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.$isAnimationVisible, 1);
            this.label = 1;
            if (OooO0O0.collect(eyd3oxazgv, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AnimatedVisibilityKt$AnimatedEnterExitImpl$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
