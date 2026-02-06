package oOOO0O0O.o0000OOo;

import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.node.R7N8DF4OVS;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000OOo.OooO0oo  reason: case insensitive filesystem */
public abstract class C1201OooO0oo {
    private boolean isAttached;
    private final R7N8DF4OVS layoutNodeWrapper;
    private final OooO0O0 modifier;
    private C1201OooO0oo next;

    public C1201OooO0oo(R7N8DF4OVS r7n8df4ovs, OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "layoutNodeWrapper");
        C8255OooO0o0.OooOOO0(oooO0O0, "modifier");
        this.layoutNodeWrapper = r7n8df4ovs;
        this.modifier = oooO0O0;
    }

    public final long BsUTWEAMAI() {
        return this.layoutNodeWrapper.OooOO0O();
    }

    public final C1201OooO0oo DxDJysLV5r() {
        return this.next;
    }

    public final BsUTWEAMAI HISPj7KHQ7() {
        return this.layoutNodeWrapper.o0ooOoO();
    }

    public final void OyIbF7L6XB(C1201OooO0oo oooO0oo) {
        this.next = oooO0oo;
    }

    public final boolean R7N8DF4OVS() {
        return this.isAttached;
    }

    public void SJowARcXwM() {
        this.isAttached = false;
    }

    public final R7N8DF4OVS Wja3o2vx62() {
        return this.layoutNodeWrapper;
    }

    public void cWbN6pumKk() {
        this.isAttached = true;
    }

    public final OooO0O0 eyd3OXAZgV() {
        return this.modifier;
    }
}
