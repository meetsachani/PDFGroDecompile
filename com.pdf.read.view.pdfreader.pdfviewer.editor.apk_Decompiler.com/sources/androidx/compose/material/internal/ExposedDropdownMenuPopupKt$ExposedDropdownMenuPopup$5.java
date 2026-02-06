package androidx.compose.material.internal;

import androidx.compose.ui.node.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o000Ooo.C1490SJowARcXwM;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$5 extends Lambda implements Function1<C1174OooO0Oo, Unit> {
    final /* synthetic */ DxDJysLV5r $popupLayout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuPopupKt$ExposedDropdownMenuPopup$5(DxDJysLV5r dxDJysLV5r) {
        super(1);
        this.$popupLayout = dxDJysLV5r;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1174OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "childCoordinates");
        R7N8DF4OVS o0O0O00 = ((R7N8DF4OVS) oooO0Oo).o0O0O00();
        C8255OooO0o0.OooOO0(o0O0O00);
        long OooOO0O = o0O0O00.OooOO0O();
        long Oooo0o0 = Wja3o2vx62.Oooo0o0(o0O0O00);
        long HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(C8275HISPj7KHQ7.OoooOO0(eyd3OXAZgV.R7N8DF4OVS(Oooo0o0)), C8275HISPj7KHQ7.OoooOO0(eyd3OXAZgV.cWbN6pumKk(Oooo0o0)));
        DxDJysLV5r dxDJysLV5r = this.$popupLayout;
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        int i2 = (int) (HISPj7KHQ7 >> 32);
        int i3 = (int) (HISPj7KHQ7 & 4294967295L);
        dxDJysLV5r.OooO0Oo(new C1490SJowARcXwM(i2, i3, ((int) (OooOO0O >> 32)) + i2, ((int) (OooOO0O & 4294967295L)) + i3));
        this.$popupLayout.OooO0oO();
    }
}
