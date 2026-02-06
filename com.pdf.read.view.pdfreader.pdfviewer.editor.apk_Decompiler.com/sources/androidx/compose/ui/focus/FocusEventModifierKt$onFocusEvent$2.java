package androidx.compose.ui.focus;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000O.OooO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FocusEventModifierKt$onFocusEvent$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ Function1<OooO, Unit> $onFocusEvent;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FocusEventModifierKt$onFocusEvent$2(Function1<? super OooO, Unit> function1) {
        super(3);
        this.$onFocusEvent = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(607036704);
        Function1<OooO, Unit> function1 = this.$onFocusEvent;
        dxDJysLV5r.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(function1);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new oOOO0O0O.o00000O.DxDJysLV5r(function1);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        final oOOO0O0O.o00000O.DxDJysLV5r dxDJysLV5r2 = (oOOO0O0O.o00000O.DxDJysLV5r) OooooOo;
        dxDJysLV5r.OooooO0(new Function0<Unit>() {
            public final void invoke() {
                dxDJysLV5r2.OooO0O0();
            }
        });
        dxDJysLV5r.OooOo(false);
        return dxDJysLV5r2;
    }
}
