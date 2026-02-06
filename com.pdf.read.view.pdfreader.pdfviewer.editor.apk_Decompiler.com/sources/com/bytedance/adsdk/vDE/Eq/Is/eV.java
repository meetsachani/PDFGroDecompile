package com.bytedance.adsdk.vDE.Eq.Is;

import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Is.vDE.PLq;
import com.bytedance.adsdk.vDE.Is.vDE.nO;
import com.bytedance.adsdk.vDE.bTR.Is;
import java.util.List;

public class eV implements vZ<PointF, PointF> {
    private final List<Is<PointF>> Is;

    public eV(List<Is<PointF>> list) {
        this.Is = list;
    }

    public List<Is<PointF>> Eq() {
        return this.Is;
    }

    public com.bytedance.adsdk.vDE.Is.vDE.Is<PointF, PointF> Is() {
        return this.Is.get(0).eV() ? new PLq(this.Is) : new nO(this.Is);
    }

    public boolean vDE() {
        return this.Is.size() == 1 && this.Is.get(0).eV();
    }
}
