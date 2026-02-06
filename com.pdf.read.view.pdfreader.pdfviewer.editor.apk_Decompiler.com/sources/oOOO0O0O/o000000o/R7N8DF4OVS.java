package oOOO0O0O.o000000o;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class R7N8DF4OVS implements eyd3OXAZgV {
    private final float bias;

    public R7N8DF4OVS(float f) {
        this.bias = f;
    }

    public final int HISPj7KHQ7(int i, int i2) {
        return C8275HISPj7KHQ7.OoooOO0((((float) 1) + this.bias) * (((float) (i2 - i)) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof R7N8DF4OVS) && Float.valueOf(this.bias).equals(Float.valueOf(((R7N8DF4OVS) obj).bias));
    }

    public final int hashCode() {
        return Float.hashCode(this.bias);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0OO(new StringBuilder("Vertical(bias="), this.bias, ')');
    }
}
