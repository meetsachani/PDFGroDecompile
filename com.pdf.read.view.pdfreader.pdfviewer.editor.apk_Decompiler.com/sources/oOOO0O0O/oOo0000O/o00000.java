package oOOO0O0O.oOo0000O;

import io.grpc.ConnectivityState;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7622o0000oO;

public final class o00000 implements Runnable {
    public final /* synthetic */ C4023Wja3o2vx62 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ o00000(C4023Wja3o2vx62 wja3o2vx62, int i) {
        this.o0000OO0 = i;
        this.o0000OO = wja3o2vx62;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C4023Wja3o2vx62 wja3o2vx62 = this.o0000OO;
                ((o00000O) wja3o2vx62.o0000OOO).reconnectPolicy = null;
                o00000O o00000o = (o00000O) wja3o2vx62.o0000OOO;
                C7622o0000oO OooOO0O = o00000o.shutdownReason;
                C9627Oooo0o0 oooo0o0 = (C9627Oooo0o0) wja3o2vx62.o0000OO;
                if (OooOO0O != null) {
                    C5505OooOOO0.OoooOoO(o00000o.activeTransport == null, "Unexpected non-null activeTransport");
                    oooo0o0.DxDJysLV5r(o00000o.shutdownReason);
                    return;
                } else if (o00000o.pendingTransport == oooo0o0) {
                    o00000o.activeTransport = (o000000) oooo0o0;
                    o00000o.pendingTransport = null;
                    o00000O.OooOo0O(o00000o, ConnectivityState.READY);
                    return;
                } else {
                    return;
                }
            default:
                C4023Wja3o2vx62 wja3o2vx622 = this.o0000OO;
                ((o00000O) wja3o2vx622.o0000OOO).transports.remove((C9627Oooo0o0) wja3o2vx622.o0000OO);
                if (((o00000O) wja3o2vx622.o0000OOO).state.Wja3o2vx62() == ConnectivityState.SHUTDOWN && ((o00000O) wja3o2vx622.o0000OOO).transports.isEmpty()) {
                    o00000O.OooOOO((o00000O) wja3o2vx622.o0000OOO);
                    return;
                }
                return;
        }
    }
}
