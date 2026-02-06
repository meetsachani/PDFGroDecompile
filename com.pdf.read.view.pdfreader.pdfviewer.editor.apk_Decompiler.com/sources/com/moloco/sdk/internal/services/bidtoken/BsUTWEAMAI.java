package com.moloco.sdk.internal.services.bidtoken;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI {
    public final String BsUTWEAMAI;
    public final String DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final String eyd3OXAZgV;

    public BsUTWEAMAI(String str, String str2, String str3, String str4, String str5) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = str3;
        this.DxDJysLV5r = str4;
        this.BsUTWEAMAI = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, bsUTWEAMAI.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, bsUTWEAMAI.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, bsUTWEAMAI.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, bsUTWEAMAI.DxDJysLV5r) && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, bsUTWEAMAI.BsUTWEAMAI);
    }

    public final int hashCode() {
        return this.BsUTWEAMAI.hashCode() + OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.HISPj7KHQ7.hashCode() * 31, 31, this.Wja3o2vx62), 31, this.eyd3OXAZgV), 31, this.DxDJysLV5r);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BidTokenDeviceRequestInfo(language=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", osVersion=");
        sb.append(this.Wja3o2vx62);
        sb.append(", make=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", model=");
        sb.append(this.DxDJysLV5r);
        sb.append(", hardwareVersion=");
        return OooOOO0.OooO0OO(sb, this.BsUTWEAMAI, ')');
    }
}
