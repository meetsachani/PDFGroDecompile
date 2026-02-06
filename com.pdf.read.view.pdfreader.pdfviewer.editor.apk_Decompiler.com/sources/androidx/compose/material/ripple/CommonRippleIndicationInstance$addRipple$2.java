package androidx.compose.material.ripple;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooOO.C0935OooO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.ripple.CommonRippleIndicationInstance$addRipple$2", f = "CommonRipple.kt", l = {87}, m = "invokeSuspend")
final class CommonRippleIndicationInstance$addRipple$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0935OooO0o $interaction;
    final /* synthetic */ DxDJysLV5r $rippleAnimation;
    int label;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CommonRippleIndicationInstance$addRipple$2(DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62, C0935OooO0o oooO0o, C9872eyd3OXAZgV<? super CommonRippleIndicationInstance$addRipple$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$rippleAnimation = dxDJysLV5r;
        this.this$0 = wja3o2vx62;
        this.$interaction = oooO0o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new CommonRippleIndicationInstance$addRipple$2(this.$rippleAnimation, this.this$0, this.$interaction, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            DxDJysLV5r dxDJysLV5r = this.$rippleAnimation;
            this.label = 1;
            if (dxDJysLV5r.DxDJysLV5r(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                this.this$0.ripples.remove(this.$interaction);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.ripples.remove(this.$interaction);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((CommonRippleIndicationInstance$addRipple$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
