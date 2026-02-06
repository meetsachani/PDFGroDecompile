package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8249OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class SuspendingPointerInputFilterKt$pointerInput$6 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> $block;
    final /* synthetic */ Object[] $keys;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SuspendingPointerInputFilterKt$pointerInput$6(Object[] objArr, Function2<? super OooOOOO, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        super(3);
        this.$keys = objArr;
        this.$block = function2;
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, 664422852);
        o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        dxDJysLV5r.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(wja3o2vx62);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new DxDJysLV5r(o00o0o, wja3o2vx62);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        Object[] objArr = this.$keys;
        Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$block;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) OooooOo;
        C8249OooO oooO = new C8249OooO(2);
        oooO.HISPj7KHQ7(dxDJysLV5r2);
        oooO.Wja3o2vx62(objArr);
        C3017OooOo.R7N8DF4OVS(oooO.DxDJysLV5r(new Object[oooO.eyd3OXAZgV()]), new SuspendingPointerInputFilterKt$pointerInput$6$2$1(dxDJysLV5r2, function2, (C9872eyd3OXAZgV<? super SuspendingPointerInputFilterKt$pointerInput$6$2$1>) null), dxDJysLV5r);
        dxDJysLV5r.OooOo(false);
        return dxDJysLV5r2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
