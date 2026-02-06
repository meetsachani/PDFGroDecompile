package androidx.compose.foundation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0900R7N8DF4OVS;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ClickableKt$PressedInteractionSourceDisposableEffect$1$1 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ C3036Oooo0oO $pressedInteraction;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$PressedInteractionSourceDisposableEffect$1$1(C3036Oooo0oO oooo0oO, C0933OooO0OO oooO0OO) {
        super(1);
        this.$pressedInteraction = oooo0oO;
        this.$interactionSource = oooO0OO;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        return new C0900R7N8DF4OVS(this.$interactionSource, this.$pressedInteraction, 0);
    }
}
