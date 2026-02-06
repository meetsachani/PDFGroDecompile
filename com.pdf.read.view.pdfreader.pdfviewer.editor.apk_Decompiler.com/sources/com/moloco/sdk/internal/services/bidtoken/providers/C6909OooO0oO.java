package com.moloco.sdk.internal.services.bidtoken.providers;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.services.bidtoken.providers.OooO0oO  reason: case insensitive filesystem */
public final class C6909OooO0oO {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final int R7N8DF4OVS;
    public final int SJowARcXwM;
    public final long Wja3o2vx62;
    public final int cWbN6pumKk;
    public final long eyd3OXAZgV;

    public C6909OooO0oO(String str, long j, long j2, int i, int i2, int i3, int i4, int i5) {
        C8255OooO0o0.OooOOO0(str, "sessionId");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = j;
        this.eyd3OXAZgV = j2;
        this.DxDJysLV5r = i;
        this.BsUTWEAMAI = i2;
        this.R7N8DF4OVS = i3;
        this.cWbN6pumKk = i4;
        this.SJowARcXwM = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6909OooO0oO)) {
            return false;
        }
        C6909OooO0oO oooO0oO = (C6909OooO0oO) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO0oO.HISPj7KHQ7) && this.Wja3o2vx62 == oooO0oO.Wja3o2vx62 && this.eyd3OXAZgV == oooO0oO.eyd3OXAZgV && this.DxDJysLV5r == oooO0oO.DxDJysLV5r && this.BsUTWEAMAI == oooO0oO.BsUTWEAMAI && this.R7N8DF4OVS == oooO0oO.R7N8DF4OVS && this.cWbN6pumKk == oooO0oO.cWbN6pumKk && this.SJowARcXwM == oooO0oO.SJowARcXwM;
    }

    public final int hashCode() {
        return Integer.hashCode(this.SJowARcXwM) + C0810OooO0o.Wja3o2vx62(this.cWbN6pumKk, C0810OooO0o.Wja3o2vx62(this.R7N8DF4OVS, C0810OooO0o.Wja3o2vx62(this.BsUTWEAMAI, C0810OooO0o.Wja3o2vx62(this.DxDJysLV5r, C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(this.HISPj7KHQ7.hashCode() * 31, 31, this.Wja3o2vx62), 31, this.eyd3OXAZgV), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IlrdSignal(sessionId=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", sessionStartTs=");
        sb.append(this.Wja3o2vx62);
        sb.append(", lastImpressionTs=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", bannerImpressionCount=");
        sb.append(this.DxDJysLV5r);
        sb.append(", mrecImpressionCount=");
        sb.append(this.BsUTWEAMAI);
        sb.append(", nativeImpressionCount=");
        sb.append(this.R7N8DF4OVS);
        sb.append(", interstitialImpressionCount=");
        sb.append(this.cWbN6pumKk);
        sb.append(", rewardedImpressionCount=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.SJowARcXwM, ')');
    }
}
