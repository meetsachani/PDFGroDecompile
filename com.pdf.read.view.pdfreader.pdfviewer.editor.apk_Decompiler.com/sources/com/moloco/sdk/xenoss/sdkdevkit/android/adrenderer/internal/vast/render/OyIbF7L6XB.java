package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOOOO;
import java.io.File;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB {
    public final String BsUTWEAMAI;
    public final String DxDJysLV5r;
    public final OooOOOO HISPj7KHQ7;
    public final OooO0O0 R7N8DF4OVS;
    public final File Wja3o2vx62;
    public final SJowARcXwM cWbN6pumKk;
    public final Integer eyd3OXAZgV;

    public OyIbF7L6XB(OooOOOO oooOOOO, File file, Integer num, String str, String str2, OooO0O0 oooO0O0, SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(str, "networkMediaResource");
        this.HISPj7KHQ7 = oooOOOO;
        this.Wja3o2vx62 = file;
        this.eyd3OXAZgV = num;
        this.DxDJysLV5r = str;
        this.BsUTWEAMAI = str2;
        this.R7N8DF4OVS = oooO0O0;
        this.cWbN6pumKk = sJowARcXwM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OyIbF7L6XB)) {
            return false;
        }
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oyIbF7L6XB.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oyIbF7L6XB.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, oyIbF7L6XB.eyd3OXAZgV) && C8255OooO0o0.OooO0o(this.DxDJysLV5r, oyIbF7L6XB.DxDJysLV5r) && C8255OooO0o0.OooO0o(this.BsUTWEAMAI, oyIbF7L6XB.BsUTWEAMAI) && C8255OooO0o0.OooO0o(this.R7N8DF4OVS, oyIbF7L6XB.R7N8DF4OVS) && C8255OooO0o0.OooO0o(this.cWbN6pumKk, oyIbF7L6XB.cWbN6pumKk);
    }

    public final int hashCode() {
        int i = 0;
        OooOOOO oooOOOO = this.HISPj7KHQ7;
        int hashCode = (this.Wja3o2vx62.hashCode() + ((oooOOOO == null ? 0 : oooOOOO.hashCode()) * 31)) * 31;
        Integer num = this.eyd3OXAZgV;
        int HISPj7KHQ72 = OooOOO0.HISPj7KHQ7((hashCode + (num == null ? 0 : num.hashCode())) * 31, 31, this.DxDJysLV5r);
        String str = this.BsUTWEAMAI;
        int hashCode2 = (this.R7N8DF4OVS.hashCode() + ((HISPj7KHQ72 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        SJowARcXwM sJowARcXwM = this.cWbN6pumKk;
        if (sJowARcXwM != null) {
            i = sJowARcXwM.hashCode();
        }
        return hashCode2 + i;
    }

    public final String toString() {
        return "Linear(skipOffset=" + this.HISPj7KHQ7 + ", localMediaResource=" + this.Wja3o2vx62 + ", localMediaResourceBitrate=" + this.eyd3OXAZgV + ", networkMediaResource=" + this.DxDJysLV5r + ", clickThroughUrl=" + this.BsUTWEAMAI + ", tracking=" + this.R7N8DF4OVS + ", icon=" + this.cWbN6pumKk + ')';
    }
}
