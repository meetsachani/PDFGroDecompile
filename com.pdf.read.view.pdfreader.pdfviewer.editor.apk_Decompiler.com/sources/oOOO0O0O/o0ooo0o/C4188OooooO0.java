package oOOO0O0O.o0OOo0O;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0O.OooooO0  reason: case insensitive filesystem */
public final class C4188OooooO0 {
    public final long BsUTWEAMAI;
    public final long DxDJysLV5r;
    public final OooOo00 HISPj7KHQ7;
    public final boolean OyIbF7L6XB;
    public final boolean R7N8DF4OVS;
    public final boolean SJowARcXwM;
    public final long Wja3o2vx62;
    public final boolean cWbN6pumKk;
    public final long eyd3OXAZgV;

    public C4188OooooO0(OooOo00 oooOo00, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = z;
        boolean z6 = z2;
        boolean z7 = z3;
        boolean z8 = z4;
        boolean z9 = true;
        C3607eyd3OXAZgV.OooO00o(!z8 || z6);
        C3607eyd3OXAZgV.OooO00o(!z7 || z6);
        if (z5 && (z6 || z7 || z8)) {
            z9 = false;
        }
        C3607eyd3OXAZgV.OooO00o(z9);
        this.HISPj7KHQ7 = oooOo00;
        this.Wja3o2vx62 = j;
        this.eyd3OXAZgV = j2;
        this.DxDJysLV5r = j3;
        this.BsUTWEAMAI = j4;
        this.R7N8DF4OVS = z5;
        this.cWbN6pumKk = z6;
        this.SJowARcXwM = z7;
        this.OyIbF7L6XB = z8;
    }

    public final C4188OooooO0 HISPj7KHQ7(long j) {
        if (j == this.eyd3OXAZgV) {
            return this;
        }
        return new C4188OooooO0(this.HISPj7KHQ7, this.Wja3o2vx62, j, this.DxDJysLV5r, this.BsUTWEAMAI, this.R7N8DF4OVS, this.cWbN6pumKk, this.SJowARcXwM, this.OyIbF7L6XB);
    }

    public final C4188OooooO0 Wja3o2vx62(long j) {
        if (j == this.Wja3o2vx62) {
            return this;
        }
        return new C4188OooooO0(this.HISPj7KHQ7, j, this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI, this.R7N8DF4OVS, this.cWbN6pumKk, this.SJowARcXwM, this.OyIbF7L6XB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4188OooooO0.class != obj.getClass()) {
            return false;
        }
        C4188OooooO0 oooooO0 = (C4188OooooO0) obj;
        return this.Wja3o2vx62 == oooooO0.Wja3o2vx62 && this.eyd3OXAZgV == oooooO0.eyd3OXAZgV && this.DxDJysLV5r == oooooO0.DxDJysLV5r && this.BsUTWEAMAI == oooooO0.BsUTWEAMAI && this.R7N8DF4OVS == oooooO0.R7N8DF4OVS && this.cWbN6pumKk == oooooO0.cWbN6pumKk && this.SJowARcXwM == oooooO0.SJowARcXwM && this.OyIbF7L6XB == oooooO0.OyIbF7L6XB && C4650Oooo0o0.HISPj7KHQ7(this.HISPj7KHQ7, oooooO0.HISPj7KHQ7);
    }

    public final int hashCode() {
        return ((((((((((((((((this.HISPj7KHQ7.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + ((int) this.Wja3o2vx62)) * 31) + ((int) this.eyd3OXAZgV)) * 31) + ((int) this.DxDJysLV5r)) * 31) + ((int) this.BsUTWEAMAI)) * 31) + (this.R7N8DF4OVS ? 1 : 0)) * 31) + (this.cWbN6pumKk ? 1 : 0)) * 31) + (this.SJowARcXwM ? 1 : 0)) * 31) + (this.OyIbF7L6XB ? 1 : 0);
    }
}
