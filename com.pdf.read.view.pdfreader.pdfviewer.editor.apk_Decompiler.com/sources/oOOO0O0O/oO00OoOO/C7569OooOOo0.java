package oOOO0O0O.oO00ooOo;

import io.grpc.ConnectivityState;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oO00ooOo.OooOOo0  reason: case insensitive filesystem */
public final class C7569OooOOo0 {
    private final ConnectivityState state;
    private final C7622o0000oO status;

    public C7569OooOOo0(ConnectivityState connectivityState, C7622o0000oO o0000oo) {
        C5505OooOOO0.OoooO0O(connectivityState, "state is null");
        this.state = connectivityState;
        C5505OooOOO0.OoooO0O(o0000oo, "status is null");
        this.status = o0000oo;
    }

    public static C7569OooOOo0 HISPj7KHQ7(ConnectivityState connectivityState) {
        C5505OooOOO0.Oooo0oO(connectivityState != ConnectivityState.TRANSIENT_FAILURE, "state is TRANSIENT_ERROR. Use forError() instead");
        return new C7569OooOOo0(connectivityState, C7622o0000oO.HISPj7KHQ7);
    }

    public final ConnectivityState Wja3o2vx62() {
        return this.state;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7569OooOOo0)) {
            return false;
        }
        C7569OooOOo0 oooOOo0 = (C7569OooOOo0) obj;
        return this.state.equals(oooOOo0.state) && this.status.equals(oooOOo0.status);
    }

    public final C7622o0000oO eyd3OXAZgV() {
        return this.status;
    }

    public final int hashCode() {
        return this.state.hashCode() ^ this.status.hashCode();
    }

    public final String toString() {
        if (this.status.OooO00o()) {
            return this.state.toString();
        }
        return this.state + "(" + this.status + ")";
    }
}
