package com.moloco.sdk.internal.services.bidtoken;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB {
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final DxDJysLV5r eyd3OXAZgV;

    public OyIbF7L6XB(String str, String str2, DxDJysLV5r dxDJysLV5r) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.eyd3OXAZgV = dxDJysLV5r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OyIbF7L6XB)) {
            return false;
        }
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oyIbF7L6XB.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oyIbF7L6XB.Wja3o2vx62) && C8255OooO0o0.OooO0o(this.eyd3OXAZgV, oyIbF7L6XB.eyd3OXAZgV);
    }

    public final int hashCode() {
        return this.eyd3OXAZgV.hashCode() + OooOOO0.HISPj7KHQ7(this.HISPj7KHQ7.hashCode() * 31, 31, this.Wja3o2vx62);
    }

    public final String toString() {
        return "BidTokenResponseComponents(bidToken=" + this.HISPj7KHQ7 + ", publicKey=" + this.Wja3o2vx62 + ", bidTokenConfig=" + this.eyd3OXAZgV + ')';
    }
}
