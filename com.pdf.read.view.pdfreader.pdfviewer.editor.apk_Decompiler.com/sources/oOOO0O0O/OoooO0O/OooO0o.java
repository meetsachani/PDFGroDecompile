package oOOO0O0O.Ooooo0o;

import androidx.compose.foundation.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OOO.BsUTWEAMAI;
import oOOO0O0O.o0000OOO.DxDJysLV5r;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o implements Wja3o2vx62, eyd3OXAZgV, Function1 {
    private final Function1<C1174OooO0Oo, Unit> handler;
    private C1174OooO0Oo lastBounds;
    private Function1<? super C1174OooO0Oo, Unit> parent;

    public OooO0o(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "handler");
        this.handler = function1;
    }

    public final void OoooOO0(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        Function1<? super C1174OooO0Oo, Unit> function1 = (Function1) dxDJysLV5r.R7N8DF4OVS(R7N8DF4OVS.HISPj7KHQ7());
        if (!C8255OooO0o0.OooO0o(function1, this.parent)) {
            this.parent = function1;
        }
    }

    public final BsUTWEAMAI getKey() {
        return R7N8DF4OVS.HISPj7KHQ7();
    }

    public final Object getValue() {
        return this;
    }

    public final Object invoke(Object obj) {
        C1174OooO0Oo oooO0Oo = (C1174OooO0Oo) obj;
        this.lastBounds = oooO0Oo;
        this.handler.invoke(oooO0Oo);
        Function1<? super C1174OooO0Oo, Unit> function1 = this.parent;
        if (function1 != null) {
            function1.invoke(oooO0Oo);
        }
        return Unit.INSTANCE;
    }
}
