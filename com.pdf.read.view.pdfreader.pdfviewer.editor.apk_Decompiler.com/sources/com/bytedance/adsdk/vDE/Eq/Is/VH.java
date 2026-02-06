package com.bytedance.adsdk.vDE.Eq.Is;

import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Is.vDE.Bm;
import com.bytedance.adsdk.vDE.bTR.Is;
import java.util.List;

public class VH implements vZ<PointF, PointF> {
    private final vDE Is;
    private final vDE vDE;

    public VH(vDE vde, vDE vde2) {
        this.Is = vde;
        this.vDE = vde2;
    }

    public List<Is<PointF>> Eq() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    public com.bytedance.adsdk.vDE.Is.vDE.Is<PointF, PointF> Is() {
        return new Bm(this.Is.Is(), this.vDE.Is());
    }

    public boolean vDE() {
        return this.Is.vDE() && this.vDE.vDE();
    }
}
