package oOOO0O0O.o000000o;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class cWbN6pumKk implements DxDJysLV5r {
    private final float horizontalBias;
    private final float verticalBias;

    public cWbN6pumKk(float f, float f2) {
        this.horizontalBias = f;
        this.verticalBias = f2;
    }

    public final long HISPj7KHQ7(long j, long j2, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        float f = ((float) (((int) (j2 >> 32)) - ((int) (j >> 32)))) / 2.0f;
        float f2 = ((float) (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L)))) / 2.0f;
        float f3 = (float) 1;
        return Wja3o2vx62.HISPj7KHQ7(C8275HISPj7KHQ7.OoooOO0(((layoutDirection == LayoutDirection.Ltr ? this.horizontalBias : ((float) -1) * this.horizontalBias) + f3) * f), C8275HISPj7KHQ7.OoooOO0((f3 + this.verticalBias) * f2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cWbN6pumKk)) {
            return false;
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj;
        return Float.valueOf(this.horizontalBias).equals(Float.valueOf(cwbn6pumkk.horizontalBias)) && Float.valueOf(this.verticalBias).equals(Float.valueOf(cwbn6pumkk.verticalBias));
    }

    public final int hashCode() {
        return Float.hashCode(this.verticalBias) + (Float.hashCode(this.horizontalBias) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BiasAlignment(horizontalBias=");
        sb.append(this.horizontalBias);
        sb.append(", verticalBias=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.verticalBias, ')');
    }
}
