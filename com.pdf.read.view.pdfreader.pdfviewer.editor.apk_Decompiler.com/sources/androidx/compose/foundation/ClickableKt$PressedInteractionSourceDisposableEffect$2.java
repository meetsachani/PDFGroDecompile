package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ClickableKt$PressedInteractionSourceDisposableEffect$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ C3036Oooo0oO $pressedInteraction;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$PressedInteractionSourceDisposableEffect$2(C0933OooO0OO oooO0OO, C3036Oooo0oO oooo0oO, int i) {
        super(2);
        this.$interactionSource = oooO0OO;
        this.$pressedInteraction = oooo0oO;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        eyd3OXAZgV.Wja3o2vx62(this.$interactionSource, this.$pressedInteraction, cwbn6pumkk, this.$$changed | 1);
    }
}
