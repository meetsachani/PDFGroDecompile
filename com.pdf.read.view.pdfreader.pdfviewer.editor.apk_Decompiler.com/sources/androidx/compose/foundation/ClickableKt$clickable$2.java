package androidx.compose.foundation;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo0o.C0891OooO0oO;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000o0.C1292BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ClickableKt$clickable$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ String $onClickLabel;
    final /* synthetic */ C1292BsUTWEAMAI $role;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$clickable$2(boolean z, String str, C1292BsUTWEAMAI bsUTWEAMAI, Function0<Unit> function0) {
        super(3);
        this.$enabled = z;
        this.$onClickLabel = str;
        this.$role = bsUTWEAMAI;
        this.$onClick = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-756081143);
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        C0891OooO0oO oooO0oO = (C0891OooO0oO) dxDJysLV5r.OooOOOO(OyIbF7L6XB.HISPj7KHQ7());
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = C0810OooO0o.OooOOOo(dxDJysLV5r);
        }
        dxDJysLV5r.OooOo(false);
        OooO0O0 DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r(oyIbF7L6XB, (C0933OooO0OO) OooooOo, oooO0oO, this.$enabled, this.$onClickLabel, this.$role, this.$onClick);
        dxDJysLV5r.OooOo(false);
        return DxDJysLV5r;
    }
}
