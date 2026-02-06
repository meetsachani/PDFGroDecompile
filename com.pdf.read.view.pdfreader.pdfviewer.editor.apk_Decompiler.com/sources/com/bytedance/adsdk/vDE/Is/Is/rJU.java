package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Eq.vDE.Dv;
import com.bytedance.adsdk.vDE.Eq.vDE.vDE;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.VH;
import java.util.List;

public class rJU implements PLq, vZ, Is.C0043Is {
    private boolean Da;
    private final Is<?, PointF> EM;
    private final VH Eq;
    private final Path Is = new Path();
    private final vDE bTR = new vDE();
    private final Is<?, PointF> eV;
    private final vDE rJU;
    private final String vDE;

    public rJU(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, vDE vde) {
        this.vDE = vde.Is();
        this.Eq = vh;
        Is<PointF, PointF> Is2 = vde.Eq().Is();
        this.EM = Is2;
        Is<PointF, PointF> Is3 = vde.vDE().Is();
        this.eV = Is3;
        this.rJU = vde;
        is.Is((Is<?, ?>) Is2);
        is.Is((Is<?, ?>) Is3);
        Is2.Is((Is.C0043Is) this);
        Is3.Is((Is.C0043Is) this);
    }

    private void vDE() {
        this.Da = false;
        this.Eq.invalidateSelf();
    }

    public Path EM() {
        if (this.Da) {
            return this.Is;
        }
        this.Is.reset();
        if (this.rJU.eV()) {
            this.Da = true;
            return this.Is;
        }
        PointF bTR2 = this.EM.bTR();
        float f = bTR2.x / 2.0f;
        float f2 = bTR2.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.Is.reset();
        if (this.rJU.EM()) {
            float f5 = -f2;
            this.Is.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.Is.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            float f10 = f5;
            this.Is.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f11 = f3 + 0.0f;
            this.Is.cubicTo(f11, f2, f, f9, f, 0.0f);
            this.Is.cubicTo(f, f8, f11, f10, 0.0f, f10);
        } else {
            float f12 = -f2;
            this.Is.moveTo(0.0f, f12);
            float f13 = f3 + 0.0f;
            float f14 = 0.0f - f4;
            this.Is.cubicTo(f13, f12, f, f14, f, 0.0f);
            float f15 = f4 + 0.0f;
            this.Is.cubicTo(f, f15, f13, f2, 0.0f, f2);
            float f16 = 0.0f - f3;
            float f17 = -f;
            this.Is.cubicTo(f16, f2, f17, f15, f17, 0.0f);
            float f18 = f12;
            this.Is.cubicTo(f17, f14, f16, f18, 0.0f, f18);
        }
        PointF bTR3 = this.eV.bTR();
        this.Is.offset(bTR3.x, bTR3.y);
        this.Is.close();
        this.bTR.Is(this.Is);
        this.Da = true;
        return this.Is;
    }

    public void Is() {
        vDE();
    }

    public void Is(List<Eq> list, List<Eq> list2) {
        for (int i = 0; i < list.size(); i++) {
            Eq eq = list.get(i);
            if (eq instanceof feP) {
                feP fep = (feP) eq;
                if (fep.vDE() == Dv.Is.SIMULTANEOUSLY) {
                    this.bTR.Is(fep);
                    fep.Is(this);
                }
            }
        }
    }
}
