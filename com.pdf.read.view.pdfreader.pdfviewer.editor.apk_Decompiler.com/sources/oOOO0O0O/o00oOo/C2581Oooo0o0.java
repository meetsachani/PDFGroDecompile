package oOOO0O0O.o00Ooo;

import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo.Oooo0o0  reason: case insensitive filesystem */
public final class C2581Oooo0o0 implements C2612o00Ooo {
    private final float fraction = 0.5f;

    public final float HISPj7KHQ7(C1491Wja3o2vx62 wja3o2vx62, float f, float f2) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        return C3595DxDJysLV5r.Oooo0(f, f2, this.fraction);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2581Oooo0o0) && Float.valueOf(this.fraction).equals(Float.valueOf(((C2581Oooo0o0) obj).fraction));
    }

    public final int hashCode() {
        return Float.hashCode(this.fraction);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0OO(new StringBuilder("FractionalThreshold(fraction="), this.fraction, ')');
    }
}
