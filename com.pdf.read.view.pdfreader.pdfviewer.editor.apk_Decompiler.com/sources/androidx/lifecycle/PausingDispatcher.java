package androidx.lifecycle;

import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public final class PausingDispatcher extends eyd3OXAZgV {
    public final DispatchQueue dispatchQueue = new DispatchQueue();

    public void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        C8255OooO0o0.OooOOO0(runnable, "block");
        this.dispatchQueue.dispatchAndEnqueue(sJowARcXwM, runnable);
    }

    public boolean isDispatchNeeded(C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        int i = C8374OooOooO.HISPj7KHQ7;
        if (C8562OooO0oo.HISPj7KHQ7.OooO0O0().isDispatchNeeded(sJowARcXwM)) {
            return true;
        }
        return !this.dispatchQueue.canRun();
    }
}
