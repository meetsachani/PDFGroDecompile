package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000OO.C1418OooOOOo;
import oOOO0O0O.o000OO.C1421OooOOoo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class PointerInteropFilter_androidKt$pointerInteropFilter$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ Function1<MotionEvent, Boolean> $onTouchEvent;
    final /* synthetic */ C1421OooOOoo $requestDisallowInterceptTouchEvent;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PointerInteropFilter_androidKt$pointerInteropFilter$2(Function1<? super MotionEvent, Boolean> function1, C1421OooOOoo oooOOoo) {
        super(3);
        this.$onTouchEvent = function1;
        this.$requestDisallowInterceptTouchEvent = oooOOoo;
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, 374375707, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = new C1418OooOOOo();
            dxDJysLV5r.o000000(cWbN6pumKk);
        }
        dxDJysLV5r.OooOo(false);
        C1418OooOOOo oooOOOo = (C1418OooOOOo) cWbN6pumKk;
        Function1<MotionEvent, Boolean> function1 = this.$onTouchEvent;
        oooOOOo.getClass();
        C8255OooO0o0.OooOOO0(function1, "<set-?>");
        oooOOOo.o0000OO0 = function1;
        oooOOOo.OooO0O0(this.$requestDisallowInterceptTouchEvent);
        dxDJysLV5r.OooOo(false);
        return oooOOOo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
