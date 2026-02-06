package androidx.compose.material.ripple;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6918OooO0oo;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.OooooOO.C0934OooO0Oo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oo000o.SJowARcXwM;

@C8241eyd3OXAZgV(c = "androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1", f = "Ripple.kt", l = {356}, m = "invokeSuspend")
final class Ripple$rememberUpdatedInstance$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ SJowARcXwM $instance;
    final /* synthetic */ C0932OooO0O0 $interactionSource;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Ripple$rememberUpdatedInstance$1(C0932OooO0O0 oooO0O0, SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super Ripple$rememberUpdatedInstance$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$interactionSource = oooO0O0;
        this.$instance = sJowARcXwM;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        Ripple$rememberUpdatedInstance$1 ripple$rememberUpdatedInstance$1 = new Ripple$rememberUpdatedInstance$1(this.$interactionSource, this.$instance, eyd3oxazgv);
        ripple$rememberUpdatedInstance$1.L$0 = obj;
        return ripple$rememberUpdatedInstance$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8487OoooO Wja3o2vx62 = ((C0934OooO0Oo) this.$interactionSource).Wja3o2vx62();
            C6918OooO0oo oooO0oo = new C6918OooO0oo(1, this.$instance, (C8365OooOo0) this.L$0);
            this.label = 1;
            if (Wja3o2vx62.collect(oooO0oo, this) == coroutineSingletons) {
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
        return ((Ripple$rememberUpdatedInstance$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
