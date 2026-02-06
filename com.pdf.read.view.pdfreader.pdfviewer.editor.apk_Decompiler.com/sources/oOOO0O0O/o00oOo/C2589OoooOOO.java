package oOOO0O0O.o00Ooo;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

/* renamed from: oOOO0O0O.o00Ooo.OoooOOO  reason: case insensitive filesystem */
public final class C2589OoooOOO {
    private final float basis;
    private final float factorAtMax;
    private final float factorAtMin;

    public C2589OoooOOO(float f, float f2, float f3) {
        this.basis = f;
        this.factorAtMin = f2;
        this.factorAtMax = f3;
    }

    public final float HISPj7KHQ7(float f) {
        float f2 = f < 0.0f ? this.factorAtMin : this.factorAtMax;
        if (f2 == 0.0f) {
            return 0.0f;
        }
        return (this.basis / f2) * ((float) Math.sin((double) ((C6676OooO0o.Oooo(f / this.basis, -1.0f, 1.0f) * 3.1415927f) / ((float) 2))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2589OoooOOO)) {
            return false;
        }
        C2589OoooOOO ooooOOO = (C2589OoooOOO) obj;
        return this.basis == ooooOOO.basis && this.factorAtMin == ooooOOO.factorAtMin && this.factorAtMax == ooooOOO.factorAtMax;
    }

    public final int hashCode() {
        return Float.hashCode(this.factorAtMax) + C0810OooO0o.HISPj7KHQ7(this.factorAtMin, Float.hashCode(this.basis) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResistanceConfig(basis=");
        sb.append(this.basis);
        sb.append(", factorAtMin=");
        sb.append(this.factorAtMin);
        sb.append(", factorAtMax=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.factorAtMax, ')');
    }
}
