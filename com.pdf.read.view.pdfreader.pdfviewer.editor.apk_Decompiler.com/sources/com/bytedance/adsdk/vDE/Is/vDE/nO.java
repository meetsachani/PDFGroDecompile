package com.bytedance.adsdk.vDE.Is.vDE;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.bytedance.adsdk.vDE.bTR.Is;
import java.util.List;

public class nO extends bTR<PointF> {
    private final PointF EM = new PointF();
    private VH bTR;
    private final float[] eV = new float[2];
    private final PathMeasure rJU = new PathMeasure();

    public nO(List<? extends Is<PointF>> list) {
        super(list);
    }

    /* renamed from: vDE */
    public PointF Is(Is<PointF> is, float f) {
        VH vh = (VH) is;
        Path vDE = vh.vDE();
        if (vDE == null) {
            return (PointF) is.Is;
        }
        if (this.Eq == null) {
            if (this.bTR != vh) {
                this.rJU.setPath(vDE, false);
                this.bTR = vh;
            }
            PathMeasure pathMeasure = this.rJU;
            pathMeasure.getPosTan(pathMeasure.getLength() * f, this.eV, (float[]) null);
            PointF pointF = this.EM;
            float[] fArr = this.eV;
            pointF.set(fArr[0], fArr[1]);
            return this.EM;
        }
        vh.bTR.getClass();
        EM();
        Da();
        throw null;
    }
}
