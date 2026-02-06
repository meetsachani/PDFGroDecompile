package oOOO0O0O.oOo0000O;

import io.grpc.ConnectivityState;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oOo0000O.Oooo0o  reason: case insensitive filesystem */
public final class C9626Oooo0o {
    private ArrayList<Object> listeners = new ArrayList<>();
    private volatile ConnectivityState state = ConnectivityState.IDLE;

    public final void HISPj7KHQ7(ConnectivityState connectivityState) {
        C5505OooOOO0.OoooO0O(connectivityState, "newState");
        if (this.state != connectivityState && this.state != ConnectivityState.SHUTDOWN) {
            this.state = connectivityState;
            if (!this.listeners.isEmpty()) {
                ArrayList<Object> arrayList = this.listeners;
                this.listeners = new ArrayList<>();
                Iterator<Object> it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    C2371HISPj7KHQ7.OooOo00(it2.next());
                    throw null;
                }
            }
        }
    }
}
