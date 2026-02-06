package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOO.C0934OooO0Oo;
import oOOO0O0O.OooooOO.C0935OooO0o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.ClickableKt$handlePressInteraction$2$delayJob$1", f = "Clickable.kt", l = {406, 409}, m = "invokeSuspend")
public final class ClickableKt$handlePressInteraction$2$delayJob$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ o00000O $delayPressInteraction;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ long $pressPoint;
    final /* synthetic */ C3036Oooo0oO $pressedInteraction;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$handlePressInteraction$2$delayJob$1(o00000O o00000o, long j, C0933OooO0OO oooO0OO, C3036Oooo0oO oooo0oO, C9872eyd3OXAZgV<? super ClickableKt$handlePressInteraction$2$delayJob$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$delayPressInteraction = o00000o;
        this.$pressPoint = j;
        this.$interactionSource = oooO0OO;
        this.$pressedInteraction = oooo0oO;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ClickableKt$handlePressInteraction$2$delayJob$1(this.$delayPressInteraction, this.$pressPoint, this.$interactionSource, this.$pressedInteraction, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        C0935OooO0o oooO0o;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (((Boolean) ((Function0) this.$delayPressInteraction.getValue()).invoke()).booleanValue()) {
                long HISPj7KHQ7 = DxDJysLV5r.HISPj7KHQ7();
                this.label = 1;
                if (HISPj7KHQ7.DxDJysLV5r(HISPj7KHQ7, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            oooO0o = (C0935OooO0o) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            this.$pressedInteraction.setValue(oooO0o);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C0935OooO0o oooO0o2 = new C0935OooO0o(this.$pressPoint);
        C0933OooO0OO oooO0OO = this.$interactionSource;
        this.L$0 = oooO0o2;
        this.label = 2;
        if (((C0934OooO0Oo) oooO0OO).HISPj7KHQ7(oooO0o2, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        oooO0o = oooO0o2;
        this.$pressedInteraction.setValue(oooO0o);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ClickableKt$handlePressInteraction$2$delayJob$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
