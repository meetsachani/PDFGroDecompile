package oOOO0O0O.o000Oo00;

import android.graphics.Insets;
import oOOO0O0O.o000OOO.R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class eyd3OXAZgV {
    public static final eyd3OXAZgV BsUTWEAMAI = new eyd3OXAZgV(0, 0, 0, 0);
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public eyd3OXAZgV(int i, int i2, int i3, int i4) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
        this.DxDJysLV5r = i4;
    }

    public static eyd3OXAZgV HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv, eyd3OXAZgV eyd3oxazgv2) {
        return Wja3o2vx62(Math.max(eyd3oxazgv.HISPj7KHQ7, eyd3oxazgv2.HISPj7KHQ7), Math.max(eyd3oxazgv.Wja3o2vx62, eyd3oxazgv2.Wja3o2vx62), Math.max(eyd3oxazgv.eyd3OXAZgV, eyd3oxazgv2.eyd3OXAZgV), Math.max(eyd3oxazgv.DxDJysLV5r, eyd3oxazgv2.DxDJysLV5r));
    }

    public static eyd3OXAZgV Wja3o2vx62(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? BsUTWEAMAI : new eyd3OXAZgV(i, i2, i3, i4);
    }

    public static eyd3OXAZgV eyd3OXAZgV(Insets insets) {
        return Wja3o2vx62(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets DxDJysLV5r() {
        return R7N8DF4OVS.OooO00o(this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eyd3OXAZgV.class != obj.getClass()) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return this.DxDJysLV5r == eyd3oxazgv.DxDJysLV5r && this.HISPj7KHQ7 == eyd3oxazgv.HISPj7KHQ7 && this.eyd3OXAZgV == eyd3oxazgv.eyd3OXAZgV && this.Wja3o2vx62 == eyd3oxazgv.Wja3o2vx62;
    }

    public final int hashCode() {
        return (((((this.HISPj7KHQ7 * 31) + this.Wja3o2vx62) * 31) + this.eyd3OXAZgV) * 31) + this.DxDJysLV5r;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", top=");
        sb.append(this.Wja3o2vx62);
        sb.append(", right=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", bottom=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.DxDJysLV5r, '}');
    }
}
