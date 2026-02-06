package com.moloco.sdk.internal.services.bidtoken.providers;

import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0O {
    public final C8252OooO0OO DxDJysLV5r;
    public final Integer HISPj7KHQ7;
    public final Integer Wja3o2vx62;
    public final Boolean eyd3OXAZgV;

    public OooOO0O(Integer num, Integer num2, Boolean bool, C8252OooO0OO oooO0OO) {
        this.HISPj7KHQ7 = num;
        this.Wja3o2vx62 = num2;
        this.eyd3OXAZgV = bool;
        this.DxDJysLV5r = oooO0OO;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOO0O)) {
            return false;
        }
        OooOO0O oooOO0O = (OooOO0O) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooOO0O.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooOO0O.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, oooOO0O.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, oooOO0O.DxDJysLV5r);
    }

    public final int hashCode() {
        int i = 0;
        Integer num = this.HISPj7KHQ7;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.eyd3OXAZgV;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        C8252OooO0OO oooO0OO = this.DxDJysLV5r;
        if (oooO0OO != null) {
            i = oooO0OO.hashCode();
        }
        return hashCode3 + i;
    }

    public final String toString() {
        return "NetworkInfoSignal(mobileCountryCode=" + this.HISPj7KHQ7 + ", mobileNetworkCode=" + this.Wja3o2vx62 + ", networkRestricted=" + this.eyd3OXAZgV + ", networkType=" + this.DxDJysLV5r + ')';
    }
}
