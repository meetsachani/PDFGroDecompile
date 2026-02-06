package com.bytedance.adsdk.vDE.Eq.vDE;

import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Eq.Eq.Is;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.Is.vZ;
import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.Is.Is.sWS;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;

public class PLq implements Eq {
    private final vDE EM;
    private final vZ<PointF, PointF> Eq;
    private final String Is;
    private final boolean eV;
    private final vZ<PointF, PointF> vDE;

    public PLq(String str, vZ<PointF, PointF> vZVar, vZ<PointF, PointF> vZVar2, vDE vde, boolean z) {
        this.Is = str;
        this.vDE = vZVar;
        this.Eq = vZVar2;
        this.EM = vde;
        this.eV = z;
    }

    public vZ<PointF, PointF> EM() {
        return this.vDE;
    }

    public vZ<PointF, PointF> Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public boolean eV() {
        return this.eV;
    }

    public String toString() {
        return "RectangleShape{position=" + this.vDE + ", size=" + this.Eq + '}';
    }

    public vDE vDE() {
        return this.EM;
    }

    public Eq Is(VH vh, bTR btr, Is is) {
        return new sWS(vh, is, this);
    }
}
