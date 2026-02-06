package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.draw.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class TextFieldImplKt$CommonDecorationBox$3$drawBorder$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty1;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $border;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C3036Oooo0oO $labelSize;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$CommonDecorationBox$3$drawBorder$1(C3036Oooo0oO oooo0oO, C0971OooOoO oooOoO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$labelSize = oooo0oO;
        this.$contentPadding = oooOoO;
        this.$border = function2;
        this.$$dirty1 = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        OooO0O0 OooOoO = C9591OooOO0o.OooOoO(OyIbF7L6XB.o0000OO0, "border");
        long OooO00o = ((R7N8DF4OVS) this.$labelSize.getValue()).OooO00o();
        C0971OooOoO oooOoO = this.$contentPadding;
        int i2 = C0317OooOoOO.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(oooOoO, "paddingValues");
        OooO0O0 eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(OooOoO, new OutlinedTextFieldKt$outlineCutout$1(OooO00o, oooOoO));
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$border;
        int i3 = this.$$dirty1;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r2, 733328855, true, dxDJysLV5r2, -1323940314);
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(eyd3OXAZgV);
        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r2.o0OOO0o();
            if (dxDJysLV5r2.Oooo()) {
                dxDJysLV5r2.OooOOOo(HISPj7KHQ7);
            } else {
                dxDJysLV5r2.o00000();
            }
            BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, OooOOOO, dxDJysLV5r2, wja3o2vx62), dxDJysLV5r2);
            BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
            dxDJysLV5r2.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
            dxDJysLV5r2.o0ooOO0(-2137368960);
            dxDJysLV5r2.o0ooOO0(1029492925);
            if (function2 != null) {
                function2.invoke(dxDJysLV5r2, Integer.valueOf((i3 >> 12) & 14));
            }
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, false, false, true);
            dxDJysLV5r2.OooOo(false);
            dxDJysLV5r2.OooOo(false);
            return;
        }
        eyd3OXAZgV.OooOO0();
        throw null;
    }
}
