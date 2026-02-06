package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Ooooo00.C0862OooOooO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SlideModifier$transitionSpec$1 extends Lambda implements Function1<C0862OooOooO, C0844OooOO0O> {
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SlideModifier$transitionSpec$1(OooO00o oooO00o) {
        super(1);
        this.this$0 = oooO00o;
    }

    public final C0844OooOO0O invoke(C0862OooOooO oooOooO) {
        C8255OooO0o0.OooOOO0(oooOooO, "$this$null");
        EnterExitState enterExitState = EnterExitState.PreEnter;
        EnterExitState enterExitState2 = EnterExitState.Visible;
        if (oooOooO.eyd3OXAZgV(enterExitState, enterExitState2)) {
            C2371HISPj7KHQ7.OooOo00(this.this$0.SJowARcXwM().getValue());
            return cWbN6pumKk.DefaultOffsetAnimationSpec;
        } else if (!oooOooO.eyd3OXAZgV(enterExitState2, EnterExitState.PostExit)) {
            return cWbN6pumKk.DefaultOffsetAnimationSpec;
        } else {
            C2371HISPj7KHQ7.OooOo00(this.this$0.OooO0O0().getValue());
            return cWbN6pumKk.DefaultOffsetAnimationSpec;
        }
    }
}
