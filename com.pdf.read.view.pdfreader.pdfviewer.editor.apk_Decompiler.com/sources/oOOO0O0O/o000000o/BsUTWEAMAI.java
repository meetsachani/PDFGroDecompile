package oOOO0O0O.o000000o;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class BsUTWEAMAI implements C1080Wja3o2vx62 {
    private final float bias;

    public BsUTWEAMAI(float f) {
        this.bias = f;
    }

    public final int HISPj7KHQ7(int i, int i2, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return C8275HISPj7KHQ7.OoooOO0((((float) 1) + (layoutDirection == LayoutDirection.Ltr ? this.bias : ((float) -1) * this.bias)) * (((float) (i2 - i)) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BsUTWEAMAI) && Float.valueOf(this.bias).equals(Float.valueOf(((BsUTWEAMAI) obj).bias));
    }

    public final int hashCode() {
        return Float.hashCode(this.bias);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0OO(new StringBuilder("Horizontal(bias="), this.bias, ')');
    }
}
