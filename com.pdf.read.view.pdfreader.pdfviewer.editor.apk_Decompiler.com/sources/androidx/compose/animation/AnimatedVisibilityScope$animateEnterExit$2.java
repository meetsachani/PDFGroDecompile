package androidx.compose.animation;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0802BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0807OooO0O0;
import oOOO0O0O.OoooOoo.C0825OyIbF7L6XB;
import oOOO0O0O.OoooOoo.C0826R7N8DF4OVS;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AnimatedVisibilityScope$animateEnterExit$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C0825OyIbF7L6XB $enter;
    final /* synthetic */ C0807OooO0O0 $exit;
    final /* synthetic */ String $label;
    final /* synthetic */ C0802BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityScope$animateEnterExit$2(C0802BsUTWEAMAI bsUTWEAMAI, C0825OyIbF7L6XB oyIbF7L6XB, C0807OooO0O0 oooO0O0, String str) {
        super(3);
        this.this$0 = bsUTWEAMAI;
        this.$enter = oyIbF7L6XB;
        this.$exit = oooO0O0;
        this.$label = str;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1840112047);
        OooO0O0 OoooO0O = oooO0O0.OoooO0O(cWbN6pumKk.DxDJysLV5r(((C0826R7N8DF4OVS) this.this$0).Wja3o2vx62(), this.$enter, this.$exit, this.$label, dxDJysLV5r, 0));
        dxDJysLV5r.OooOo(false);
        return OoooO0O;
    }
}
