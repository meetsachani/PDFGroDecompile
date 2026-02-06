package oOOO0O0O.o000OOoO;

import android.graphics.Color;
import oOOO0O0O.o000Oo00.Wja3o2vx62;

public final class HISPj7KHQ7 {
    private static final float CHROMA_SEARCH_ENDPOINT = 0.4f;
    private static final float DE_MAX = 1.0f;
    private static final float DL_MAX = 0.2f;
    private static final float LIGHTNESS_SEARCH_ENDPOINT = 0.01f;
    private final float mAstar;
    private final float mBstar;
    private final float mChroma;
    private final float mHue;
    private final float mJ;
    private final float mJstar;
    private final float mM;
    private final float mQ;
    private final float mS;

    public HISPj7KHQ7(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.mHue = f;
        this.mChroma = f2;
        this.mJ = f3;
        this.mQ = f4;
        this.mM = f5;
        this.mS = f6;
        this.mJstar = f7;
        this.mAstar = f8;
        this.mBstar = f9;
    }

    public static int BsUTWEAMAI(float f, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10 = f;
        OooO oooO = OooO.HISPj7KHQ7;
        float f11 = f2;
        if (((double) f11) < 1.0d || ((double) Math.round(f3)) <= 0.0d || ((double) Math.round(f3)) >= 100.0d) {
            return Wja3o2vx62.HISPj7KHQ7(f3);
        }
        float f12 = 0.0f;
        float min = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
        char c = 1;
        float f13 = f11;
        float f14 = 0.0f;
        boolean z = true;
        HISPj7KHQ7 hISPj7KHQ7 = null;
        while (Math.abs(f14 - f11) >= CHROMA_SEARCH_ENDPOINT) {
            float f15 = 1000.0f;
            float f16 = f12;
            float f17 = 1000.0f;
            float f18 = 100.0f;
            HISPj7KHQ7 hISPj7KHQ72 = null;
            while (true) {
                if (Math.abs(f16 - f18) <= LIGHTNESS_SEARCH_ENDPOINT) {
                    f4 = min;
                    f5 = f12;
                    f6 = f13;
                    break;
                }
                float f19 = ((f18 - f16) / 2.0f) + f16;
                int R7N8DF4OVS = Wja3o2vx62(f19, f13, min).R7N8DF4OVS(OooO.HISPj7KHQ7);
                float Wja3o2vx62 = Wja3o2vx62.Wja3o2vx62(Color.red(R7N8DF4OVS));
                float Wja3o2vx622 = Wja3o2vx62.Wja3o2vx62(Color.green(R7N8DF4OVS));
                float Wja3o2vx623 = Wja3o2vx62.Wja3o2vx62(Color.blue(R7N8DF4OVS));
                float[] fArr = Wja3o2vx62.DxDJysLV5r[c];
                float f20 = ((Wja3o2vx623 * fArr[2]) + ((Wja3o2vx622 * fArr[c]) + (Wja3o2vx62 * fArr[0]))) / 100.0f;
                if (f20 <= 0.008856452f) {
                    f8 = f20 * 903.2963f;
                    f7 = f15;
                } else {
                    f7 = f15;
                    f8 = (((float) Math.cbrt((double) f20)) * 116.0f) - 16.0f;
                }
                float abs = Math.abs(f3 - f8);
                if (abs < DL_MAX) {
                    HISPj7KHQ7 HISPj7KHQ7 = HISPj7KHQ7(R7N8DF4OVS);
                    f9 = f19;
                    HISPj7KHQ7 Wja3o2vx624 = Wja3o2vx62(HISPj7KHQ7.mJ, HISPj7KHQ7.mChroma, min);
                    f4 = min;
                    float f21 = HISPj7KHQ7.mJstar - Wja3o2vx624.mJstar;
                    f6 = f13;
                    float f22 = HISPj7KHQ7.mAstar - Wja3o2vx624.mAstar;
                    float f23 = HISPj7KHQ7.mBstar - Wja3o2vx624.mBstar;
                    float f24 = (f23 * f23) + (f22 * f22) + (f21 * f21);
                    HISPj7KHQ7 hISPj7KHQ73 = HISPj7KHQ7;
                    float f25 = abs;
                    float pow = (float) (Math.pow(Math.sqrt((double) f24), 0.63d) * 1.41d);
                    if (pow <= 1.0f) {
                        hISPj7KHQ72 = hISPj7KHQ73;
                        f17 = pow;
                        f15 = f25;
                    }
                    f15 = f7;
                } else {
                    f4 = min;
                    f9 = f19;
                    f6 = f13;
                    f15 = f7;
                }
                f5 = 0.0f;
                if (f15 == 0.0f && f17 == 0.0f) {
                    break;
                }
                if (f8 < f3) {
                    f16 = f9;
                } else {
                    f18 = f9;
                }
                f12 = 0.0f;
                min = f4;
                f13 = f6;
                c = 1;
            }
            if (!z) {
                if (hISPj7KHQ72 == null) {
                    f11 = f6;
                } else {
                    hISPj7KHQ7 = hISPj7KHQ72;
                    f14 = f6;
                }
                f13 = ((f11 - f14) / 2.0f) + f14;
                f12 = f5;
            } else if (hISPj7KHQ72 != null) {
                return hISPj7KHQ72.R7N8DF4OVS(oooO);
            } else {
                f13 = ((f11 - f14) / 2.0f) + f14;
                f12 = f5;
                z = false;
            }
            min = f4;
            c = 1;
        }
        return hISPj7KHQ7 == null ? Wja3o2vx62.HISPj7KHQ7(f3) : hISPj7KHQ7.R7N8DF4OVS(oooO);
    }

    public static HISPj7KHQ7 HISPj7KHQ7(int i) {
        OooO oooO = OooO.HISPj7KHQ7;
        float Wja3o2vx62 = Wja3o2vx62.Wja3o2vx62(Color.red(i));
        float Wja3o2vx622 = Wja3o2vx62.Wja3o2vx62(Color.green(i));
        float Wja3o2vx623 = Wja3o2vx62.Wja3o2vx62(Color.blue(i));
        float[][] fArr = Wja3o2vx62.DxDJysLV5r;
        float[] fArr2 = fArr[0];
        float f = (fArr2[2] * Wja3o2vx623) + (fArr2[1] * Wja3o2vx622) + (fArr2[0] * Wja3o2vx62);
        float[] fArr3 = fArr[1];
        float f2 = (fArr3[2] * Wja3o2vx623) + (fArr3[1] * Wja3o2vx622) + (fArr3[0] * Wja3o2vx62);
        float[] fArr4 = fArr[2];
        float f3 = (Wja3o2vx623 * fArr4[2]) + (Wja3o2vx622 * fArr4[1]) + (Wja3o2vx62 * fArr4[0]);
        float[] fArr5 = {f, f2, f3};
        float[][] fArr6 = Wja3o2vx62.HISPj7KHQ7;
        float[] fArr7 = fArr6[0];
        float f4 = (fArr7[2] * f3) + (fArr7[1] * f2) + (fArr7[0] * f);
        float[] fArr8 = fArr6[1];
        float f5 = fArr8[1] * f2;
        float f6 = fArr8[2] * f3;
        float[] fArr9 = fArr6[2];
        float f7 = f * fArr9[0];
        float f8 = f3 * fArr9[2];
        float f9 = oooO.OyIbF7L6XB()[0] * f4;
        float f10 = oooO.OyIbF7L6XB()[1] * (f6 + f5 + (fArr8[0] * f));
        float f11 = oooO.OyIbF7L6XB()[2] * (f8 + (f2 * fArr9[1]) + f7);
        float pow = (float) Math.pow(((double) (Math.abs(f9) * oooO.eyd3OXAZgV())) / 100.0d, 0.42d);
        float pow2 = (float) Math.pow(((double) (Math.abs(f10) * oooO.eyd3OXAZgV())) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow(((double) (Math.abs(f11) * oooO.eyd3OXAZgV())) / 100.0d, 0.42d);
        float signum = ((Math.signum(f9) * 400.0f) * pow) / (pow + 27.13f);
        float signum2 = ((Math.signum(f10) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum3 = ((Math.signum(f11) * 400.0f) * pow3) / (pow3 + 27.13f);
        double d = (double) signum3;
        float f12 = ((float) (((((double) signum2) * -12.0d) + (((double) signum) * 11.0d)) + d)) / 11.0f;
        float f13 = ((float) (((double) (signum + signum2)) - (d * 2.0d))) / 9.0f;
        float f14 = signum2 * 20.0f;
        float f15 = ((21.0f * signum3) + ((signum * 20.0f) + f14)) / 20.0f;
        float f16 = (((signum * 40.0f) + f14) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2((double) f13, (double) f12)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f17 = (3.1415927f * atan2) / 180.0f;
        float f18 = f13;
        float pow4 = ((float) Math.pow((double) ((oooO.R7N8DF4OVS() * f16) / oooO.HISPj7KHQ7()), (double) (oooO.OooO00o() * oooO.Wja3o2vx62()))) * 100.0f;
        float DxDJysLV5r = oooO.DxDJysLV5r() * (oooO.HISPj7KHQ7() + 4.0f) * (4.0f / oooO.Wja3o2vx62()) * ((float) Math.sqrt((double) (pow4 / 100.0f)));
        float pow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, (double) oooO.BsUTWEAMAI()), 0.73d)) * ((float) Math.pow((double) (((oooO.SJowARcXwM() * (oooO.cWbN6pumKk() * ((((float) (Math.cos(((((double) (((double) atan2) < 20.14d ? 360.0f + atan2 : atan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f))) * ((float) Math.sqrt((double) ((f18 * f18) + (f12 * f12))))) / (f15 + 0.305f)), 0.9d));
        float sqrt = ((float) Math.sqrt(((double) pow4) / 100.0d)) * pow5;
        float DxDJysLV5r2 = oooO.DxDJysLV5r() * sqrt;
        float sqrt2 = ((float) Math.sqrt((double) ((oooO.Wja3o2vx62() * pow5) / (oooO.HISPj7KHQ7() + 4.0f)))) * 50.0f;
        float f19 = (1.7f * pow4) / ((0.007f * pow4) + 1.0f);
        float log = ((float) Math.log((double) ((0.0228f * DxDJysLV5r2) + 1.0f))) * 43.85965f;
        double d2 = (double) f17;
        fArr5[0] = atan2;
        fArr5[1] = sqrt;
        return new HISPj7KHQ7(fArr5[0], fArr5[1], pow4, DxDJysLV5r, DxDJysLV5r2, sqrt2, f19, log * ((float) Math.cos(d2)), log * ((float) Math.sin(d2)));
    }

    public static HISPj7KHQ7 Wja3o2vx62(float f, float f2, float f3) {
        OooO oooO = OooO.HISPj7KHQ7;
        double d = ((double) f) / 100.0d;
        float HISPj7KHQ7 = (oooO.HISPj7KHQ7() + 4.0f) * (4.0f / oooO.Wja3o2vx62()) * ((float) Math.sqrt(d)) * oooO.DxDJysLV5r();
        float DxDJysLV5r = oooO.DxDJysLV5r() * f2;
        float sqrt = ((float) Math.sqrt((double) ((oooO.Wja3o2vx62() * (f2 / ((float) Math.sqrt(d)))) / (oooO.HISPj7KHQ7() + 4.0f)))) * 50.0f;
        float f4 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float log = ((float) Math.log((((double) DxDJysLV5r) * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (double) ((3.1415927f * f3) / 180.0f);
        return new HISPj7KHQ7(f3, f2, f, HISPj7KHQ7, DxDJysLV5r, sqrt, f4, log * ((float) Math.cos(d2)), log * ((float) Math.sin(d2)));
    }

    public final float DxDJysLV5r() {
        return this.mHue;
    }

    public final int R7N8DF4OVS(OooO oooO) {
        float f;
        float f2 = this.mChroma;
        if (((double) f2) != 0.0d) {
            double d = (double) this.mJ;
            if (d != 0.0d) {
                f = f2 / ((float) Math.sqrt(d / 100.0d));
                float pow = (float) Math.pow(((double) f) / Math.pow(1.64d - Math.pow(0.29d, (double) oooO.BsUTWEAMAI()), 0.73d), 1.1111111111111112d);
                double d2 = (double) ((this.mHue * 3.1415927f) / 180.0f);
                float HISPj7KHQ7 = oooO.HISPj7KHQ7() * ((float) Math.pow(((double) this.mJ) / 100.0d, (1.0d / ((double) oooO.Wja3o2vx62())) / ((double) oooO.OooO00o())));
                float cWbN6pumKk = oooO.cWbN6pumKk();
                float SJowARcXwM = oooO.SJowARcXwM() * cWbN6pumKk * ((float) (Math.cos(2.0d + d2) + 3.8d)) * 0.25f * 3846.1538f;
                float R7N8DF4OVS = HISPj7KHQ7 / oooO.R7N8DF4OVS();
                float sin = (float) Math.sin(d2);
                float cos = (float) Math.cos(d2);
                float f3 = 11.0f * pow * cos;
                float f4 = (((0.305f + R7N8DF4OVS) * 23.0f) * pow) / (((pow * 108.0f) * sin) + (f3 + (SJowARcXwM * 23.0f)));
                float f5 = cos * f4;
                float f6 = f4 * sin;
                float f7 = R7N8DF4OVS * 460.0f;
                float f8 = ((288.0f * f6) + ((451.0f * f5) + f7)) / 1403.0f;
                float f9 = ((f7 - (891.0f * f5)) - (261.0f * f6)) / 1403.0f;
                float f10 = ((f7 - (f5 * 220.0f)) - (f6 * 6300.0f)) / 1403.0f;
                float eyd3OXAZgV = (100.0f / oooO.eyd3OXAZgV()) * Math.signum(f8) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f8)) * 27.13d) / (400.0d - ((double) Math.abs(f8))))), 2.380952380952381d));
                float eyd3OXAZgV2 = (100.0f / oooO.eyd3OXAZgV()) * Math.signum(f9) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f9)) * 27.13d) / (400.0d - ((double) Math.abs(f9))))), 2.380952380952381d));
                float eyd3OXAZgV3 = (100.0f / oooO.eyd3OXAZgV()) * Math.signum(f10) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f10)) * 27.13d) / (400.0d - ((double) Math.abs(f10))))), 2.380952380952381d));
                float f11 = eyd3OXAZgV / oooO.OyIbF7L6XB()[0];
                float f12 = eyd3OXAZgV2 / oooO.OyIbF7L6XB()[1];
                float f13 = eyd3OXAZgV3 / oooO.OyIbF7L6XB()[2];
                float[][] fArr = Wja3o2vx62.Wja3o2vx62;
                float[] fArr2 = fArr[0];
                float f14 = fArr2[1] * f12;
                float f15 = (fArr2[2] * f13) + f14 + (fArr2[0] * f11);
                float[] fArr3 = fArr[1];
                float f16 = fArr3[1] * f12;
                float f17 = fArr3[2] * f13;
                float[] fArr4 = fArr[2];
                float f18 = f11 * fArr4[0];
                return Wja3o2vx62.HISPj7KHQ7((double) f15, (double) (f17 + f16 + (fArr3[0] * f11)), (double) ((f13 * fArr4[2]) + (f12 * fArr4[1]) + f18));
            }
        }
        f = 0.0f;
        float pow2 = (float) Math.pow(((double) f) / Math.pow(1.64d - Math.pow(0.29d, (double) oooO.BsUTWEAMAI()), 0.73d), 1.1111111111111112d);
        double d22 = (double) ((this.mHue * 3.1415927f) / 180.0f);
        float HISPj7KHQ72 = oooO.HISPj7KHQ7() * ((float) Math.pow(((double) this.mJ) / 100.0d, (1.0d / ((double) oooO.Wja3o2vx62())) / ((double) oooO.OooO00o())));
        float cWbN6pumKk2 = oooO.cWbN6pumKk();
        float SJowARcXwM2 = oooO.SJowARcXwM() * cWbN6pumKk2 * ((float) (Math.cos(2.0d + d22) + 3.8d)) * 0.25f * 3846.1538f;
        float R7N8DF4OVS2 = HISPj7KHQ72 / oooO.R7N8DF4OVS();
        float sin2 = (float) Math.sin(d22);
        float cos2 = (float) Math.cos(d22);
        float f32 = 11.0f * pow2 * cos2;
        float f42 = (((0.305f + R7N8DF4OVS2) * 23.0f) * pow2) / (((pow2 * 108.0f) * sin2) + (f32 + (SJowARcXwM2 * 23.0f)));
        float f52 = cos2 * f42;
        float f62 = f42 * sin2;
        float f72 = R7N8DF4OVS2 * 460.0f;
        float f82 = ((288.0f * f62) + ((451.0f * f52) + f72)) / 1403.0f;
        float f92 = ((f72 - (891.0f * f52)) - (261.0f * f62)) / 1403.0f;
        float f102 = ((f72 - (f52 * 220.0f)) - (f62 * 6300.0f)) / 1403.0f;
        float eyd3OXAZgV4 = (100.0f / oooO.eyd3OXAZgV()) * Math.signum(f82) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f82)) * 27.13d) / (400.0d - ((double) Math.abs(f82))))), 2.380952380952381d));
        float eyd3OXAZgV22 = (100.0f / oooO.eyd3OXAZgV()) * Math.signum(f92) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f92)) * 27.13d) / (400.0d - ((double) Math.abs(f92))))), 2.380952380952381d));
        float eyd3OXAZgV32 = (100.0f / oooO.eyd3OXAZgV()) * Math.signum(f102) * ((float) Math.pow((double) ((float) Math.max(0.0d, (((double) Math.abs(f102)) * 27.13d) / (400.0d - ((double) Math.abs(f102))))), 2.380952380952381d));
        float f112 = eyd3OXAZgV4 / oooO.OyIbF7L6XB()[0];
        float f122 = eyd3OXAZgV22 / oooO.OyIbF7L6XB()[1];
        float f132 = eyd3OXAZgV32 / oooO.OyIbF7L6XB()[2];
        float[][] fArr5 = Wja3o2vx62.Wja3o2vx62;
        float[] fArr22 = fArr5[0];
        float f142 = fArr22[1] * f122;
        float f152 = (fArr22[2] * f132) + f142 + (fArr22[0] * f112);
        float[] fArr32 = fArr5[1];
        float f162 = fArr32[1] * f122;
        float f172 = fArr32[2] * f132;
        float[] fArr42 = fArr5[2];
        float f182 = f112 * fArr42[0];
        return Wja3o2vx62.HISPj7KHQ7((double) f152, (double) (f172 + f162 + (fArr32[0] * f112)), (double) ((f132 * fArr42[2]) + (f122 * fArr42[1]) + f182));
    }

    public final float eyd3OXAZgV() {
        return this.mChroma;
    }
}
