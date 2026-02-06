package oOOO0O0O.OoooOoo;

import oOOO0O0O.Ooooo00.C0847OooOOO0;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;

/* renamed from: oOOO0O0O.OoooOoo.OooOOo  reason: case insensitive filesystem */
public final class C0821OooOOo implements C0847OooOOO0 {
    private final C0813OooO0oo flingCalculator;

    public C0821OooOOo(C1491Wja3o2vx62 wja3o2vx62) {
        this.flingCalculator = new C0813OooO0oo(C0823OooOOoo.HISPj7KHQ7(), wja3o2vx62);
    }

    public final float DxDJysLV5r(long j, float f) {
        return this.flingCalculator.Wja3o2vx62(f).Wja3o2vx62(j / 1000000);
    }

    public final float HISPj7KHQ7(float f, float f2, long j) {
        return this.flingCalculator.Wja3o2vx62(f2).HISPj7KHQ7(j / 1000000) + f;
    }

    public final long Wja3o2vx62(float f) {
        return ((long) (Math.exp(this.flingCalculator.eyd3OXAZgV(f) / (((double) C0805OooO.DecelerationRate) - 1.0d)) * 1000.0d)) * 1000000;
    }

    public final float eyd3OXAZgV(float f, float f2) {
        return (Math.signum(f2) * this.flingCalculator.HISPj7KHQ7(f2)) + f;
    }
}
