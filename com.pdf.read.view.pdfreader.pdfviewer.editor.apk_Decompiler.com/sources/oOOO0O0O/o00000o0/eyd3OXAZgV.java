package oOOO0O0O.o00000O0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV extends C1239Oooo implements R7N8DF4OVS {
    private final Function1<C1286SJowARcXwM, Unit> onDraw;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(Function1 function1, Function1 function12) {
        super(function12);
        C8255OooO0o0.OooOOO0(function1, "onDraw");
        C8255OooO0o0.OooOOO0(function12, "inspectorInfo");
        this.onDraw = function1;
    }

    public final void OooOOO(C1200OooO0oO oooO0oO) {
        this.onDraw.invoke(oooO0oO);
        oooO0oO.DxDJysLV5r();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.onDraw, ((eyd3OXAZgV) obj).onDraw);
    }

    public final int hashCode() {
        return this.onDraw.hashCode();
    }
}
