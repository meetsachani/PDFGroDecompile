package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r {
    public final List HISPj7KHQ7;
    public final List Wja3o2vx62;
    public final List eyd3OXAZgV;

    public DxDJysLV5r(List list, List list2, List list3) {
        C8255OooO0o0.OooOOO0(list2, "errorUrls");
        this.HISPj7KHQ7 = list;
        this.Wja3o2vx62 = list2;
        this.eyd3OXAZgV = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DxDJysLV5r)) {
            return false;
        }
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, dxDJysLV5r.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, dxDJysLV5r.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, dxDJysLV5r.eyd3OXAZgV);
    }

    public final int hashCode() {
        return this.eyd3OXAZgV.hashCode() + C0810OooO0o.BsUTWEAMAI(this.HISPj7KHQ7.hashCode() * 31, 31, this.Wja3o2vx62);
    }

    public final String toString() {
        return "AggregatedWrapperChainAdData(impressions=" + this.HISPj7KHQ7 + ", errorUrls=" + this.Wja3o2vx62 + ", creativesPerWrapper=" + this.eyd3OXAZgV + ')';
    }
}
