package androidx.compose.foundation.selection;

import androidx.compose.foundation.OyIbF7L6XB;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo0o.C0891OooO0oO;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000o0.C1292BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ToggleableKt$toggleable$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function1<Boolean, Unit> $onValueChange;
    final /* synthetic */ C1292BsUTWEAMAI $role;
    final /* synthetic */ boolean $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ToggleableKt$toggleable$2(boolean z, boolean z2, C1292BsUTWEAMAI bsUTWEAMAI, Function1<? super Boolean, Unit> function1) {
        super(3);
        this.$value = z;
        this.$enabled = z2;
        this.$role = bsUTWEAMAI;
        this.$onValueChange = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(290332169);
        ToggleableState toggleableState = this.$value ? ToggleableState.On : ToggleableState.Off;
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = C0810OooO0o.OooOOOo(dxDJysLV5r);
        }
        dxDJysLV5r.OooOo(false);
        boolean z = this.$enabled;
        C1292BsUTWEAMAI bsUTWEAMAI = this.$role;
        final Function1<Boolean, Unit> function1 = this.$onValueChange;
        final boolean z2 = this.$value;
        OooO0O0 DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r(oooO0O0, toggleableState, z, bsUTWEAMAI, (C0933OooO0OO) OooooOo, (C0891OooO0oO) dxDJysLV5r.OooOOOO(OyIbF7L6XB.HISPj7KHQ7()), new Function0<Unit>() {
            public final void invoke() {
                function1.invoke(Boolean.valueOf(!z2));
            }
        });
        dxDJysLV5r.OooOo(false);
        return DxDJysLV5r;
    }
}
