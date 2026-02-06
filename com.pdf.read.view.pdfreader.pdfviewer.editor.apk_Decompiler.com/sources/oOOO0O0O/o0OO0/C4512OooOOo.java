package oOOO0O0O.o0Oo0;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: oOOO0O0O.o0Oo0.OooOOo  reason: case insensitive filesystem */
public class C4512OooOOo {
    public final int BsUTWEAMAI;
    public final long DxDJysLV5r;
    public final Object HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public C4512OooOOo(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public final boolean HISPj7KHQ7() {
        return this.Wja3o2vx62 != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4512OooOOo)) {
            return false;
        }
        C4512OooOOo oooOOo = (C4512OooOOo) obj;
        return this.HISPj7KHQ7.equals(oooOOo.HISPj7KHQ7) && this.Wja3o2vx62 == oooOOo.Wja3o2vx62 && this.eyd3OXAZgV == oooOOo.eyd3OXAZgV && this.DxDJysLV5r == oooOOo.DxDJysLV5r && this.BsUTWEAMAI == oooOOo.BsUTWEAMAI;
    }

    public final int hashCode() {
        return ((((((((this.HISPj7KHQ7.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.Wja3o2vx62) * 31) + this.eyd3OXAZgV) * 31) + ((int) this.DxDJysLV5r)) * 31) + this.BsUTWEAMAI;
    }

    public C4512OooOOo(C4512OooOOo oooOOo) {
        this.HISPj7KHQ7 = oooOOo.HISPj7KHQ7;
        this.Wja3o2vx62 = oooOOo.Wja3o2vx62;
        this.eyd3OXAZgV = oooOOo.eyd3OXAZgV;
        this.DxDJysLV5r = oooOOo.DxDJysLV5r;
        this.BsUTWEAMAI = oooOOo.BsUTWEAMAI;
    }

    public C4512OooOOo(Object obj, int i, int i2, long j, int i3) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = j;
        this.BsUTWEAMAI = i3;
    }
}
