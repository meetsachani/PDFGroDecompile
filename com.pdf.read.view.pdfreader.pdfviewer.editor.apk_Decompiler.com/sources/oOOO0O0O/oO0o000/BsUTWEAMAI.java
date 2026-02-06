package oOOO0O0O.oO0O000;

import io.grpc.ConnectivityState;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7602Ooooo00;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7607Oooooo;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7629ooOO;
import oOOO0O0O.oOo0000O.C9605OooO0oo;

public final class BsUTWEAMAI extends C7629ooOO {
    public static final C9605OooO0oo BsUTWEAMAI = new C9605OooO0oo(1);
    private C7602Ooooo00 currentBalancerFactory;
    /* access modifiers changed from: private */
    public C7629ooOO currentLb;
    /* access modifiers changed from: private */
    public boolean currentLbIsReady;
    /* access modifiers changed from: private */
    public final C7629ooOO defaultBalancer;
    /* access modifiers changed from: private */
    public final C7604OooooO0 helper;
    private C7602Ooooo00 pendingBalancerFactory;
    /* access modifiers changed from: private */
    public C7629ooOO pendingLb;
    /* access modifiers changed from: private */
    public C7610Ooooooo pendingPicker;
    /* access modifiers changed from: private */
    public ConnectivityState pendingState;

    public BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7) {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this);
        this.defaultBalancer = eyd3oxazgv;
        this.currentLb = eyd3oxazgv;
        this.pendingLb = eyd3oxazgv;
        this.helper = hISPj7KHQ7;
    }

    public final void BsUTWEAMAI() {
        OooO0o().BsUTWEAMAI();
    }

    public final void DxDJysLV5r(C7607Oooooo oooooo) {
        OooO0o().DxDJysLV5r(oooooo);
    }

    public final C7629ooOO OooO0o() {
        C7629ooOO oooo = this.pendingLb;
        return oooo == this.defaultBalancer ? this.currentLb : oooo;
    }

    public final void OooO0oO() {
        this.helper.R7N8DF4OVS(this.pendingState, this.pendingPicker);
        this.currentLb.R7N8DF4OVS();
        this.currentLb = this.pendingLb;
        this.currentBalancerFactory = this.pendingBalancerFactory;
        this.pendingLb = this.defaultBalancer;
        this.pendingBalancerFactory = null;
    }

    public final void OooO0oo(C7602Ooooo00 ooooo00) {
        C5505OooOOO0.OoooO0O(ooooo00, "newBalancerFactory");
        if (!ooooo00.equals(this.pendingBalancerFactory)) {
            this.pendingLb.R7N8DF4OVS();
            this.pendingLb = this.defaultBalancer;
            this.pendingBalancerFactory = null;
            this.pendingState = ConnectivityState.CONNECTING;
            this.pendingPicker = BsUTWEAMAI;
            if (!ooooo00.equals(this.currentBalancerFactory)) {
                DxDJysLV5r dxDJysLV5r = new DxDJysLV5r(this);
                C7629ooOO HISPj7KHQ7 = ooooo00.HISPj7KHQ7(dxDJysLV5r);
                dxDJysLV5r.HISPj7KHQ7 = HISPj7KHQ7;
                this.pendingLb = HISPj7KHQ7;
                this.pendingBalancerFactory = ooooo00;
                if (!this.currentLbIsReady) {
                    OooO0oO();
                }
            }
        }
    }

    public final void R7N8DF4OVS() {
        this.pendingLb.R7N8DF4OVS();
        this.currentLb.R7N8DF4OVS();
    }

    public final boolean Wja3o2vx62() {
        return OooO0o().Wja3o2vx62();
    }

    public final void eyd3OXAZgV(C7622o0000oO o0000oo) {
        OooO0o().eyd3OXAZgV(o0000oo);
    }

    public final String toString() {
        C5376OooOOO0 o000oOoO = C3595DxDJysLV5r.o000oOoO(this);
        o000oOoO.eyd3OXAZgV(OooO0o(), "delegate");
        return o000oOoO.toString();
    }
}
