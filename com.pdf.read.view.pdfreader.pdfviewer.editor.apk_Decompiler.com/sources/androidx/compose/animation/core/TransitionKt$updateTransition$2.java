package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0865Oooo00O;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TransitionKt$updateTransition$2 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ cWbN6pumKk $transition;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransitionKt$updateTransition$2(cWbN6pumKk cwbn6pumkk) {
        super(1);
        this.$transition = cwbn6pumkk;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        return new C0865Oooo00O(this.$transition, 1);
    }
}
