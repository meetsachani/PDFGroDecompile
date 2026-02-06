package androidx.compose.animation;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0803DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0814OooOO0;
import oOOO0O0O.Ooooo00.C0860OooOoo;
import oOOO0O0O.Ooooo00.C0861OooOoo0;
import oOOO0O0O.o000000o.cWbN6pumKk;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class eyd3OXAZgV extends C0814OooOO0 {
    public final /* synthetic */ C0803DxDJysLV5r o0000OO0;
    private final C0860OooOoo sizeAnimation;
    private final o00000O sizeTransform;

    public eyd3OXAZgV(C0803DxDJysLV5r dxDJysLV5r, C0860OooOoo oooOoo, C3036Oooo0oO oooo0oO) {
        C8255OooO0o0.OooOOO0(oooOoo, "sizeAnimation");
        this.o0000OO0 = dxDJysLV5r;
        this.sizeAnimation = oooOoo;
        this.sizeTransform = oooo0oO;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        C0860OooOoo oooOoo = this.sizeAnimation;
        C0803DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        C0861OooOoo0 HISPj7KHQ7 = oooOoo.HISPj7KHQ7(new AnimatedContentScope$SizeModifier$measure$size$1(dxDJysLV5r, this), new AnimatedContentScope$SizeModifier$measure$size$2(dxDJysLV5r));
        dxDJysLV5r.OooO00o(HISPj7KHQ7);
        return oooOOOo.OooOooo((int) (((C1488OyIbF7L6XB) HISPj7KHQ7.getValue()).DxDJysLV5r() >> 32), (int) (((C1488OyIbF7L6XB) HISPj7KHQ7.getValue()).DxDJysLV5r() & 4294967295L), HISPj7KHQ7.BsUTWEAMAI(), new AnimatedContentScope$SizeModifier$measure$1(cWbN6pumKk, ((cWbN6pumKk) dxDJysLV5r.cWbN6pumKk()).HISPj7KHQ7(C9591OooOO0o.eyd3OXAZgV(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO()), ((C1488OyIbF7L6XB) HISPj7KHQ7.getValue()).DxDJysLV5r(), LayoutDirection.Ltr)));
    }

    public final o00000O R7N8DF4OVS() {
        return this.sizeTransform;
    }
}
