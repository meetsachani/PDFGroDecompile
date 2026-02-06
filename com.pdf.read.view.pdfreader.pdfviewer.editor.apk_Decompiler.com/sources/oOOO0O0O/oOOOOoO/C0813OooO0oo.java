package oOOO0O0O.OoooOoo;

import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;

/* renamed from: oOOO0O0O.OoooOoo.OooO0oo  reason: case insensitive filesystem */
public final class C0813OooO0oo {
    private final C1491Wja3o2vx62 density;
    private final float friction;
    private final float magicPhysicalCoefficient;

    public C0813OooO0oo(float f, C1491Wja3o2vx62 wja3o2vx62) {
        this.friction = f;
        this.density = wja3o2vx62;
        float R7N8DF4OVS = wja3o2vx62.R7N8DF4OVS();
        int i = C0805OooO.HISPj7KHQ7;
        this.magicPhysicalCoefficient = R7N8DF4OVS * 386.0878f * 160.0f * 0.84f;
    }

    public final float HISPj7KHQ7(float f) {
        double eyd3OXAZgV = eyd3OXAZgV(f);
        return (float) (Math.exp((((double) C0805OooO.DecelerationRate) / (((double) C0805OooO.DecelerationRate) - 1.0d)) * eyd3OXAZgV) * ((double) (this.friction * this.magicPhysicalCoefficient)));
    }

    public final C0812OooO0oO Wja3o2vx62(float f) {
        double eyd3OXAZgV = eyd3OXAZgV(f);
        double HISPj7KHQ7 = ((double) C0805OooO.DecelerationRate) - 1.0d;
        return new C0812OooO0oO(f, (float) (Math.exp((((double) C0805OooO.DecelerationRate) / HISPj7KHQ7) * eyd3OXAZgV) * ((double) (this.friction * this.magicPhysicalCoefficient))), (long) (Math.exp(eyd3OXAZgV / HISPj7KHQ7) * 1000.0d));
    }

    public final double eyd3OXAZgV(float f) {
        int i = C0828Wja3o2vx62.HISPj7KHQ7;
        return Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (this.friction * this.magicPhysicalCoefficient)));
    }
}
