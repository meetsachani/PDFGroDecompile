package oOOO0O0O.o00Ooo00;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class cWbN6pumKk {
    private boolean attached;
    private final SJowARcXwM owner;
    private final R7N8DF4OVS savedStateRegistry = new R7N8DF4OVS();

    public cWbN6pumKk(SJowARcXwM sJowARcXwM) {
        this.owner = sJowARcXwM;
    }

    public final void DxDJysLV5r(Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outBundle");
        this.savedStateRegistry.R7N8DF4OVS(bundle);
    }

    public final R7N8DF4OVS HISPj7KHQ7() {
        return this.savedStateRegistry;
    }

    public final void Wja3o2vx62() {
        Lifecycle lifecycle = this.owner.getLifecycle();
        if (lifecycle.getCurrentState() == Lifecycle.State.INITIALIZED) {
            lifecycle.addObserver(new Wja3o2vx62(this.owner));
            this.savedStateRegistry.DxDJysLV5r(lifecycle);
            this.attached = true;
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
    }

    public final void eyd3OXAZgV(Bundle bundle) {
        if (!this.attached) {
            Wja3o2vx62();
        }
        Lifecycle lifecycle = this.owner.getLifecycle();
        if (!lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            this.savedStateRegistry.BsUTWEAMAI(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.getCurrentState()).toString());
    }
}
