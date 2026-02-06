package oOOO0O0O.oOo0000O;

import io.grpc.ConnectivityState;
import java.util.logging.Level;
import oOOO0O0O.oO00ooOo.C7569OooOOo0;
import oOOO0O0O.oO00ooOo.o0OoOo0;

/* renamed from: oOOO0O0O.oOo0000O.o000OO0o  reason: case insensitive filesystem */
public final class C9675o000OO0o implements o0OoOo0 {
    public final /* synthetic */ C9679o000Oo0O HISPj7KHQ7;
    /* access modifiers changed from: private */
    public C7569OooOOo0 healthStateInfo = C7569OooOOo0.HISPj7KHQ7(ConnectivityState.IDLE);
    /* access modifiers changed from: private */
    public C9678o000Oo00 subchannelData;

    public C9675o000OO0o(C9679o000Oo0O o000oo0o) {
        this.HISPj7KHQ7 = o000oo0o;
    }

    public final void HISPj7KHQ7(C7569OooOOo0 oooOOo0) {
        C9679o000Oo0O.log.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{oooOOo0, this.subchannelData.subchannel});
        this.healthStateInfo = oooOOo0;
        C9679o000Oo0O o000oo0o = this.HISPj7KHQ7;
        if (o000oo0o.addressIndex.eyd3OXAZgV() && ((C9678o000Oo00) o000oo0o.subchannels.get(o000oo0o.addressIndex.HISPj7KHQ7())).healthListener == this) {
            o000oo0o.OooO0oO(this.subchannelData);
        }
    }
}
