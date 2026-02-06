package oOOO0O0O.o000OOoO;

public final class OooO {
    public static final OooO HISPj7KHQ7;
    private final float mAw;
    private final float mC;
    private final float mFl;
    private final float mFlRoot;
    private final float mN;
    private final float mNbb;
    private final float mNc;
    private final float mNcb;
    private final float[] mRgbD;
    private final float mZ;

    static {
        float[] fArr = Wja3o2vx62.eyd3OXAZgV;
        float eyd3OXAZgV = (float) ((((double) Wja3o2vx62.eyd3OXAZgV()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = Wja3o2vx62.HISPj7KHQ7;
        float f = fArr[0];
        float[] fArr3 = fArr2[0];
        float f2 = fArr[1];
        float f3 = (fArr3[1] * f2) + (fArr3[0] * f);
        float f4 = fArr[2];
        float f5 = (fArr3[2] * f4) + f3;
        float[] fArr4 = fArr2[1];
        float f6 = (fArr4[2] * f4) + (fArr4[1] * f2) + (fArr4[0] * f);
        float[] fArr5 = fArr2[2];
        float f7 = (f4 * fArr5[2]) + (f2 * fArr5[1]) + (f * fArr5[0]);
        float f8 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float exp = (1.0f - (((float) Math.exp((double) (((-eyd3OXAZgV) - 42.0f) / 92.0f))) * 0.2777778f)) * 1.0f;
        double d = (double) exp;
        if (d > 1.0d) {
            exp = 1.0f;
        } else if (d < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f5) * exp) + 1.0f) - exp, (((100.0f / f6) * exp) + 1.0f) - exp, (((100.0f / f7) * exp) + 1.0f) - exp};
        float f9 = 1.0f / ((5.0f * eyd3OXAZgV) + 1.0f);
        float f10 = f9 * f9 * f9 * f9;
        float f11 = 1.0f - f10;
        float cbrt = (0.1f * f11 * f11 * ((float) Math.cbrt(((double) eyd3OXAZgV) * 5.0d))) + (f10 * eyd3OXAZgV);
        float eyd3OXAZgV2 = Wja3o2vx62.eyd3OXAZgV() / fArr[1];
        double d2 = (double) eyd3OXAZgV2;
        float sqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d2, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * cbrt) * f5)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * cbrt) * f6)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * cbrt) * f7)) / 100.0d, 0.42d)};
        float f12 = fArr7[0];
        float f13 = (f12 * 400.0f) / (f12 + 27.13f);
        float f14 = fArr7[1];
        float f15 = (f14 * 400.0f) / (f14 + 27.13f);
        float f16 = fArr7[2];
        float[] fArr8 = {f13, f15, (400.0f * f16) / (f16 + 27.13f)};
        HISPj7KHQ7 = new OooO(eyd3OXAZgV2, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * pow, pow, pow, f8, 1.0f, fArr6, cbrt, (float) Math.pow((double) cbrt, 0.25d), sqrt);
    }

    public OooO(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, float f8, float f9) {
        this.mN = f;
        this.mAw = f2;
        this.mNbb = f3;
        this.mNcb = f4;
        this.mC = f5;
        this.mNc = f6;
        this.mRgbD = fArr;
        this.mFl = f7;
        this.mFlRoot = f8;
        this.mZ = f9;
    }

    public final float BsUTWEAMAI() {
        return this.mN;
    }

    public final float DxDJysLV5r() {
        return this.mFlRoot;
    }

    public final float HISPj7KHQ7() {
        return this.mAw;
    }

    public final float OooO00o() {
        return this.mZ;
    }

    public final float[] OyIbF7L6XB() {
        return this.mRgbD;
    }

    public final float R7N8DF4OVS() {
        return this.mNbb;
    }

    public final float SJowARcXwM() {
        return this.mNcb;
    }

    public final float Wja3o2vx62() {
        return this.mC;
    }

    public final float cWbN6pumKk() {
        return this.mNc;
    }

    public final float eyd3OXAZgV() {
        return this.mFl;
    }
}
