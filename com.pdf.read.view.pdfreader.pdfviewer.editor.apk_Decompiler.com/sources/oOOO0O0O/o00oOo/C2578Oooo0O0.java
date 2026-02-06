package oOOO0O0O.o00Ooo;

import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo.Oooo0O0  reason: case insensitive filesystem */
public final class C2578Oooo0O0 implements C2612o00Ooo {
    private final float offset;

    public C2578Oooo0O0(float f) {
        this.offset = f;
    }

    public final float HISPj7KHQ7(C1491Wja3o2vx62 wja3o2vx62, float f, float f2) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        return (Math.signum(f2 - f) * wja3o2vx62.Oooo(this.offset)) + f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2578Oooo0O0) && C1482DxDJysLV5r.eyd3OXAZgV(this.offset, ((C2578Oooo0O0) obj).offset);
    }

    public final int hashCode() {
        return Float.hashCode(this.offset);
    }

    public final String toString() {
        return "FixedThreshold(offset=" + C1482DxDJysLV5r.DxDJysLV5r(this.offset) + ')';
    }
}
