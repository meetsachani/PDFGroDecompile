package oOOO0O0O.o00O0OO0;

import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: oOOO0O0O.o00O0OO0.OooOoO0  reason: case insensitive filesystem */
public final class C2091OooOoO0 {
    public final int BsUTWEAMAI;
    public final long DxDJysLV5r;
    public final Object HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public C2091OooOoO0(Object obj) {
        this(obj, -1);
    }

    public final C2091OooOoO0 HISPj7KHQ7(Object obj) {
        if (this.HISPj7KHQ7.equals(obj)) {
            return this;
        }
        return new C2091OooOoO0(obj, this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI);
    }

    public final boolean Wja3o2vx62() {
        return this.Wja3o2vx62 != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2091OooOoO0)) {
            return false;
        }
        C2091OooOoO0 oooOoO0 = (C2091OooOoO0) obj;
        return this.HISPj7KHQ7.equals(oooOoO0.HISPj7KHQ7) && this.Wja3o2vx62 == oooOoO0.Wja3o2vx62 && this.eyd3OXAZgV == oooOoO0.eyd3OXAZgV && this.DxDJysLV5r == oooOoO0.DxDJysLV5r && this.BsUTWEAMAI == oooOoO0.BsUTWEAMAI;
    }

    public final int hashCode() {
        return ((((((((this.HISPj7KHQ7.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.Wja3o2vx62) * 31) + this.eyd3OXAZgV) * 31) + ((int) this.DxDJysLV5r)) * 31) + this.BsUTWEAMAI;
    }

    public C2091OooOoO0(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public C2091OooOoO0(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public C2091OooOoO0(Object obj, int i, int i2, long j, int i3) {
        this.HISPj7KHQ7 = obj;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = j;
        this.BsUTWEAMAI = i3;
    }
}
