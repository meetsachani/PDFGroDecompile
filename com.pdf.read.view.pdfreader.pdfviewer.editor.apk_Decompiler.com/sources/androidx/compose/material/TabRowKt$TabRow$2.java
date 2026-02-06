package androidx.compose.material;

import androidx.compose.foundation.layout.OooO;
import androidx.compose.runtime.DxDJysLV5r;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00Ooo.C2614o0OoOo0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TabRowKt$TabRow$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $divider;
    final /* synthetic */ Function3<List<C2614o0OoOo0>, C3061cWbN6pumKk, Integer, Unit> $indicator;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $tabs;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabRowKt$TabRow$2(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function3<? super List<C2614o0OoOo0>, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i) {
        super(2);
        this.$tabs = function2;
        this.$divider = function22;
        this.$indicator = function3;
        this.$$dirty = i;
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
        OooO0O0 R7N8DF4OVS = OooO.R7N8DF4OVS(OyIbF7L6XB.o0000OO0);
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$tabs;
        Function2<C3061cWbN6pumKk, Integer, Unit> function22 = this.$divider;
        Function3<List<C2614o0OoOo0>, C3061cWbN6pumKk, Integer, Unit> function3 = this.$indicator;
        int i2 = this.$$dirty;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOO0(1618982084);
        boolean OooO0oO = dxDJysLV5r2.OooO0oO(function2) | dxDJysLV5r2.OooO0oO(function22) | dxDJysLV5r2.OooO0oO(function3);
        Object OooooOo = dxDJysLV5r2.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new TabRowKt$TabRow$2$1$1(function2, function22, function3, i2);
            dxDJysLV5r2.o000000(OooooOo);
        }
        dxDJysLV5r2.OooOo(false);
        androidx.compose.ui.layout.DxDJysLV5r.Wja3o2vx62(R7N8DF4OVS, (Function2) OooooOo, dxDJysLV5r2, 6, 0);
    }
}
