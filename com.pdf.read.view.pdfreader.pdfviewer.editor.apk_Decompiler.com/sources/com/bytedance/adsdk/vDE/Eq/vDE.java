package com.bytedance.adsdk.vDE.Eq;

import android.graphics.PointF;
import oOOO0O0O.o000ooo0.OooOOO0;

public class vDE {
    public int Da;
    public Is EM;
    public float Eq;
    public String Is;
    public boolean PLq;
    public int VH;
    public float bTR;
    public PointF eAq;
    public int eV;
    public float nO;
    public float rJU;
    public String vDE;
    public PointF vZ;

    public enum Is {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public vDE(String str, String str2, float f, Is is, int i, float f2, float f3, int i2, int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        Is(str, str2, f, is, i, f2, f3, i2, i3, f4, z, pointF, pointF2);
    }

    public void Is(String str, String str2, float f, Is is, int i, float f2, float f3, int i2, int i3, float f4, boolean z, PointF pointF, PointF pointF2) {
        this.Is = str;
        this.vDE = str2;
        this.Eq = f;
        this.EM = is;
        this.eV = i;
        this.rJU = f2;
        this.bTR = f3;
        this.Da = i2;
        this.VH = i3;
        this.nO = f4;
        this.PLq = z;
        this.eAq = pointF;
        this.vZ = pointF2;
    }

    public int hashCode() {
        int ordinal = ((this.EM.ordinal() + (((int) (((float) OooOOO0.HISPj7KHQ7(this.Is.hashCode() * 31, 31, this.vDE)) + this.Eq)) * 31)) * 31) + this.eV;
        long floatToRawIntBits = (long) Float.floatToRawIntBits(this.rJU);
        return (((ordinal * 31) + ((int) (floatToRawIntBits ^ (floatToRawIntBits >>> 32)))) * 31) + this.Da;
    }

    public vDE() {
    }
}
