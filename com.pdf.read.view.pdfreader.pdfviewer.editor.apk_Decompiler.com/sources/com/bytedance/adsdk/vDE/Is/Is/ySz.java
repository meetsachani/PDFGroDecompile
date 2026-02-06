package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.bytedance.adsdk.vDE.Eq.vDE.ID;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.Is.vDE.vDE;
import com.bytedance.adsdk.vDE.VH;

public class ySz extends Is {
    private Is<ColorFilter, ColorFilter> Da;
    private final com.bytedance.adsdk.vDE.Eq.Eq.Is EM;
    private final Is<Integer, Integer> bTR;
    private final String eV;
    private final boolean rJU;

    public ySz(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, ID id) {
        super(vh, is, id.bTR().Is(), id.Da().Is(), id.VH(), id.Eq(), id.EM(), id.eV(), id.rJU());
        this.EM = is;
        this.eV = id.Is();
        this.rJU = id.nO();
        Is<Integer, Integer> Is = id.vDE().Is();
        this.bTR = Is;
        Is.Is((Is.C0043Is) this);
        is.Is((Is<?, ?>) Is);
    }

    public void Is(Canvas canvas, Matrix matrix, int i) {
        if (!this.rJU) {
            this.vDE.setColor(((vDE) this.bTR).VH());
            Is<ColorFilter, ColorFilter> is = this.Da;
            if (is != null) {
                this.vDE.setColorFilter(is.bTR());
            }
            super.Is(canvas, matrix, i);
        }
    }
}
