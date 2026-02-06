package oOOO0O0O.o0000Oo0;

import java.util.List;
import oOOO0O0O.o0000OOo.C1209OooOo0o;
import oOOO0O0O.o0000o0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.Ooooo00  reason: case insensitive filesystem */
public final class C1258Ooooo00 implements C1209OooOo0o {
    private final List<C1258Ooooo00> allScopes;
    private R7N8DF4OVS horizontalScrollAxisRange = null;
    private Float oldXValue = null;
    private Float oldYValue = null;
    private final int semanticsNodeId;
    private R7N8DF4OVS verticalScrollAxisRange = null;

    public C1258Ooooo00(int i, List list) {
        C8255OooO0o0.OooOOO0(list, "allScopes");
        this.semanticsNodeId = i;
        this.allScopes = list;
    }

    public final R7N8DF4OVS BsUTWEAMAI() {
        return this.verticalScrollAxisRange;
    }

    public final int DxDJysLV5r() {
        return this.semanticsNodeId;
    }

    public final R7N8DF4OVS HISPj7KHQ7() {
        return this.horizontalScrollAxisRange;
    }

    public final boolean OooOoo0() {
        return this.allScopes.contains(this);
    }

    public final void OyIbF7L6XB(R7N8DF4OVS r7n8df4ovs) {
        this.verticalScrollAxisRange = r7n8df4ovs;
    }

    public final void R7N8DF4OVS(R7N8DF4OVS r7n8df4ovs) {
        this.horizontalScrollAxisRange = r7n8df4ovs;
    }

    public final void SJowARcXwM(Float f) {
        this.oldYValue = f;
    }

    public final Float Wja3o2vx62() {
        return this.oldXValue;
    }

    public final void cWbN6pumKk(Float f) {
        this.oldXValue = f;
    }

    public final Float eyd3OXAZgV() {
        return this.oldYValue;
    }
}
