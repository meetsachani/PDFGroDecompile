package oOOO0O0O.oOo0000O;

import io.grpc.ConnectivityState;
import oOOO0O0O.oO00ooOo.C7609OoooooO;

/* renamed from: oOOO0O0O.oOo0000O.o000Oo00  reason: case insensitive filesystem */
public final class C9678o000Oo00 {
    private boolean completedConnectivityAttempt = false;
    /* access modifiers changed from: private */
    public final C9675o000OO0o healthListener;
    /* access modifiers changed from: private */
    public ConnectivityState state;
    /* access modifiers changed from: private */
    public final C7609OoooooO subchannel;

    public C9678o000Oo00(C7609OoooooO ooooooO, ConnectivityState connectivityState, C9675o000OO0o o000oo0o) {
        this.subchannel = ooooooO;
        this.state = connectivityState;
        this.healthListener = o000oo0o;
    }

    public static void HISPj7KHQ7(C9678o000Oo00 o000oo00, ConnectivityState connectivityState) {
        o000oo00.state = connectivityState;
        if (connectivityState == ConnectivityState.READY || connectivityState == ConnectivityState.TRANSIENT_FAILURE) {
            o000oo00.completedConnectivityAttempt = true;
        } else if (connectivityState == ConnectivityState.IDLE) {
            o000oo00.completedConnectivityAttempt = false;
        }
    }

    public static ConnectivityState eyd3OXAZgV(C9678o000Oo00 o000oo00) {
        return o000oo00.healthListener.healthStateInfo.Wja3o2vx62();
    }

    public final ConnectivityState R7N8DF4OVS() {
        return this.state;
    }

    public final boolean SJowARcXwM() {
        return this.completedConnectivityAttempt;
    }

    public final C7609OoooooO cWbN6pumKk() {
        return this.subchannel;
    }
}
