package androidx.compose.animation;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0807OooO0O0;
import oOOO0O0O.OoooOoo.C0815OooOO0O;
import oOOO0O0O.OoooOoo.C0825OyIbF7L6XB;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Ooooo00.C0862OooOooO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class EnterExitTransitionKt$createModifier$scale$2 extends Lambda implements Function3<C0862OooOooO, C3061cWbN6pumKk, Integer, C0844OooOO0O> {
    final /* synthetic */ C0825OyIbF7L6XB $enter;
    final /* synthetic */ C0807OooO0O0 $exit;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionKt$createModifier$scale$2(C0825OyIbF7L6XB oyIbF7L6XB, C0807OooO0O0 oooO0O0) {
        super(3);
        this.$enter = oyIbF7L6XB;
        this.$exit = oooO0O0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((C0862OooOooO) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final C0844OooOO0O invoke(C0862OooOooO oooOooO, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0844OooOO0O oooOO0O;
        C8255OooO0o0.OooOOO0(oooOooO, "$this$animateFloat");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-53984035);
        EnterExitState enterExitState = EnterExitState.PreEnter;
        EnterExitState enterExitState2 = EnterExitState.Visible;
        if (oooOooO.eyd3OXAZgV(enterExitState, enterExitState2)) {
            C0815OooOO0O eyd3OXAZgV = this.$enter.HISPj7KHQ7().eyd3OXAZgV();
            if (eyd3OXAZgV == null || (oooOO0O = eyd3OXAZgV.HISPj7KHQ7()) == null) {
                oooOO0O = cWbN6pumKk.DefaultAlphaAndScaleSpring;
            }
        } else if (oooOooO.eyd3OXAZgV(enterExitState2, EnterExitState.PostExit)) {
            C0815OooOO0O eyd3OXAZgV2 = this.$exit.HISPj7KHQ7().eyd3OXAZgV();
            if (eyd3OXAZgV2 == null || (oooOO0O = eyd3OXAZgV2.HISPj7KHQ7()) == null) {
                oooOO0O = cWbN6pumKk.DefaultAlphaAndScaleSpring;
            }
        } else {
            oooOO0O = cWbN6pumKk.DefaultAlphaAndScaleSpring;
        }
        dxDJysLV5r.OooOo(false);
        return oooOO0O;
    }
}
