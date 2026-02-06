package oOOO0O0O.o00000o0;

import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public final class OooO00o extends C1125DxDJysLV5r {
    private static final float[] InverseM1;
    private static final float[] InverseM2;
    private static final float[] M1;
    private static final float[] M2;

    static {
        float[] OoooOo0 = C8259OooOO0O.OoooOo0(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, C8259OooOO0O.OooO0oO(C1132Wja3o2vx62.Bradford.Wja3o2vx62(), C1131SJowARcXwM.Wja3o2vx62().eyd3OXAZgV(), C1131SJowARcXwM.BsUTWEAMAI().eyd3OXAZgV()));
        M1 = OoooOo0;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        M2 = fArr;
        InverseM1 = C8259OooOO0O.Oooo0oO(OoooOo0);
        InverseM2 = C8259OooOO0O.Oooo0oO(fArr);
    }

    public final float BsUTWEAMAI(int i) {
        return i == 0 ? 0.0f : -0.5f;
    }

    public final float DxDJysLV5r(int i) {
        return i == 0 ? 1.0f : 0.5f;
    }

    public final float[] HISPj7KHQ7(float[] fArr) {
        C8255OooO0o0.OooOOO0(fArr, "v");
        C8259OooOO0O.OoooOoo(M1, fArr);
        double d = (double) 0.33333334f;
        fArr[0] = Math.signum(fArr[0]) * ((float) Math.pow((double) Math.abs(fArr[0]), d));
        fArr[1] = Math.signum(fArr[1]) * ((float) Math.pow((double) Math.abs(fArr[1]), d));
        fArr[2] = Math.signum(fArr[2]) * ((float) Math.pow((double) Math.abs(fArr[2]), d));
        C8259OooOO0O.OoooOoo(M2, fArr);
        return fArr;
    }

    public final float[] OyIbF7L6XB(float[] fArr) {
        fArr[0] = C6676OooO0o.Oooo(fArr[0], 0.0f, 1.0f);
        fArr[1] = C6676OooO0o.Oooo(fArr[1], -0.5f, 0.5f);
        fArr[2] = C6676OooO0o.Oooo(fArr[2], -0.5f, 0.5f);
        C8259OooOO0O.OoooOoo(InverseM2, fArr);
        float f = fArr[0];
        fArr[0] = f * f * f;
        float f2 = fArr[1];
        fArr[1] = f2 * f2 * f2;
        float f3 = fArr[2];
        fArr[2] = f3 * f3 * f3;
        C8259OooOO0O.OoooOoo(InverseM1, fArr);
        return fArr;
    }
}
