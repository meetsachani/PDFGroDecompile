package androidx.compose.ui.draw;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000O0.BsUTWEAMAI;
import oOOO0O0O.o00000O0.Wja3o2vx62;
import oOOO0O0O.o00000O0.cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DrawModifierKt$drawWithCache$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ Function1<Wja3o2vx62, cWbN6pumKk> $onBuildDrawCache;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawModifierKt$drawWithCache$2(Function1<? super Wja3o2vx62, cWbN6pumKk> function1) {
        super(3);
        this.$onBuildDrawCache = function1;
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, -1689569019, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = new Wja3o2vx62();
            dxDJysLV5r.o000000(cWbN6pumKk);
        }
        dxDJysLV5r.OooOo(false);
        OooO0O0 OoooO0O = oooO0O0.OoooO0O(new BsUTWEAMAI((Wja3o2vx62) cWbN6pumKk, this.$onBuildDrawCache));
        dxDJysLV5r.OooOo(false);
        return OoooO0O;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
