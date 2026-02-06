package oOOO0O0O.OooooOo;

import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooO0oo  reason: case insensitive filesystem */
public final class C0955OooO0oo implements C0954OooO0oO, C0953OooO0o0 {
    private final /* synthetic */ C0952OooO0o $$delegate_0 = C0952OooO0o.HISPj7KHQ7;
    private final long constraints;
    private final C1491Wja3o2vx62 density;

    public C0955OooO0oo(C1491Wja3o2vx62 wja3o2vx62, long j) {
        this.density = wja3o2vx62;
        this.constraints = j;
    }

    public final OooO0O0 HISPj7KHQ7(OooO0O0 oooO0O0, DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "alignment");
        return this.$$delegate_0.HISPj7KHQ7(oooO0O0, dxDJysLV5r);
    }

    public final long Wja3o2vx62() {
        return this.constraints;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0955OooO0oo)) {
            return false;
        }
        C0955OooO0oo oooO0oo = (C0955OooO0oo) obj;
        return C8255OooO0o0.OooO0o(this.density, oooO0oo.density) && C1483HISPj7KHQ7.eyd3OXAZgV(this.constraints, oooO0oo.constraints);
    }

    public final int hashCode() {
        return Long.hashCode(this.constraints) + (this.density.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.density + ", constraints=" + C1483HISPj7KHQ7.OooO0OO(this.constraints) + ')';
    }
}
