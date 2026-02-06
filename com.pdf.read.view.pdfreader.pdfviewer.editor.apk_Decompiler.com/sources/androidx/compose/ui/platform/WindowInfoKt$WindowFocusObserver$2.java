package androidx.compose.ui.platform;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000Oo0.C1270o0ooOO0;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class WindowInfoKt$WindowFocusObserver$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function1<Boolean, Unit> $onWindowFocusChanged;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowInfoKt$WindowFocusObserver$2(Function1<? super Boolean, Unit> function1, int i) {
        super(2);
        this.$onWindowFocusChanged = function1;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        Function1<Boolean, Unit> function1 = this.$onWindowFocusChanged;
        int i3 = this.$$changed | 1;
        C8255OooO0o0.OooOOO0(function1, "onWindowFocusChanged");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(127829799);
        if ((i3 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(function1) ? 4 : 2) | i3;
        } else {
            i2 = i3;
        }
        if ((i2 & 11) != 2 || !dxDJysLV5r.OoooO0()) {
            C1270o0ooOO0 o0oooo0 = (C1270o0ooOO0) dxDJysLV5r.OooOOOO(OooO0O0.OooO0o());
            C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(function1, dxDJysLV5r);
            dxDJysLV5r.o0ooOO0(511388516);
            boolean OooO0oO = dxDJysLV5r.OooO0oO(o0oooo0) | dxDJysLV5r.OooO0oO(OyIbF7L6XB);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new WindowInfoKt$WindowFocusObserver$1$1(o0oooo0, OyIbF7L6XB, (C9872eyd3OXAZgV<? super WindowInfoKt$WindowFocusObserver$1$1>) null);
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            C3017OooOo.BsUTWEAMAI(o0oooo0, (Function2) OooooOo, dxDJysLV5r);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new WindowInfoKt$WindowFocusObserver$2(function1, i3));
        }
    }
}
