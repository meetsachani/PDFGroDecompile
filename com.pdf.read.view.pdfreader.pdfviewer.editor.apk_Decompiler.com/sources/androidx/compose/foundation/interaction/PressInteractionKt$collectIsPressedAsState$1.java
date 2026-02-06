package androidx.compose.foundation.interaction;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooOO.C0928BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.OooooOO.C0934OooO0Oo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.interaction.PressInteractionKt$collectIsPressedAsState$1", f = "PressInteraction.kt", l = {85}, m = "invokeSuspend")
final class PressInteractionKt$collectIsPressedAsState$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C3036Oooo0oO $isPressed;
    final /* synthetic */ C0932OooO0O0 $this_collectIsPressedAsState;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PressInteractionKt$collectIsPressedAsState$1(C0932OooO0O0 oooO0O0, C3036Oooo0oO oooo0oO, C9872eyd3OXAZgV<? super PressInteractionKt$collectIsPressedAsState$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_collectIsPressedAsState = oooO0O0;
        this.$isPressed = oooo0oO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new PressInteractionKt$collectIsPressedAsState$1(this.$this_collectIsPressedAsState, this.$isPressed, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            ArrayList arrayList = new ArrayList();
            C8487OoooO Wja3o2vx62 = ((C0934OooO0Oo) this.$this_collectIsPressedAsState).Wja3o2vx62();
            C0928BsUTWEAMAI bsUTWEAMAI = new C0928BsUTWEAMAI(arrayList, this.$isPressed, 3);
            this.label = 1;
            if (Wja3o2vx62.collect(bsUTWEAMAI, this) == coroutineSingletons) {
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
        return ((PressInteractionKt$collectIsPressedAsState$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
