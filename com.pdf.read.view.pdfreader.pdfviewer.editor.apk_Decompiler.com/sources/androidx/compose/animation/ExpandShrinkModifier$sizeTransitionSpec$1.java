package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0829cWbN6pumKk;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Ooooo00.C0862OooOooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ExpandShrinkModifier$sizeTransitionSpec$1 extends Lambda implements Function1<C0862OooOooO, C0844OooOO0O> {
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExpandShrinkModifier$sizeTransitionSpec$1(SJowARcXwM sJowARcXwM) {
        super(1);
        this.this$0 = sJowARcXwM;
    }

    public final C0844OooOO0O invoke(C0862OooOooO oooOooO) {
        C8255OooO0o0.OooOOO0(oooOooO, "$this$null");
        EnterExitState enterExitState = EnterExitState.PreEnter;
        EnterExitState enterExitState2 = EnterExitState.Visible;
        C0844OooOO0O oooOO0O = null;
        if (oooOooO.eyd3OXAZgV(enterExitState, enterExitState2)) {
            C0829cWbN6pumKk cwbn6pumkk = (C0829cWbN6pumKk) this.this$0.SJowARcXwM().getValue();
            if (cwbn6pumkk != null) {
                oooOO0O = cwbn6pumkk.Wja3o2vx62();
            }
        } else if (oooOooO.eyd3OXAZgV(enterExitState2, EnterExitState.PostExit)) {
            C0829cWbN6pumKk cwbn6pumkk2 = (C0829cWbN6pumKk) this.this$0.OooO0O0().getValue();
            if (cwbn6pumkk2 != null) {
                oooOO0O = cwbn6pumkk2.Wja3o2vx62();
            }
        } else {
            oooOO0O = cWbN6pumKk.DefaultSizeAnimationSpec;
        }
        return oooOO0O == null ? cWbN6pumKk.DefaultSizeAnimationSpec : oooOO0O;
    }
}
