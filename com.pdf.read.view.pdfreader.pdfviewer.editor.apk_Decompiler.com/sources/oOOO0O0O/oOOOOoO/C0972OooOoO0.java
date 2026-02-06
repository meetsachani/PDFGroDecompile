package oOOO0O0O.OooooOo;

import androidx.compose.foundation.layout.LayoutOrientation;
import com.ironsource.d9;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooooOo.OooOoO0  reason: case insensitive filesystem */
public final class C0972OooOoO0 {
    private final int crossAxisMax;
    private final int crossAxisMin;
    private final int mainAxisMax;
    private final int mainAxisMin;

    public C0972OooOoO0(int i, int i2, int i3, int i4) {
        this.mainAxisMin = i;
        this.mainAxisMax = i2;
        this.crossAxisMin = i3;
        this.crossAxisMax = i4;
    }

    public static C0972OooOoO0 HISPj7KHQ7(C0972OooOoO0 oooOoO0, int i) {
        return new C0972OooOoO0(0, i, 0, oooOoO0.crossAxisMax);
    }

    public final int BsUTWEAMAI() {
        return this.mainAxisMin;
    }

    public final int DxDJysLV5r() {
        return this.mainAxisMax;
    }

    public final long R7N8DF4OVS(LayoutOrientation layoutOrientation) {
        C8255OooO0o0.OooOOO0(layoutOrientation, d9.h.n);
        return layoutOrientation == LayoutOrientation.Horizontal ? C8275HISPj7KHQ7.HISPj7KHQ7(this.mainAxisMin, this.mainAxisMax, this.crossAxisMin, this.crossAxisMax) : C8275HISPj7KHQ7.HISPj7KHQ7(this.crossAxisMin, this.crossAxisMax, this.mainAxisMin, this.mainAxisMax);
    }

    public final int Wja3o2vx62() {
        return this.crossAxisMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0972OooOoO0)) {
            return false;
        }
        C0972OooOoO0 oooOoO0 = (C0972OooOoO0) obj;
        return this.mainAxisMin == oooOoO0.mainAxisMin && this.mainAxisMax == oooOoO0.mainAxisMax && this.crossAxisMin == oooOoO0.crossAxisMin && this.crossAxisMax == oooOoO0.crossAxisMax;
    }

    public final int eyd3OXAZgV() {
        return this.crossAxisMin;
    }

    public final int hashCode() {
        return Integer.hashCode(this.crossAxisMax) + C0810OooO0o.Wja3o2vx62(this.crossAxisMin, C0810OooO0o.Wja3o2vx62(this.mainAxisMax, Integer.hashCode(this.mainAxisMin) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrientationIndependentConstraints(mainAxisMin=");
        sb.append(this.mainAxisMin);
        sb.append(", mainAxisMax=");
        sb.append(this.mainAxisMax);
        sb.append(", crossAxisMin=");
        sb.append(this.crossAxisMin);
        sb.append(", crossAxisMax=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.crossAxisMax, ')');
    }
}
