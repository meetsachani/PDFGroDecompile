package oOOO0O0O.o00000O0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Oo0.C1239Oooo;
import oOOO0O0O.o0000Ooo.C1277BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM extends C1239Oooo implements R7N8DF4OVS {
    private final Function1<C1277BsUTWEAMAI, Unit> onDraw;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SJowARcXwM(Function1 function1, Function1 function12) {
        super(function12);
        C8255OooO0o0.OooOOO0(function12, "inspectorInfo");
        this.onDraw = function1;
    }

    public final void OooOOO(C1200OooO0oO oooO0oO) {
        this.onDraw.invoke(oooO0oO);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SJowARcXwM)) {
            return false;
        }
        return C8255OooO0o0.OooO0o(this.onDraw, ((SJowARcXwM) obj).onDraw);
    }

    public final int hashCode() {
        return this.onDraw.hashCode();
    }
}
