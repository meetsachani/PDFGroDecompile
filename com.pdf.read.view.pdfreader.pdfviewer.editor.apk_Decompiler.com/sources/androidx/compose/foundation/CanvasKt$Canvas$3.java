package androidx.compose.foundation;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.draw.HISPj7KHQ7;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class CanvasKt$Canvas$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<C1286SJowARcXwM, Unit> $onDraw;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CanvasKt$Canvas$3(OooO0O0 oooO0O0, String str, Function1<? super C1286SJowARcXwM, Unit> function1, int i) {
        super(2);
        this.$modifier = oooO0O0;
        this.$contentDescription = str;
        this.$onDraw = function1;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        OooO0O0 oooO0O0 = this.$modifier;
        String str = this.$contentDescription;
        Function1<C1286SJowARcXwM, Unit> function1 = this.$onDraw;
        int i3 = this.$$changed | 1;
        C8255OooO0o0.OooOOO0(oooO0O0, "modifier");
        C8255OooO0o0.OooOOO0(str, "contentDescription");
        C8255OooO0o0.OooOOO0(function1, "onDraw");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1162737955);
        if ((i3 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooO0O0) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i3 & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(str) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function1) ? 256 : 128;
        }
        if ((i2 & 731) != 146 || !dxDJysLV5r.OoooO0()) {
            OooO0O0 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(oooO0O0, function1);
            dxDJysLV5r.o0ooOO0(1157296644);
            boolean OooO0oO = dxDJysLV5r.OooO0oO(str);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new CanvasKt$Canvas$2$1(str);
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            C9591OooOO0o.DxDJysLV5r(eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, false, (Function1) OooooOo), dxDJysLV5r);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new CanvasKt$Canvas$3(oooO0O0, str, function1, i3));
        }
    }
}
