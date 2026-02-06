package androidx.compose.foundation.layout;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0988Oooo0oo;
import oOOO0O0O.OooooOo.C0990OoooO00;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class WindowInsetsPadding_androidKt$windowInsetsPadding$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ Function1<C0990OoooO00, C0988Oooo0oo> $insetsCalculation;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowInsetsPadding_androidKt$windowInsetsPadding$1(Function1<? super C0990OoooO00, ? extends C0988Oooo0oo> function1) {
        super(3);
        this.$insetsCalculation = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(359872873);
        int i2 = C0990OoooO00.HISPj7KHQ7;
        C0990OoooO00 eyd3OXAZgV = C0298OooOO0o.eyd3OXAZgV(dxDJysLV5r);
        Function1<C0990OoooO00, C0988Oooo0oo> function1 = this.$insetsCalculation;
        dxDJysLV5r.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(eyd3OXAZgV);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new OyIbF7L6XB(function1.invoke(eyd3OXAZgV));
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) OooooOo;
        dxDJysLV5r.OooOo(false);
        return oyIbF7L6XB;
    }
}
