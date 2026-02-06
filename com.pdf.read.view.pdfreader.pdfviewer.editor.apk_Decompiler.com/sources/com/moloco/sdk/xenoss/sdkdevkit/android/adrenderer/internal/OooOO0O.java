package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0O {
    public final String BsUTWEAMAI;
    public final String DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final String R7N8DF4OVS;
    public final String Wja3o2vx62;
    public final String cWbN6pumKk;
    public final String eyd3OXAZgV;

    public OooOO0O(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = str3;
        this.DxDJysLV5r = str4;
        this.BsUTWEAMAI = str5;
        this.R7N8DF4OVS = str6;
        this.cWbN6pumKk = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOO0O)) {
            return false;
        }
        OooOO0O oooOO0O = (OooOO0O) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooOO0O.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooOO0O.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, oooOO0O.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, oooOO0O.DxDJysLV5r) && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, oooOO0O.BsUTWEAMAI) && C8255OooO0o0.OooO0o(this.R7N8DF4OVS, oooOO0O.R7N8DF4OVS) && C8255OooO0o0.OooO0o(this.cWbN6pumKk, oooOO0O.cWbN6pumKk);
    }

    public final int hashCode() {
        int i = 0;
        String str = this.HISPj7KHQ7;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.eyd3OXAZgV;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.DxDJysLV5r;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.BsUTWEAMAI;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.R7N8DF4OVS;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.cWbN6pumKk;
        if (str7 != null) {
            i = str7.hashCode();
        }
        return hashCode6 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DEC(appIconUri=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", appName=");
        sb.append(this.Wja3o2vx62);
        sb.append(", ctaText=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", ctaUrl=");
        sb.append(this.DxDJysLV5r);
        sb.append(", ctaTrackingUrl=");
        sb.append(this.BsUTWEAMAI);
        sb.append(", impressionTrackingUrl=");
        sb.append(this.R7N8DF4OVS);
        sb.append(", skipToDECTrackingUrl=");
        return OooOOO0.OooO0OO(sb, this.cWbN6pumKk, ')');
    }
}
