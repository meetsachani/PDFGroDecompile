package oOOO0O0O.o00O00o0;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o0.OoooO0  reason: case insensitive filesystem */
public final class C1989OoooO0 {
    public final long BsUTWEAMAI;
    public final long DxDJysLV5r;
    public final C2091OooOoO0 HISPj7KHQ7;
    public final boolean OyIbF7L6XB;
    public final boolean R7N8DF4OVS;
    public final boolean SJowARcXwM;
    public final long Wja3o2vx62;
    public final boolean cWbN6pumKk;
    public final long eyd3OXAZgV;

    public C1989OoooO0(C2091OooOoO0 oooOoO0, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = z;
        boolean z6 = z2;
        boolean z7 = z3;
        boolean z8 = z4;
        boolean z9 = true;
        C8253OooO0Oo.OooO0oo(!z8 || z6);
        C8253OooO0Oo.OooO0oo(!z7 || z6);
        if (z5 && (z6 || z7 || z8)) {
            z9 = false;
        }
        C8253OooO0Oo.OooO0oo(z9);
        this.HISPj7KHQ7 = oooOoO0;
        this.Wja3o2vx62 = j;
        this.eyd3OXAZgV = j2;
        this.DxDJysLV5r = j3;
        this.BsUTWEAMAI = j4;
        this.R7N8DF4OVS = z5;
        this.cWbN6pumKk = z6;
        this.SJowARcXwM = z7;
        this.OyIbF7L6XB = z8;
    }

    public final C1989OoooO0 HISPj7KHQ7(long j) {
        if (j == this.eyd3OXAZgV) {
            return this;
        }
        return new C1989OoooO0(this.HISPj7KHQ7, this.Wja3o2vx62, j, this.DxDJysLV5r, this.BsUTWEAMAI, this.R7N8DF4OVS, this.cWbN6pumKk, this.SJowARcXwM, this.OyIbF7L6XB);
    }

    public final C1989OoooO0 Wja3o2vx62(long j) {
        if (j == this.Wja3o2vx62) {
            return this;
        }
        return new C1989OoooO0(this.HISPj7KHQ7, j, this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI, this.R7N8DF4OVS, this.cWbN6pumKk, this.SJowARcXwM, this.OyIbF7L6XB);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1989OoooO0.class != obj.getClass()) {
            return false;
        }
        C1989OoooO0 ooooO0 = (C1989OoooO0) obj;
        return this.Wja3o2vx62 == ooooO0.Wja3o2vx62 && this.eyd3OXAZgV == ooooO0.eyd3OXAZgV && this.DxDJysLV5r == ooooO0.DxDJysLV5r && this.BsUTWEAMAI == ooooO0.BsUTWEAMAI && this.R7N8DF4OVS == ooooO0.R7N8DF4OVS && this.cWbN6pumKk == ooooO0.cWbN6pumKk && this.SJowARcXwM == ooooO0.SJowARcXwM && this.OyIbF7L6XB == ooooO0.OyIbF7L6XB && C1919OooOo0o.HISPj7KHQ7(this.HISPj7KHQ7, ooooO0.HISPj7KHQ7);
    }

    public final int hashCode() {
        return ((((((((((((((((this.HISPj7KHQ7.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + ((int) this.Wja3o2vx62)) * 31) + ((int) this.eyd3OXAZgV)) * 31) + ((int) this.DxDJysLV5r)) * 31) + ((int) this.BsUTWEAMAI)) * 31) + (this.R7N8DF4OVS ? 1 : 0)) * 31) + (this.cWbN6pumKk ? 1 : 0)) * 31) + (this.SJowARcXwM ? 1 : 0)) * 31) + (this.OyIbF7L6XB ? 1 : 0);
    }
}
