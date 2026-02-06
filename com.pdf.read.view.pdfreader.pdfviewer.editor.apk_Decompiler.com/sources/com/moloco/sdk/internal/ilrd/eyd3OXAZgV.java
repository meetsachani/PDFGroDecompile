package com.moloco.sdk.internal.ilrd;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r
public final class eyd3OXAZgV {
    @NotNull
    public static final a$b$b Companion = new Object();
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final long HISPj7KHQ7;
    public final int R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public eyd3OXAZgV(int i, long j, int i2, int i3, int i4, int i5, int i6) {
        if (63 == (i & 63)) {
            this.HISPj7KHQ7 = j;
            this.Wja3o2vx62 = i2;
            this.eyd3OXAZgV = i3;
            this.DxDJysLV5r = i4;
            this.BsUTWEAMAI = i5;
            this.R7N8DF4OVS = i6;
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 63, Wja3o2vx62.Wja3o2vx62);
        throw null;
    }

    public static eyd3OXAZgV HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv, long j, int i, int i2, int i3, int i4, int i5, int i6) {
        eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        return new eyd3OXAZgV(j, (i6 & 2) != 0 ? eyd3oxazgv2.Wja3o2vx62 : i, (i6 & 4) != 0 ? eyd3oxazgv2.eyd3OXAZgV : i2, (i6 & 8) != 0 ? eyd3oxazgv2.DxDJysLV5r : i3, (i6 & 16) != 0 ? eyd3oxazgv2.BsUTWEAMAI : i4, (i6 & 32) != 0 ? eyd3oxazgv2.R7N8DF4OVS : i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return this.HISPj7KHQ7 == eyd3oxazgv.HISPj7KHQ7 && this.Wja3o2vx62 == eyd3oxazgv.Wja3o2vx62 && this.eyd3OXAZgV == eyd3oxazgv.eyd3OXAZgV && this.DxDJysLV5r == eyd3oxazgv.DxDJysLV5r && this.BsUTWEAMAI == eyd3oxazgv.BsUTWEAMAI && this.R7N8DF4OVS == eyd3oxazgv.R7N8DF4OVS;
    }

    public final int hashCode() {
        return Integer.hashCode(this.R7N8DF4OVS) + C0810OooO0o.Wja3o2vx62(this.BsUTWEAMAI, C0810OooO0o.Wja3o2vx62(this.DxDJysLV5r, C0810OooO0o.Wja3o2vx62(this.eyd3OXAZgV, C0810OooO0o.Wja3o2vx62(this.Wja3o2vx62, Long.hashCode(this.HISPj7KHQ7) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImpressionCounts(lastEventReceivedTs=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", banner=");
        sb.append(this.Wja3o2vx62);
        sb.append(", mrec=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", native=");
        sb.append(this.DxDJysLV5r);
        sb.append(", interstitial=");
        sb.append(this.BsUTWEAMAI);
        sb.append(", rewarded=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.R7N8DF4OVS, ')');
    }

    public eyd3OXAZgV(long j, int i, int i2, int i3, int i4, int i5) {
        this.HISPj7KHQ7 = j;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = i3;
        this.BsUTWEAMAI = i4;
        this.R7N8DF4OVS = i5;
    }
}
