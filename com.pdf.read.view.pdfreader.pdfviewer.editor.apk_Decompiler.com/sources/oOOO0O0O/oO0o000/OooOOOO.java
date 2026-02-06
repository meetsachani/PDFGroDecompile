package oOOO0O0O.oO0O000;

import io.grpc.ChannelLogger$ChannelLogLevel;
import io.grpc.ConnectivityState;
import java.net.SocketAddress;
import java.util.List;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7551HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7555OooO0OO;
import oOOO0O0O.oO00ooOo.C7569OooOOo0;
import oOOO0O0O.oO00ooOo.C7578OooOoOO;
import oOOO0O0O.oO00ooOo.C7599OoooOo0;
import oOOO0O0O.oO00ooOo.C7601OoooOoo;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7609OoooooO;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OoOo0;

public final class OooOOOO extends Wja3o2vx62 {
    public final /* synthetic */ C7672OooOOo HISPj7KHQ7;
    private C7667OooO0o0 addressTracker;
    private final C7609OoooooO delegate;
    /* access modifiers changed from: private */
    public boolean ejected;
    /* access modifiers changed from: private */
    public C7569OooOOo0 lastSubchannelState;
    private final C7555OooO0OO logger;
    private o0OoOo0 subchannelStateListener;

    public OooOOOO(C7672OooOOo oooOOo, C7601OoooOoo ooooOoo, C7604OooooO0 oooooO0) {
        this.HISPj7KHQ7 = oooOOo;
        o0OoOo0 o0oooo0 = (o0OoOo0) ooooOoo.eyd3OXAZgV();
        if (o0oooo0 != null) {
            this.subchannelStateListener = o0oooo0;
            OooOOO oooOOO = new OooOOO(this, o0oooo0);
            C7599OoooOo0 DxDJysLV5r = ooooOoo.DxDJysLV5r();
            DxDJysLV5r.Wja3o2vx62(oooOOO);
            this.delegate = oooooO0.HISPj7KHQ7(DxDJysLV5r.eyd3OXAZgV());
        } else {
            this.delegate = oooooO0.HISPj7KHQ7(ooooOoo);
        }
        this.logger = this.delegate.DxDJysLV5r();
    }

    public final C7609OoooooO OooO00o() {
        return this.delegate;
    }

    public final void OooO0Oo() {
        this.addressTracker = null;
    }

    public final boolean OooO0o() {
        return this.ejected;
    }

    public final void OooO0o0() {
        this.ejected = true;
        o0OoOo0 o0oooo0 = this.subchannelStateListener;
        C7622o0000oO o0000oo = C7622o0000oO.OooO00o;
        C5505OooOOO0.Oooo0oO(true ^ o0000oo.OooO00o(), "The error status must not be OK");
        o0oooo0.HISPj7KHQ7(new C7569OooOOo0(ConnectivityState.TRANSIENT_FAILURE, o0000oo));
        this.logger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.INFO, "Subchannel ejected: {0}", this);
    }

    public final void OooO0oO(C7667OooO0o0 oooO0o0) {
        this.addressTracker = oooO0o0;
    }

    public final void OooO0oo() {
        this.ejected = false;
        C7569OooOOo0 oooOOo0 = this.lastSubchannelState;
        if (oooOOo0 != null) {
            this.subchannelStateListener.HISPj7KHQ7(oooOOo0);
            this.logger.Wja3o2vx62(ChannelLogger$ChannelLogLevel.INFO, "Subchannel unejected: {0}", this);
        }
    }

    public final void OyIbF7L6XB(List list) {
        boolean OooO00o = C7672OooOOo.OooO00o(Wja3o2vx62());
        C7672OooOOo oooOOo = this.HISPj7KHQ7;
        if (OooO00o && C7672OooOOo.OooO00o(list)) {
            if (oooOOo.BsUTWEAMAI.containsValue(this.addressTracker)) {
                this.addressTracker.OyIbF7L6XB(this);
            }
            SocketAddress socketAddress = (SocketAddress) ((C7578OooOoOO) list.get(0)).HISPj7KHQ7().get(0);
            OooO0o oooO0o = oooOOo.BsUTWEAMAI;
            if (oooO0o.containsKey(socketAddress)) {
                ((C7667OooO0o0) oooO0o.get(socketAddress)).Wja3o2vx62(this);
            }
        } else if (!C7672OooOOo.OooO00o(Wja3o2vx62()) || C7672OooOOo.OooO00o(list)) {
            if (!C7672OooOOo.OooO00o(Wja3o2vx62()) && C7672OooOOo.OooO00o(list)) {
                SocketAddress socketAddress2 = (SocketAddress) ((C7578OooOoOO) list.get(0)).HISPj7KHQ7().get(0);
                if (oooOOo.BsUTWEAMAI.containsKey(socketAddress2)) {
                    ((C7667OooO0o0) oooOOo.BsUTWEAMAI.get(socketAddress2)).Wja3o2vx62(this);
                }
            }
        } else if (oooOOo.BsUTWEAMAI.containsKey(HISPj7KHQ7().HISPj7KHQ7().get(0))) {
            C7667OooO0o0 oooO0o0 = (C7667OooO0o0) oooOOo.BsUTWEAMAI.get(HISPj7KHQ7().HISPj7KHQ7().get(0));
            oooO0o0.OyIbF7L6XB(this);
            oooO0o0.OooO00o();
        }
        this.delegate.OyIbF7L6XB(list);
    }

    public final void SJowARcXwM(o0OoOo0 o0oooo0) {
        if (this.subchannelStateListener != null) {
            OooO00o().SJowARcXwM(o0oooo0);
            return;
        }
        this.subchannelStateListener = o0oooo0;
        OooO00o().SJowARcXwM(new OooOOO(this, o0oooo0));
    }

    public final void cWbN6pumKk() {
        C7667OooO0o0 oooO0o0 = this.addressTracker;
        if (oooO0o0 != null) {
            oooO0o0.OyIbF7L6XB(this);
        }
        super.cWbN6pumKk();
    }

    public final C7616eyd3OXAZgV eyd3OXAZgV() {
        if (this.addressTracker == null) {
            return this.delegate.eyd3OXAZgV();
        }
        C7616eyd3OXAZgV eyd3OXAZgV = this.delegate.eyd3OXAZgV();
        eyd3OXAZgV.getClass();
        C7551HISPj7KHQ7 hISPj7KHQ7 = new C7551HISPj7KHQ7(eyd3OXAZgV);
        hISPj7KHQ7.eyd3OXAZgV(C7672OooOOo.ADDRESS_TRACKER_ATTR_KEY, this.addressTracker);
        return hISPj7KHQ7.HISPj7KHQ7();
    }

    public final String toString() {
        return "OutlierDetectionSubchannel{addresses=" + this.delegate.Wja3o2vx62() + '}';
    }
}
