package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.adsdk.vDE.Eq.vDE.Dv;
import com.bytedance.adsdk.vDE.Eq.vDE.PLq;
import com.bytedance.adsdk.vDE.Is.vDE.EM;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.VH;
import java.util.List;

public class sWS implements PLq, vZ, Is.C0043Is {
    private final Is<?, Float> Da;
    private final boolean EM;
    private final String Eq;
    private final Path Is = new Path();
    private boolean PLq;
    private final vDE VH = new vDE();
    private final Is<?, PointF> bTR;
    private final VH eV;
    private Is<Float, Float> nO = null;
    private final Is<?, PointF> rJU;
    private final RectF vDE = new RectF();

    public sWS(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, PLq pLq) {
        this.Eq = pLq.Is();
        this.EM = pLq.eV();
        this.eV = vh;
        Is<PointF, PointF> Is2 = pLq.EM().Is();
        this.rJU = Is2;
        Is<PointF, PointF> Is3 = pLq.Eq().Is();
        this.bTR = Is3;
        Is<Float, Float> Is4 = pLq.vDE().Is();
        this.Da = Is4;
        is.Is((Is<?, ?>) Is2);
        is.Is((Is<?, ?>) Is3);
        is.Is((Is<?, ?>) Is4);
        Is2.Is((Is.C0043Is) this);
        Is3.Is((Is.C0043Is) this);
        Is4.Is((Is.C0043Is) this);
    }

    private void vDE() {
        this.PLq = false;
        this.eV.invalidateSelf();
    }

    public Path EM() {
        Is<Float, Float> is;
        if (this.PLq) {
            return this.Is;
        }
        this.Is.reset();
        if (this.EM) {
            this.PLq = true;
            return this.Is;
        }
        PointF bTR2 = this.bTR.bTR();
        float f = bTR2.x / 2.0f;
        float f2 = bTR2.y / 2.0f;
        Is<?, Float> is2 = this.Da;
        float VH2 = is2 == null ? 0.0f : ((EM) is2).VH();
        if (VH2 == 0.0f && (is = this.nO) != null) {
            VH2 = Math.min(is.bTR().floatValue(), Math.min(f, f2));
        }
        float min = Math.min(f, f2);
        if (VH2 > min) {
            VH2 = min;
        }
        PointF bTR3 = this.rJU.bTR();
        this.Is.moveTo(bTR3.x + f, (bTR3.y - f2) + VH2);
        this.Is.lineTo(bTR3.x + f, (bTR3.y + f2) - VH2);
        int i = (VH2 > 0.0f ? 1 : (VH2 == 0.0f ? 0 : -1));
        if (i > 0) {
            RectF rectF = this.vDE;
            float f3 = bTR3.x;
            float f4 = VH2 * 2.0f;
            float f5 = bTR3.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.Is.arcTo(this.vDE, 0.0f, 90.0f, false);
        }
        this.Is.lineTo((bTR3.x - f) + VH2, bTR3.y + f2);
        if (i > 0) {
            RectF rectF2 = this.vDE;
            float f6 = bTR3.x;
            float f7 = bTR3.y;
            float f8 = VH2 * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.Is.arcTo(this.vDE, 90.0f, 90.0f, false);
        }
        this.Is.lineTo(bTR3.x - f, (bTR3.y - f2) + VH2);
        if (i > 0) {
            RectF rectF3 = this.vDE;
            float f9 = bTR3.x;
            float f10 = bTR3.y;
            float f11 = VH2 * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.Is.arcTo(this.vDE, 180.0f, 90.0f, false);
        }
        this.Is.lineTo((bTR3.x + f) - VH2, bTR3.y - f2);
        if (i > 0) {
            RectF rectF4 = this.vDE;
            float f12 = bTR3.x;
            float f13 = VH2 * 2.0f;
            float f14 = bTR3.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.Is.arcTo(this.vDE, 270.0f, 90.0f, false);
        }
        this.Is.close();
        this.VH.Is(this.Is);
        this.PLq = true;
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
                    this.VH.Is(fep);
                    fep.Is(this);
                }
            }
            if (eq instanceof uQ) {
                this.nO = ((uQ) eq).vDE();
            }
        }
    }
}
