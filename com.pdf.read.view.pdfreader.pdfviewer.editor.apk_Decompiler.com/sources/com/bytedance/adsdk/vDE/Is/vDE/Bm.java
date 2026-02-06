package com.bytedance.adsdk.vDE.Is.vDE;

import android.graphics.PointF;
import com.bytedance.adsdk.vDE.bTR.Is;
import com.bytedance.adsdk.vDE.bTR.vDE;
import java.util.Collections;

public class Bm extends Is<PointF, PointF> {
    private final Is<Float, Float> Da;
    protected vDE<Float> EM;
    private final Is<Float, Float> VH;
    private final PointF bTR = new PointF();
    protected vDE<Float> eV;
    private final PointF rJU = new PointF();

    public Bm(Is<Float, Float> is, Is<Float, Float> is2) {
        super(Collections.emptyList());
        this.Da = is;
        this.VH = is2;
        Is(Da());
    }

    /* renamed from: VH */
    public PointF bTR() {
        return Is((Is<PointF>) null, 0.0f);
    }

    /* renamed from: vDE */
    public PointF Is(Is<PointF> is, float f) {
        if (this.EM != null && this.Da.Eq() != null) {
            this.Da.eV();
            throw null;
        } else if (this.eV == null || this.VH.Eq() == null) {
            this.bTR.set(this.rJU.x, 0.0f);
            PointF pointF = this.bTR;
            pointF.set(pointF.x, this.rJU.y);
            return this.bTR;
        } else {
            this.VH.eV();
            throw null;
        }
    }

    public void Is(float f) {
        this.Da.Is(f);
        this.VH.Is(f);
        this.rJU.set(this.Da.bTR().floatValue(), this.VH.bTR().floatValue());
        for (int i = 0; i < this.Is.size(); i++) {
            this.Is.get(i).Is();
        }
    }
}
