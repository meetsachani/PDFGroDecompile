package oOOO0O0O.oOo0000O;

import io.grpc.ConnectivityState;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

public final class o0O0O00 implements Runnable {
    public final /* synthetic */ C7622o0000oO o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ o00000O o0000OOO;

    public /* synthetic */ o0O0O00(o00000O o00000o, C7622o0000oO o0000oo, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = o00000o;
        this.o0000OO = o0000oo;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                o00000O o00000o = this.o0000OOO;
                ConnectivityState Wja3o2vx62 = o00000o.state.Wja3o2vx62();
                ConnectivityState connectivityState = ConnectivityState.SHUTDOWN;
                if (Wja3o2vx62 != connectivityState) {
                    C7622o0000oO o0000oo = this.o0000OO;
                    o00000o.shutdownReason = o0000oo;
                    o000O0O OooO00o = o00000o.activeTransport;
                    C9627Oooo0o0 OooO0OO = o00000o.pendingTransport;
                    o00000o.activeTransport = null;
                    o00000o.pendingTransport = null;
                    o00000O.OooOo0O(o00000o, connectivityState);
                    o00000o.addressIndex.R7N8DF4OVS();
                    if (o00000o.transports.isEmpty()) {
                        o00000O.OooOOO(o00000o);
                    }
                    o00000O.OooOoO0(o00000o);
                    if (o00000o.shutdownDueToUpdateTask != null) {
                        o00000o.shutdownDueToUpdateTask.HISPj7KHQ7();
                        o00000o.shutdownDueToUpdateTransport.DxDJysLV5r(o0000oo);
                        o00000o.shutdownDueToUpdateTask = null;
                        o00000o.shutdownDueToUpdateTransport = null;
                    }
                    if (OooO00o != null) {
                        OooO00o.DxDJysLV5r(o0000oo);
                    }
                    if (OooO0OO != null) {
                        OooO0OO.DxDJysLV5r(o0000oo);
                        return;
                    }
                    return;
                }
                return;
            default:
                Iterator it2 = new ArrayList(this.o0000OOO.transports).iterator();
                while (it2.hasNext()) {
                    ((o000O0O) it2.next()).BsUTWEAMAI(this.o0000OO);
                }
                return;
        }
    }
}
