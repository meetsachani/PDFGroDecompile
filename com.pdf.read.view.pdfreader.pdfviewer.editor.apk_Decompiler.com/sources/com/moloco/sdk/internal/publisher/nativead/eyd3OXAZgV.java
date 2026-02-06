package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.nativead.model.C6897OooO0o0;
import com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV {
    public final R7N8DF4OVS HISPj7KHQ7;
    public final SJowARcXwM Wja3o2vx62;
    public final C6897OooO0o0 eyd3OXAZgV;

    public eyd3OXAZgV(R7N8DF4OVS r7n8df4ovs, SJowARcXwM sJowARcXwM, C6897OooO0o0 oooO0o0) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "bid");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "ortbResponse");
        C8255OooO0o0.OooOOO0(oooO0o0, "preparedAssets");
        this.HISPj7KHQ7 = r7n8df4ovs;
        this.Wja3o2vx62 = sJowARcXwM;
        this.eyd3OXAZgV = oooO0o0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, eyd3oxazgv.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, eyd3oxazgv.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, eyd3oxazgv.eyd3OXAZgV);
    }

    public final int hashCode() {
        int hashCode = this.Wja3o2vx62.hashCode();
        return this.eyd3OXAZgV.hashCode() + ((hashCode + (this.HISPj7KHQ7.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LoadedNativeAd(bid=" + this.HISPj7KHQ7 + ", ortbResponse=" + this.Wja3o2vx62 + ", preparedAssets=" + this.eyd3OXAZgV + ')';
    }
}
