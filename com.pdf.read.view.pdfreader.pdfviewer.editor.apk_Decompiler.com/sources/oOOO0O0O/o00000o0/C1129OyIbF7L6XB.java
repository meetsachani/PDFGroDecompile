package oOOO0O0O.o00000o0;

import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000o0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C1129OyIbF7L6XB extends C1125DxDJysLV5r {
    private static final float A = 0.008856452f;
    private static final float B = 7.787037f;
    private static final float C = 0.13793103f;
    private static final float D = 0.20689656f;

    public final float BsUTWEAMAI(int i) {
        return i == 0 ? 0.0f : -128.0f;
    }

    public final float DxDJysLV5r(int i) {
        return i == 0 ? 100.0f : 128.0f;
    }

    public final float[] HISPj7KHQ7(float[] fArr) {
        float[] fArr2 = fArr;
        C8255OooO0o0.OooOOO0(fArr2, "v");
        float f = fArr2[0] / C1131SJowARcXwM.eyd3OXAZgV()[0];
        float f2 = fArr2[1] / C1131SJowARcXwM.eyd3OXAZgV()[1];
        float f3 = fArr2[2] / C1131SJowARcXwM.eyd3OXAZgV()[2];
        float pow = f > A ? (float) Math.pow((double) f, (double) 0.33333334f) : (f * B) + C;
        float pow2 = f2 > A ? (float) Math.pow((double) f2, (double) 0.33333334f) : (f2 * B) + C;
        float pow3 = f3 > A ? (float) Math.pow((double) f3, (double) 0.33333334f) : (f3 * B) + C;
        fArr2[0] = C6676OooO0o.Oooo((116.0f * pow2) - 16.0f, 0.0f, 100.0f);
        fArr2[1] = C6676OooO0o.Oooo((pow - pow2) * 500.0f, -128.0f, 128.0f);
        fArr2[2] = C6676OooO0o.Oooo((pow2 - pow3) * 200.0f, -128.0f, 128.0f);
        return fArr2;
    }

    public final float[] OyIbF7L6XB(float[] fArr) {
        fArr[0] = C6676OooO0o.Oooo(fArr[0], 0.0f, 100.0f);
        fArr[1] = C6676OooO0o.Oooo(fArr[1], -128.0f, 128.0f);
        float Oooo = C6676OooO0o.Oooo(fArr[2], -128.0f, 128.0f);
        fArr[2] = Oooo;
        float f = (fArr[0] + 16.0f) / 116.0f;
        float f2 = (fArr[1] * 0.002f) + f;
        float f3 = f - (Oooo * 0.005f);
        float f4 = f2 > D ? f2 * f2 * f2 : (f2 - C) * 0.12841855f;
        float f5 = f > D ? f * f * f : (f - C) * 0.12841855f;
        float f6 = f3 > D ? f3 * f3 * f3 : (f3 - C) * 0.12841855f;
        fArr[0] = f4 * C1131SJowARcXwM.eyd3OXAZgV()[0];
        fArr[1] = f5 * C1131SJowARcXwM.eyd3OXAZgV()[1];
        fArr[2] = f6 * C1131SJowARcXwM.eyd3OXAZgV()[2];
        return fArr;
    }
}
