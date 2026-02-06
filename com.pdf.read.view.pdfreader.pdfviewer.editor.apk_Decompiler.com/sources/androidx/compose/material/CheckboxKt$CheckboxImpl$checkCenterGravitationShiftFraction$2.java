package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.state.ToggleableState;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0842OooO0oo;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Ooooo00.C0856OooOo0o;
import oOOO0O0O.Ooooo00.C0862OooOooO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2 extends Lambda implements Function3<C0862OooOooO, C3061cWbN6pumKk, Integer, C0844OooOO0O> {
    public static final CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2 INSTANCE = new CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2();

    public CheckboxKt$CheckboxImpl$checkCenterGravitationShiftFraction$2() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((C0862OooOooO) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final C0844OooOO0O invoke(C0862OooOooO oooOooO, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0844OooOO0O oooOO0O;
        C8255OooO0o0.OooOOO0(oooOooO, "$this$animateFloat");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1075283605);
        Object Wja3o2vx62 = oooOooO.Wja3o2vx62();
        ToggleableState toggleableState = ToggleableState.Off;
        if (Wja3o2vx62 == toggleableState) {
            oooOO0O = new C0856OooOo0o(0);
        } else if (oooOooO.HISPj7KHQ7() == toggleableState) {
            oooOO0O = new C0856OooOo0o(100);
        } else {
            oooOO0O = OooO0O0.Oooo00o(100, 0, (C0842OooO0oo) null, 6);
        }
        dxDJysLV5r.OooOo(false);
        return oooOO0O;
    }
}
