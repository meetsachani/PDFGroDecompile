package oOOO0O0O.o00000Oo;

import java.util.Arrays;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0O;

/* renamed from: oOOO0O0O.o00000Oo.OooOOoo  reason: case insensitive filesystem */
public final class C1097OooOOoo {
    private final float[] values;

    public /* synthetic */ C1097OooOOoo(float[] fArr) {
        this.values = fArr;
    }

    public static void BsUTWEAMAI(float[] fArr, float f, float f2) {
        float f3 = (fArr[8] * 0.0f) + (fArr[4] * f2) + (fArr[0] * f) + fArr[12];
        float f4 = (fArr[9] * 0.0f) + (fArr[5] * f2) + (fArr[1] * f) + fArr[13];
        float f5 = (fArr[10] * 0.0f) + (fArr[6] * f2) + (fArr[2] * f) + fArr[14];
        float f6 = fArr[3] * f;
        float f7 = fArr[11] * 0.0f;
        fArr[12] = f3;
        fArr[13] = f4;
        fArr[14] = f5;
        fArr[15] = f7 + (fArr[7] * f2) + f6 + fArr[15];
    }

    public static final void DxDJysLV5r(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                fArr[(i2 * 4) + i] = i == i2 ? 1.0f : 0.0f;
                i2++;
            }
            i++;
        }
    }

    public static float[] HISPj7KHQ7() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final long Wja3o2vx62(float[] fArr, long j) {
        float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(j);
        float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(j);
        float f = (float) 1;
        float f2 = f / (((fArr[7] * cWbN6pumKk) + (fArr[3] * R7N8DF4OVS)) + fArr[15]);
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return Wja3o2vx62.BsUTWEAMAI(((fArr[4] * cWbN6pumKk) + (fArr[0] * R7N8DF4OVS) + fArr[12]) * f2, ((fArr[5] * cWbN6pumKk) + (fArr[1] * R7N8DF4OVS) + fArr[13]) * f2);
    }

    public static final void eyd3OXAZgV(float[] fArr, oOOO0O0O.o00000OO.Wja3o2vx62 wja3o2vx62) {
        long Wja3o2vx62 = Wja3o2vx62(fArr, Wja3o2vx62.BsUTWEAMAI(wja3o2vx62.Wja3o2vx62(), wja3o2vx62.DxDJysLV5r()));
        long Wja3o2vx622 = Wja3o2vx62(fArr, Wja3o2vx62.BsUTWEAMAI(wja3o2vx62.Wja3o2vx62(), wja3o2vx62.HISPj7KHQ7()));
        long Wja3o2vx623 = Wja3o2vx62(fArr, Wja3o2vx62.BsUTWEAMAI(wja3o2vx62.eyd3OXAZgV(), wja3o2vx62.DxDJysLV5r()));
        long Wja3o2vx624 = Wja3o2vx62(fArr, Wja3o2vx62.BsUTWEAMAI(wja3o2vx62.eyd3OXAZgV(), wja3o2vx62.HISPj7KHQ7()));
        wja3o2vx62.OyIbF7L6XB(Math.min(Math.min(eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx62), eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx622)), Math.min(eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx623), eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx624))));
        wja3o2vx62.OooO0O0(Math.min(Math.min(eyd3OXAZgV.cWbN6pumKk(Wja3o2vx62), eyd3OXAZgV.cWbN6pumKk(Wja3o2vx622)), Math.min(eyd3OXAZgV.cWbN6pumKk(Wja3o2vx623), eyd3OXAZgV.cWbN6pumKk(Wja3o2vx624))));
        wja3o2vx62.OooO00o(Math.max(Math.max(eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx62), eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx622)), Math.max(eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx623), eyd3OXAZgV.R7N8DF4OVS(Wja3o2vx624))));
        wja3o2vx62.SJowARcXwM(Math.max(Math.max(eyd3OXAZgV.cWbN6pumKk(Wja3o2vx62), eyd3OXAZgV.cWbN6pumKk(Wja3o2vx622)), Math.max(eyd3OXAZgV.cWbN6pumKk(Wja3o2vx623), eyd3OXAZgV.cWbN6pumKk(Wja3o2vx624))));
    }

    public final /* synthetic */ float[] R7N8DF4OVS() {
        return this.values;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1097OooOOoo) && C8255OooO0o0.OooO0o(this.values, ((C1097OooOOoo) obj).values);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.values);
    }

    public final String toString() {
        float[] fArr = this.values;
        return OooOO0O.Oooooo0("\n            |" + fArr[0] + ' ' + fArr[1] + ' ' + fArr[2] + ' ' + fArr[3] + "|\n            |" + fArr[4] + ' ' + fArr[5] + ' ' + fArr[6] + ' ' + fArr[7] + "|\n            |" + fArr[8] + ' ' + fArr[9] + ' ' + fArr[10] + ' ' + fArr[11] + "|\n            |" + fArr[12] + ' ' + fArr[13] + ' ' + fArr[14] + ' ' + fArr[15] + "|\n        ");
    }
}
