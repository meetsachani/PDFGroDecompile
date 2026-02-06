package com.bytedance.adsdk.vDE.Eq.vDE;

import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Eq.Eq.Is;
import com.bytedance.adsdk.vDE.Eq.Is.rJU;
import com.bytedance.adsdk.vDE.Eq.Is.vZ;
import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;

public class vDE implements Eq {
    private final boolean EM;
    private final rJU Eq;
    private final String Is;
    private final boolean eV;
    private final vZ<PointF, PointF> vDE;

    public vDE(String str, vZ<PointF, PointF> vZVar, rJU rju, boolean z, boolean z2) {
        this.Is = str;
        this.vDE = vZVar;
        this.Eq = rju;
        this.EM = z;
        this.eV = z2;
    }

    public boolean EM() {
        return this.EM;
    }

    public rJU Eq() {
        return this.Eq;
    }

    public Eq Is(VH vh, bTR btr, Is is) {
        return new com.bytedance.adsdk.vDE.Is.Is.rJU(vh, is, this);
    }

    public boolean eV() {
        return this.eV;
    }

    public vZ<PointF, PointF> vDE() {
        return this.vDE;
    }

    public String Is() {
        return this.Is;
    }
}
