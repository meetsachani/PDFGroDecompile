package com.moloco.sdk.internal.services;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOOO {
    public final String BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final long OooO00o;
    public final String OooO0O0;
    public final String OooO0OO;
    public final float OyIbF7L6XB;
    public final int R7N8DF4OVS;
    public final String SJowARcXwM;
    public final String Wja3o2vx62;
    public final String cWbN6pumKk;
    public final String eyd3OXAZgV;

    public OooOOOO(String str, String str2, String str3, boolean z, String str4, int i, String str5, String str6, float f, long j, String str7, String str8) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = str3;
        this.DxDJysLV5r = z;
        this.BsUTWEAMAI = str4;
        this.R7N8DF4OVS = i;
        this.cWbN6pumKk = str5;
        this.SJowARcXwM = str6;
        this.OyIbF7L6XB = f;
        this.OooO00o = j;
        this.OooO0O0 = str7;
        this.OooO0OO = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOOOO)) {
            return false;
        }
        OooOOOO oooOOOO = (OooOOOO) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooOOOO.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooOOOO.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, oooOOOO.eyd3OXAZgV) && this.DxDJysLV5r == oooOOOO.DxDJysLV5r && "android".equals("android") && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, oooOOOO.BsUTWEAMAI) && this.R7N8DF4OVS == oooOOOO.R7N8DF4OVS && C8255OooO0o0.OooO0o(this.cWbN6pumKk, oooOOOO.cWbN6pumKk) && C8255OooO0o0.OooO0o(this.SJowARcXwM, oooOOOO.SJowARcXwM) && Float.compare(this.OyIbF7L6XB, oooOOOO.OyIbF7L6XB) == 0 && this.OooO00o == oooOOOO.OooO00o && C8255OooO0o0.OooO0o(this.OooO0O0, oooOOOO.OooO0O0) && C8255OooO0o0.OooO0o(this.OooO0OO, oooOOOO.OooO0OO);
    }

    public final int hashCode() {
        int HISPj7KHQ72 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.HISPj7KHQ7.hashCode() * 31, 31, this.Wja3o2vx62), 31, this.eyd3OXAZgV);
        boolean z = this.DxDJysLV5r;
        if (z) {
            z = true;
        }
        return this.OooO0OO.hashCode() + OooOOO0.HISPj7KHQ7(C0810OooO0o.DxDJysLV5r(C0810OooO0o.HISPj7KHQ7(this.OyIbF7L6XB, OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(C0810OooO0o.Wja3o2vx62(this.R7N8DF4OVS, OooOOO0.HISPj7KHQ7((((HISPj7KHQ72 + (z ? 1 : 0)) * 31) - 861391249) * 31, 31, this.BsUTWEAMAI), 31), 31, this.cWbN6pumKk), 31, this.SJowARcXwM), 31), 31, this.OooO00o), 31, this.OooO0O0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceInfo(manufacturer=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", model=");
        sb.append(this.Wja3o2vx62);
        sb.append(", hwVersion=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", isTablet=");
        sb.append(this.DxDJysLV5r);
        sb.append(", os=android, osVersion=");
        sb.append(this.BsUTWEAMAI);
        sb.append(", apiLevel=");
        sb.append(this.R7N8DF4OVS);
        sb.append(", language=");
        sb.append(this.cWbN6pumKk);
        sb.append(", mobileCarrier=");
        sb.append(this.SJowARcXwM);
        sb.append(", screenDensity=");
        sb.append(this.OyIbF7L6XB);
        sb.append(", dbtMs=");
        sb.append(this.OooO00o);
        sb.append(", hardware=");
        sb.append(this.OooO0O0);
        sb.append(", brand=");
        return OooOOO0.OooO0OO(sb, this.OooO0OO, ')');
    }
}
