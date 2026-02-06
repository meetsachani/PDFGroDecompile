package oOOO0O0O.ooOO;

import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.ooOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3547DxDJysLV5r implements C3550Wja3o2vx62 {
    private final float size;

    public C3547DxDJysLV5r(float f) {
        this.size = f;
    }

    public final float OooO00o(C1491Wja3o2vx62 wja3o2vx62, long j) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        return wja3o2vx62.Oooo(this.size);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3547DxDJysLV5r) && C1482DxDJysLV5r.eyd3OXAZgV(this.size, ((C3547DxDJysLV5r) obj).size);
    }

    public final int hashCode() {
        return Float.hashCode(this.size);
    }

    public final String toString() {
        return "CornerSize(size = " + this.size + ".dp)";
    }
}
