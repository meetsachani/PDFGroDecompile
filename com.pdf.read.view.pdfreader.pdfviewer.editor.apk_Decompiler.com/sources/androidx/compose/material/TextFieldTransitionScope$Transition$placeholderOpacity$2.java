package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0843OooOO0;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Ooooo00.C0862OooOooO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextFieldTransitionScope$Transition$placeholderOpacity$2 extends Lambda implements Function3<C0862OooOooO, C3061cWbN6pumKk, Integer, C0844OooOO0O> {
    public static final TextFieldTransitionScope$Transition$placeholderOpacity$2 INSTANCE = new TextFieldTransitionScope$Transition$placeholderOpacity$2();

    public TextFieldTransitionScope$Transition$placeholderOpacity$2() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((C0862OooOooO) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final C0844OooOO0O invoke(C0862OooOooO oooOooO, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0844OooOO0O oooOO0O;
        C8255OooO0o0.OooOOO0(oooOooO, "$this$animateFloat");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1079955085);
        InputPhase inputPhase = InputPhase.Focused;
        InputPhase inputPhase2 = InputPhase.UnfocusedEmpty;
        if (oooOooO.eyd3OXAZgV(inputPhase, inputPhase2)) {
            oooOO0O = OooO0O0.Oooo00o(67, 0, C0843OooOO0.Wja3o2vx62(), 2);
        } else if (oooOooO.eyd3OXAZgV(inputPhase2, inputPhase) || oooOooO.eyd3OXAZgV(InputPhase.UnfocusedNotEmpty, inputPhase2)) {
            oooOO0O = OooO0O0.Oooo00O(83, 67, C0843OooOO0.Wja3o2vx62());
        } else {
            oooOO0O = OooO0O0.OooOoo(0.0f, (Object) null, 7);
        }
        dxDJysLV5r.OooOo(false);
        return oooOO0O;
    }
}
