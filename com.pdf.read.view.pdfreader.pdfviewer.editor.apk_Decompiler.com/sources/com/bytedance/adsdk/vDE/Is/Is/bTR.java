package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.MaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.vDE.Eq.vDE.sWS;
import com.bytedance.adsdk.vDE.Is.vDE.Eq;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.Is.vDE.vDE;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.eV;
import java.util.ArrayList;
import java.util.List;

public class bTR implements PLq, eV, Is.C0043Is {
    private final Is<Integer, Integer> Da;
    private final com.bytedance.adsdk.vDE.Eq.Eq.Is EM;
    private final Paint Eq = new com.bytedance.adsdk.vDE.Is.Is(1);
    float Is;
    private final VH PLq;
    private final Is<Integer, Integer> VH;
    private final List<vZ> bTR = new ArrayList();
    private Is<Float, Float> eAq;
    private final String eV;
    private Is<ColorFilter, ColorFilter> nO;
    private final boolean rJU;
    private final Path vDE;
    private Eq vZ;

    public bTR(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, sWS sws) {
        Path path = new Path();
        this.vDE = path;
        this.EM = is;
        this.eV = sws.Is();
        this.rJU = sws.eV();
        this.PLq = vh;
        if (is.nO() != null) {
            Is<Float, Float> Is2 = is.nO().Is().Is();
            this.eAq = Is2;
            Is2.Is((Is.C0043Is) this);
            is.Is((Is<?, ?>) this.eAq);
        }
        if (is.PLq() != null) {
            this.vZ = new Eq(this, is, is.PLq());
        }
        if (sws.vDE() == null || sws.Eq() == null) {
            this.Da = null;
            this.VH = null;
            return;
        }
        path.setFillType(sws.EM());
        Is<Integer, Integer> Is3 = sws.vDE().Is();
        this.Da = Is3;
        Is3.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is3);
        Is<Integer, Integer> Is4 = sws.Eq().Is();
        this.VH = Is4;
        Is4.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is4);
    }

    public void Is() {
        this.PLq.invalidateSelf();
    }

    public void Is(List<Eq> list, List<Eq> list2) {
        for (int i = 0; i < list2.size(); i++) {
            Eq eq = list2.get(i);
            if (eq instanceof vZ) {
                this.bTR.add((vZ) eq);
            }
        }
    }

    public void Is(Canvas canvas, Matrix matrix, int i) {
        if (!this.rJU) {
            eV.Is("FillContent#draw");
            this.Eq.setColor((com.bytedance.adsdk.vDE.rJU.eV.Is((int) ((((((float) i) / 255.0f) * ((float) this.VH.bTR().intValue())) / 100.0f) * 255.0f), 0, 255) << 24) | (((vDE) this.Da).VH() & 16777215));
            Is<ColorFilter, ColorFilter> is = this.nO;
            if (is != null) {
                this.Eq.setColorFilter(is.bTR());
            }
            Is<Float, Float> is2 = this.eAq;
            if (is2 != null) {
                float floatValue = is2.bTR().floatValue();
                if (floatValue == 0.0f) {
                    this.Eq.setMaskFilter((MaskFilter) null);
                } else if (floatValue != this.Is) {
                    this.Eq.setMaskFilter(this.EM.vDE(floatValue));
                }
                this.Is = floatValue;
            }
            Eq eq = this.vZ;
            if (eq != null) {
                eq.Is(this.Eq);
            }
            this.vDE.reset();
            for (int i2 = 0; i2 < this.bTR.size(); i2++) {
                this.vDE.addPath(this.bTR.get(i2).EM(), matrix);
            }
            canvas.drawPath(this.vDE, this.Eq);
            eV.vDE("FillContent#draw");
        }
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        this.vDE.reset();
        for (int i = 0; i < this.bTR.size(); i++) {
            this.vDE.addPath(this.bTR.get(i).EM(), matrix);
        }
        this.vDE.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }
}
