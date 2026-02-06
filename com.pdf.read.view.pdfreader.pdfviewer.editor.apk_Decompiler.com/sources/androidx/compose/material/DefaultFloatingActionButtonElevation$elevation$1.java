package androidx.compose.material;

import androidx.compose.runtime.snapshots.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.OooooOO.C0934OooO0Oo;
import oOOO0O0O.o00Ooo.C2555OooOOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$1", f = "FloatingActionButton.kt", l = {273}, m = "invokeSuspend")
final class DefaultFloatingActionButtonElevation$elevation$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C0932OooO0O0 $interactionSource;
    final /* synthetic */ DxDJysLV5r $interactions;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultFloatingActionButtonElevation$elevation$1(C0932OooO0O0 oooO0O0, DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super DefaultFloatingActionButtonElevation$elevation$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$interactionSource = oooO0O0;
        this.$interactions = dxDJysLV5r;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DefaultFloatingActionButtonElevation$elevation$1(this.$interactionSource, this.$interactions, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8487OoooO Wja3o2vx62 = ((C0934OooO0Oo) this.$interactionSource).Wja3o2vx62();
            C2555OooOOO0 oooOOO0 = new C2555OooOOO0(this.$interactions, 1);
            this.label = 1;
            if (Wja3o2vx62.collect(oooOOO0, this) == coroutineSingletons) {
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
        return ((DefaultFloatingActionButtonElevation$elevation$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
