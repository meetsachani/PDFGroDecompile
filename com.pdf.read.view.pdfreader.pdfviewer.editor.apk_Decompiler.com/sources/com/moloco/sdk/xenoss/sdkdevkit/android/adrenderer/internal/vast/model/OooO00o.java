package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO00o {
    public final C6941OooO0Oo BsUTWEAMAI;
    public final String DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final Integer Wja3o2vx62;
    public final String eyd3OXAZgV;

    public OooO00o(String str, Integer num, String str2, String str3, C6941OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "child");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = num;
        this.eyd3OXAZgV = str2;
        this.DxDJysLV5r = str3;
        this.BsUTWEAMAI = oooO0Oo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO00o.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooO00o.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, oooO00o.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, oooO00o.DxDJysLV5r) && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, oooO00o.BsUTWEAMAI);
    }

    public final int hashCode() {
        int i = 0;
        String str = this.HISPj7KHQ7;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.eyd3OXAZgV;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.DxDJysLV5r;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return this.BsUTWEAMAI.hashCode() + ((hashCode3 + i) * 31);
    }

    public final String toString() {
        return "Creative(id=" + this.HISPj7KHQ7 + ", sequence=" + this.Wja3o2vx62 + ", adId=" + this.eyd3OXAZgV + ", apiFramework=" + this.DxDJysLV5r + ", child=" + this.BsUTWEAMAI + ')';
    }
}
