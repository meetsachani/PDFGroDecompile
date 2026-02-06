package oOOO0O0O.oO0O000;

import io.grpc.ConnectivityState;
import java.util.logging.Level;
import oOOO0O0O.oO00ooOo.C7603Ooooo0o;
import oOOO0O0O.oO00ooOo.C7607Oooooo;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;
import oOOO0O0O.oO00ooOo.o00O0O;

public final class OooO00o {
    public final /* synthetic */ OooO0OO HISPj7KHQ7;
    private final Object config;
    /* access modifiers changed from: private */
    public C7610Ooooooo currentPicker;
    /* access modifiers changed from: private */
    public ConnectivityState currentState;
    /* access modifiers changed from: private */
    public boolean deactivated = false;
    /* access modifiers changed from: private */
    public final Object key;
    /* access modifiers changed from: private */
    public final BsUTWEAMAI lb;
    private final o00O0O policyProvider;
    private C7607Oooooo resolvedAddresses;

    public OooO00o(OooO0OO oooO0OO, OooO0O0 oooO0O0, o00O0O o00o0o, C7603Ooooo0o ooooo0o) {
        this.HISPj7KHQ7 = oooO0OO;
        this.key = oooO0O0;
        this.policyProvider = o00o0o;
        this.currentPicker = ooooo0o;
        this.config = null;
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(new OyIbF7L6XB(this));
        this.lb = bsUTWEAMAI;
        this.currentState = ConnectivityState.CONNECTING;
        this.resolvedAddresses = null;
        bsUTWEAMAI.OooO0oo(o00o0o);
    }

    public final boolean OooO00o() {
        return this.deactivated;
    }

    public final void OooO0O0() {
        this.deactivated = false;
    }

    public final void OooO0OO(C7607Oooooo oooooo) {
        this.resolvedAddresses = oooooo;
    }

    public final void OooO0Oo() {
        this.lb.R7N8DF4OVS();
        this.currentState = ConnectivityState.SHUTDOWN;
        OooO0OO.logger.log(Level.FINE, "Child balancer {0} deleted", this.key);
    }

    public final ConnectivityState OyIbF7L6XB() {
        return this.currentState;
    }

    public final void R7N8DF4OVS() {
        if (!this.deactivated) {
            this.HISPj7KHQ7.childLbStates.remove(this.key);
            this.deactivated = true;
            OooO0OO.logger.log(Level.FINE, "Child balancer {0} deactivated", this.key);
        }
    }

    public final C7610Ooooooo SJowARcXwM() {
        return this.currentPicker;
    }

    public final Object cWbN6pumKk() {
        return this.config;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address = ");
        sb.append(this.key);
        sb.append(", state = ");
        sb.append(this.currentState);
        sb.append(", picker type: ");
        sb.append(this.currentPicker.getClass());
        sb.append(", lb: ");
        sb.append(this.lb.OooO0o().getClass());
        sb.append(this.deactivated ? ", deactivated" : "");
        return sb.toString();
    }
}
