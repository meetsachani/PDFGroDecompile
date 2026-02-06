package androidx.compose.foundation;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SystemGestureExclusionKt$systemGestureExclusion$4 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ Function1<C1174OooO0Oo, DxDJysLV5r> $exclusion;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SystemGestureExclusionKt$systemGestureExclusion$4(Function1<? super C1174OooO0Oo, DxDJysLV5r> function1) {
        super(3);
        this.$exclusion = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(108999);
        Function1<C1174OooO0Oo, DxDJysLV5r> function1 = this.$exclusion;
        dxDJysLV5r.o0ooOO0(202618556);
        View view = (View) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk());
        dxDJysLV5r.o0ooOO0(511388516);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(view) | dxDJysLV5r.OooO0oO(function1);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new OooO0OO(view, function1);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        OooO0OO oooO0OO = (OooO0OO) OooooOo;
        C3017OooOo.Wja3o2vx62(oooO0OO, new SystemGestureExclusionKt$excludeFromSystemGestureR$1(oooO0OO), dxDJysLV5r);
        dxDJysLV5r.OooOo(false);
        dxDJysLV5r.OooOo(false);
        return oooO0OO;
    }
}
