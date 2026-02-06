package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 {
    public final OooOO0O BsUTWEAMAI;
    public final List DxDJysLV5r;
    public final OyIbF7L6XB HISPj7KHQ7;
    public final Wja3o2vx62 Wja3o2vx62;
    public final List eyd3OXAZgV;

    public HISPj7KHQ7(OyIbF7L6XB oyIbF7L6XB, Wja3o2vx62 wja3o2vx62, List list, List list2, OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(list2, "errorTracking");
        this.HISPj7KHQ7 = oyIbF7L6XB;
        this.Wja3o2vx62 = wja3o2vx62;
        this.eyd3OXAZgV = list;
        this.DxDJysLV5r = list2;
        this.BsUTWEAMAI = oooOO0O;
    }

    public static HISPj7KHQ7 HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, OooOO0O oooOO0O) {
        OyIbF7L6XB oyIbF7L6XB = hISPj7KHQ7.HISPj7KHQ7;
        Wja3o2vx62 wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62;
        List list = hISPj7KHQ7.eyd3OXAZgV;
        List list2 = hISPj7KHQ7.DxDJysLV5r;
        hISPj7KHQ7.getClass();
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "linear");
        C8255OooO0o0.OooOOO0(list, "impressionTracking");
        C8255OooO0o0.OooOOO0(list2, "errorTracking");
        return new HISPj7KHQ7(oyIbF7L6XB, wja3o2vx62, list, list2, oooOO0O);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, hISPj7KHQ7.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, hISPj7KHQ7.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, hISPj7KHQ7.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, hISPj7KHQ7.DxDJysLV5r) && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, hISPj7KHQ7.BsUTWEAMAI);
    }

    public final int hashCode() {
        int hashCode = this.HISPj7KHQ7.hashCode() * 31;
        int i = 0;
        Wja3o2vx62 wja3o2vx62 = this.Wja3o2vx62;
        int BsUTWEAMAI2 = C0810OooO0o.BsUTWEAMAI(C0810OooO0o.BsUTWEAMAI((hashCode + (wja3o2vx62 == null ? 0 : wja3o2vx62.hashCode())) * 31, 31, this.eyd3OXAZgV), 31, this.DxDJysLV5r);
        OooOO0O oooOO0O = this.BsUTWEAMAI;
        if (oooOO0O != null) {
            i = oooOO0O.hashCode();
        }
        return BsUTWEAMAI2 + i;
    }

    public final String toString() {
        return "Ad(linear=" + this.HISPj7KHQ7 + ", companion=" + this.Wja3o2vx62 + ", impressionTracking=" + this.eyd3OXAZgV + ", errorTracking=" + this.DxDJysLV5r + ", dec=" + this.BsUTWEAMAI + ')';
    }
}
