package oOOO0O0O.OooooOo;

import oOOO0O0O.Ooooo00.C0847OooOOO0;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.Oooo0OO  reason: case insensitive filesystem */
public final class C0984Oooo0OO implements C0847OooOOO0 {
    private final float magicPhysicalCoefficient;

    public C0984Oooo0OO(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        this.magicPhysicalCoefficient = wja3o2vx62.R7N8DF4OVS() * 386.0878f * 160.0f * 0.84f;
    }

    public final float BsUTWEAMAI(float f) {
        int i = C0946HISPj7KHQ7.HISPj7KHQ7;
        double exp = Math.exp((C0978Oooo.DecelerationRate / C0978Oooo.DecelMinusOne) * Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (C0978Oooo.PlatformFlingScrollFriction * this.magicPhysicalCoefficient))));
        return Math.signum(f) * ((float) (exp * ((double) (C0978Oooo.PlatformFlingScrollFriction * this.magicPhysicalCoefficient))));
    }

    public final float DxDJysLV5r(long j, float f) {
        long Wja3o2vx62 = Wja3o2vx62(f);
        return ((Float.intBitsToFloat((int) (C0946HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx62 > 0 ? ((float) j) / ((float) Wja3o2vx62) : 1.0f) & 4294967295L)) * BsUTWEAMAI(f)) / ((float) Wja3o2vx62)) * 1.0E9f;
    }

    public final float HISPj7KHQ7(float f, float f2, long j) {
        long Wja3o2vx62 = Wja3o2vx62(f2);
        return (Float.intBitsToFloat((int) (C0946HISPj7KHQ7.HISPj7KHQ7(Wja3o2vx62 > 0 ? ((float) j) / ((float) Wja3o2vx62) : 1.0f) >> 32)) * BsUTWEAMAI(f2)) + f;
    }

    public final long Wja3o2vx62(float f) {
        int i = C0946HISPj7KHQ7.HISPj7KHQ7;
        return (long) (Math.exp(Math.log(((double) (Math.abs(f) * 0.35f)) / ((double) (C0978Oooo.PlatformFlingScrollFriction * this.magicPhysicalCoefficient))) / C0978Oooo.DecelMinusOne) * 1.0E9d);
    }

    public final float eyd3OXAZgV(float f, float f2) {
        return BsUTWEAMAI(f2) + f;
    }
}
