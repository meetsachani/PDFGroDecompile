package oOOO0O0O.Ooooo0o;

import androidx.compose.ui.node.R7N8DF4OVS;
import com.ironsource.e9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OO.C1180OooOOo;
import oOOO0O0O.o0000OOO.DxDJysLV5r;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo0o.OooO0o0  reason: case insensitive filesystem */
public final class C0890OooO0o0 implements Wja3o2vx62, C1180OooOOo {
    private C1174OooO0Oo layoutCoordinates;
    private Function1<? super C1174OooO0Oo, Unit> observer;

    public final void OooOoOO(C1174OooO0Oo oooO0Oo) {
        Function1<? super C1174OooO0Oo, Unit> function1;
        C8255OooO0o0.OooOOO0(oooO0Oo, e9.f);
        this.layoutCoordinates = oooO0Oo;
        if (((R7N8DF4OVS) oooO0Oo).o00000Oo()) {
            C1174OooO0Oo oooO0Oo2 = this.layoutCoordinates;
            if (oooO0Oo2 != null && ((R7N8DF4OVS) oooO0Oo2).o00000Oo() && (function1 = this.observer) != null) {
                function1.invoke(this.layoutCoordinates);
                return;
            }
            return;
        }
        Function1<? super C1174OooO0Oo, Unit> function12 = this.observer;
        if (function12 != null) {
            function12.invoke(null);
        }
    }

    public final void OoooOO0(DxDJysLV5r dxDJysLV5r) {
        Function1<? super C1174OooO0Oo, Unit> function1;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        Function1<? super C1174OooO0Oo, Unit> function12 = (Function1) dxDJysLV5r.R7N8DF4OVS(androidx.compose.foundation.R7N8DF4OVS.HISPj7KHQ7());
        if (function12 == null && (function1 = this.observer) != null) {
            function1.invoke(null);
        }
        this.observer = function12;
    }
}
