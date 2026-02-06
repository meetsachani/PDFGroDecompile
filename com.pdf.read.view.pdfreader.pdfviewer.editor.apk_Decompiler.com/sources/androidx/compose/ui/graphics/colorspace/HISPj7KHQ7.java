package androidx.compose.ui.graphics.colorspace;

import oOOO0O0O.o00000o0.C1125DxDJysLV5r;
import oOOO0O0O.o00000o0.C1127OooO0Oo;
import oOOO0O0O.o00000o0.C1131SJowARcXwM;
import oOOO0O0O.o00000o0.C1134eyd3OXAZgV;
import oOOO0O0O.o00000o0.OooO0OO;

public abstract class HISPj7KHQ7 {
    private static final Wja3o2vx62 Aces;
    private static final Wja3o2vx62 Acescg;
    private static final Wja3o2vx62 AdobeRgb;
    private static final Wja3o2vx62 Bt2020;
    private static final Wja3o2vx62 Bt709;
    private static final C1125DxDJysLV5r CieLab;
    private static final C1125DxDJysLV5r CieXyz;
    private static final C1125DxDJysLV5r[] ColorSpacesArray;
    private static final Wja3o2vx62 DciP3;
    private static final Wja3o2vx62 DisplayP3;
    private static final Wja3o2vx62 ExtendedSrgb;
    private static final Wja3o2vx62 LinearExtendedSrgb;
    private static final Wja3o2vx62 LinearSrgb;
    private static final OooO0OO NoneTransferParameters;
    private static final Wja3o2vx62 Ntsc1953;
    private static final float[] Ntsc1953Primaries;
    private static final C1125DxDJysLV5r Oklab;
    private static final Wja3o2vx62 ProPhotoRgb;
    private static final Wja3o2vx62 SmpteC;
    private static final Wja3o2vx62 Srgb;
    private static final float[] SrgbPrimaries;
    private static final OooO0OO SrgbTransferParameters;
    private static final Wja3o2vx62 Unspecified;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        SrgbPrimaries = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        Ntsc1953Primaries = fArr2;
        OooO0OO oooO0OO = new OooO0OO(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        SrgbTransferParameters = oooO0OO;
        OooO0OO oooO0OO2 = new OooO0OO(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        NoneTransferParameters = oooO0OO2;
        float[] fArr3 = fArr;
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62("sRGB IEC61966-2.1", fArr3, C1131SJowARcXwM.BsUTWEAMAI(), oooO0OO, 0);
        Srgb = wja3o2vx62;
        Wja3o2vx62 wja3o2vx622 = new Wja3o2vx62("sRGB IEC61966-2.1 (Linear)", fArr3, C1131SJowARcXwM.BsUTWEAMAI(), 1.0d, 0.0f, 1.0f, 1);
        LinearSrgb = wja3o2vx622;
        Wja3o2vx62 wja3o2vx623 = new Wja3o2vx62("scRGB-nl IEC 61966-2-2:2003", fArr3, C1131SJowARcXwM.BsUTWEAMAI(), (float[]) null, ColorSpaces$ExtendedSrgb$1.INSTANCE, ColorSpaces$ExtendedSrgb$2.INSTANCE, -0.799f, 2.399f, oooO0OO, 2);
        ExtendedSrgb = wja3o2vx623;
        Wja3o2vx62 wja3o2vx624 = new Wja3o2vx62("scRGB IEC 61966-2-2:2003", fArr3, C1131SJowARcXwM.BsUTWEAMAI(), 1.0d, -0.5f, 7.499f, 3);
        LinearExtendedSrgb = wja3o2vx624;
        Wja3o2vx62 wja3o2vx625 = new Wja3o2vx62("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, C1131SJowARcXwM.BsUTWEAMAI(), new OooO0OO(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        Bt709 = wja3o2vx625;
        Wja3o2vx62 wja3o2vx626 = new Wja3o2vx62("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, C1131SJowARcXwM.BsUTWEAMAI(), new OooO0OO(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        Bt2020 = wja3o2vx626;
        Wja3o2vx62 wja3o2vx627 = new Wja3o2vx62("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new C1127OooO0Oo(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        DciP3 = wja3o2vx627;
        Wja3o2vx62 wja3o2vx628 = new Wja3o2vx62("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, C1131SJowARcXwM.BsUTWEAMAI(), oooO0OO, 7);
        DisplayP3 = wja3o2vx628;
        Wja3o2vx62 wja3o2vx629 = new Wja3o2vx62("NTSC (1953)", fArr2, C1131SJowARcXwM.HISPj7KHQ7(), new OooO0OO(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        Ntsc1953 = wja3o2vx629;
        Wja3o2vx62 wja3o2vx6210 = new Wja3o2vx62("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, C1131SJowARcXwM.BsUTWEAMAI(), new OooO0OO(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        SmpteC = wja3o2vx6210;
        Wja3o2vx62 wja3o2vx6211 = new Wja3o2vx62("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, C1131SJowARcXwM.BsUTWEAMAI(), 2.2d, 0.0f, 1.0f, 10);
        AdobeRgb = wja3o2vx6211;
        Wja3o2vx62 wja3o2vx6212 = new Wja3o2vx62("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, C1131SJowARcXwM.Wja3o2vx62(), new OooO0OO(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        ProPhotoRgb = wja3o2vx6212;
        Wja3o2vx62 wja3o2vx6213 = new Wja3o2vx62("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, C1131SJowARcXwM.DxDJysLV5r(), 1.0d, -65504.0f, 65504.0f, 12);
        Aces = wja3o2vx6213;
        Wja3o2vx62 wja3o2vx6214 = new Wja3o2vx62("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, C1131SJowARcXwM.DxDJysLV5r(), 1.0d, -65504.0f, 65504.0f, 13);
        Acescg = wja3o2vx6214;
        C1125DxDJysLV5r dxDJysLV5r = new C1125DxDJysLV5r("Generic XYZ", C1134eyd3OXAZgV.Xyz, 14);
        CieXyz = dxDJysLV5r;
        C1125DxDJysLV5r dxDJysLV5r2 = new C1125DxDJysLV5r("Generic L*a*b*", C1134eyd3OXAZgV.Lab, 15);
        CieLab = dxDJysLV5r2;
        float[] fArr4 = fArr;
        Wja3o2vx62 wja3o2vx6215 = new Wja3o2vx62("None", fArr4, C1131SJowARcXwM.BsUTWEAMAI(), oooO0OO2, 16);
        Unspecified = wja3o2vx6215;
        C1125DxDJysLV5r dxDJysLV5r3 = new C1125DxDJysLV5r("Oklab", C1134eyd3OXAZgV.Lab, 17);
        Oklab = dxDJysLV5r3;
        ColorSpacesArray = new C1125DxDJysLV5r[]{wja3o2vx62, wja3o2vx622, wja3o2vx623, wja3o2vx624, wja3o2vx625, wja3o2vx626, wja3o2vx627, wja3o2vx628, wja3o2vx629, wja3o2vx6210, wja3o2vx6211, wja3o2vx6212, wja3o2vx6213, wja3o2vx6214, dxDJysLV5r, dxDJysLV5r2, wja3o2vx6215, dxDJysLV5r3};
    }

    public static Wja3o2vx62 BsUTWEAMAI() {
        return Bt709;
    }

    public static Wja3o2vx62 DxDJysLV5r() {
        return Bt2020;
    }

    public static Wja3o2vx62 HISPj7KHQ7() {
        return Aces;
    }

    public static Wja3o2vx62 OooO() {
        return SmpteC;
    }

    public static Wja3o2vx62 OooO00o() {
        return DisplayP3;
    }

    public static Wja3o2vx62 OooO0O0() {
        return ExtendedSrgb;
    }

    public static Wja3o2vx62 OooO0OO() {
        return LinearExtendedSrgb;
    }

    public static Wja3o2vx62 OooO0Oo() {
        return LinearSrgb;
    }

    public static float[] OooO0o() {
        return Ntsc1953Primaries;
    }

    public static Wja3o2vx62 OooO0o0() {
        return Ntsc1953;
    }

    public static C1125DxDJysLV5r OooO0oO() {
        return Oklab;
    }

    public static Wja3o2vx62 OooO0oo() {
        return ProPhotoRgb;
    }

    public static Wja3o2vx62 OooOO0() {
        return Srgb;
    }

    public static float[] OooOO0O() {
        return SrgbPrimaries;
    }

    public static Wja3o2vx62 OooOO0o() {
        return Unspecified;
    }

    public static Wja3o2vx62 OyIbF7L6XB() {
        return DciP3;
    }

    public static C1125DxDJysLV5r R7N8DF4OVS() {
        return CieLab;
    }

    public static C1125DxDJysLV5r[] SJowARcXwM() {
        return ColorSpacesArray;
    }

    public static Wja3o2vx62 Wja3o2vx62() {
        return Acescg;
    }

    public static C1125DxDJysLV5r cWbN6pumKk() {
        return CieXyz;
    }

    public static Wja3o2vx62 eyd3OXAZgV() {
        return AdobeRgb;
    }
}
