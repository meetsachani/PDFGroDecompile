package oOOO0O0O.ooOO;

import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.ooOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3546BsUTWEAMAI implements C3550Wja3o2vx62 {
    private final float percent;

    public C3546BsUTWEAMAI(float f) {
        this.percent = f;
        if (f < 0.0f || f > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    public final float OooO00o(C1491Wja3o2vx62 wja3o2vx62, long j) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        return (this.percent / 100.0f) * R7N8DF4OVS.R7N8DF4OVS(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3546BsUTWEAMAI) && Float.valueOf(this.percent).equals(Float.valueOf(((C3546BsUTWEAMAI) obj).percent));
    }

    public final int hashCode() {
        return Float.hashCode(this.percent);
    }

    public final String toString() {
        return "CornerSize(size = " + this.percent + "%)";
    }
}
