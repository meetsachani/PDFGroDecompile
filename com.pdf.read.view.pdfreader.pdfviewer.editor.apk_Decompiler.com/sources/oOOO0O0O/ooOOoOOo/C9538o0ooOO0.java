package oOOO0O0O.oOOOOooO;

import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import zendesk.core.AuthenticationType;

/* renamed from: oOOO0O0O.oOOOOooO.o0ooOO0  reason: case insensitive filesystem */
public final class C9538o0ooOO0 {
    private final AuthenticationType authenticationType;
    private final C9474OooOO0o helpCenterSettings;
    private final o0ooOOo mobileSettings;

    public C9538o0ooOO0(o0ooOOo o0ooooo, C9474OooOO0o oooOO0o, AuthenticationType authenticationType2) {
        this.mobileSettings = o0ooooo;
        this.helpCenterSettings = oooOO0o;
        this.authenticationType = authenticationType2;
    }

    public final String BsUTWEAMAI() {
        o0ooOOo o0ooooo = this.mobileSettings;
        return (o0ooooo == null || !C7545DxDJysLV5r.HISPj7KHQ7(o0ooooo.BsUTWEAMAI())) ? "" : this.mobileSettings.BsUTWEAMAI();
    }

    public final String DxDJysLV5r() {
        o0ooOOo o0ooooo = this.mobileSettings;
        return (o0ooooo == null || !C7545DxDJysLV5r.HISPj7KHQ7(o0ooooo.DxDJysLV5r())) ? "https://www.zendesk.com/embeddables" : this.mobileSettings.DxDJysLV5r();
    }

    public final C9521cWbN6pumKk HISPj7KHQ7() {
        o0ooOOo o0ooooo = this.mobileSettings;
        if (o0ooooo == null || o0ooooo.Wja3o2vx62() == null) {
            return null;
        }
        return this.mobileSettings.Wja3o2vx62();
    }

    public final boolean OooO00o() {
        o0ooOOo o0ooooo = this.mobileSettings;
        return o0ooooo == null || o0ooooo.R7N8DF4OVS();
    }

    public final boolean OooO0O0() {
        o0ooOOo o0ooooo = this.mobileSettings;
        return o0ooooo == null || o0ooooo.cWbN6pumKk();
    }

    public final boolean OooO0OO() {
        o0ooOOo o0ooooo = this.mobileSettings;
        return o0ooooo != null && o0ooooo.SJowARcXwM();
    }

    public final boolean OyIbF7L6XB() {
        C9474OooOO0o oooOO0o = this.helpCenterSettings;
        return oooOO0o != null && oooOO0o.DxDJysLV5r();
    }

    public final boolean R7N8DF4OVS() {
        return this.helpCenterSettings != null;
    }

    public final boolean SJowARcXwM() {
        return R7N8DF4OVS() && this.helpCenterSettings.eyd3OXAZgV();
    }

    public final AuthenticationType Wja3o2vx62() {
        return this.authenticationType;
    }

    public final boolean cWbN6pumKk() {
        o0ooOOo o0ooooo = this.mobileSettings;
        C9517OyIbF7L6XB eyd3OXAZgV = (o0ooooo == null || o0ooooo.eyd3OXAZgV() == null) ? null : this.mobileSettings.eyd3OXAZgV();
        return eyd3OXAZgV != null && eyd3OXAZgV.Wja3o2vx62();
    }

    public final String eyd3OXAZgV() {
        C9474OooOO0o oooOO0o = this.helpCenterSettings;
        return (oooOO0o == null || oooOO0o.Wja3o2vx62() == null) ? "" : this.helpCenterSettings.Wja3o2vx62();
    }
}
