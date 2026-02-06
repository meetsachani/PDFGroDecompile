package oOOO0O0O.o000000;

import androidx.compose.runtime.snapshots.Wja3o2vx62;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public final class R7N8DF4OVS extends SJowARcXwM {
    private final Function1<Object, Unit> readObserver;
    private int snapshots = 1;

    public R7N8DF4OVS(int i, Wja3o2vx62 wja3o2vx62, Function1 function1) {
        super(i, wja3o2vx62);
        this.readObserver = function1;
    }

    public final void DxDJysLV5r() {
        if (!BsUTWEAMAI()) {
            OooO0o0();
            super.DxDJysLV5r();
        }
    }

    public final Function1 OooO0O0() {
        return null;
    }

    public final void OooO0Oo() {
        this.snapshots++;
    }

    public final void OooO0o() {
    }

    public final void OooO0o0() {
        int i = this.snapshots - 1;
        this.snapshots = i;
        if (i == 0) {
            Wja3o2vx62();
        }
    }

    public final void OooO0oO(C1073OooOOo oooOOo) {
        int i = eyd3OXAZgV.HISPj7KHQ7;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot".toString());
    }

    public final SJowARcXwM OooOOOO(Function1 function1) {
        eyd3OXAZgV.OooO0o(this);
        return new DxDJysLV5r(R7N8DF4OVS(), cWbN6pumKk(), eyd3OXAZgV.OooOOOO(function1, this.readObserver, true), this);
    }

    public final boolean OyIbF7L6XB() {
        return true;
    }

    public final Function1 SJowARcXwM() {
        return this.readObserver;
    }
}
