package com.bytedance.adsdk.vDE.Is.vDE;

import com.bytedance.adsdk.vDE.bTR.Is;
import com.bytedance.adsdk.vDE.rJU.eV;
import java.util.List;

public class EM extends bTR<Float> {
    public EM(List<Is<Float>> list) {
        super(list);
    }

    public float Eq(Is<Float> is, float f) {
        if (is.Is == null || is.vDE == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        } else if (this.Eq == null) {
            return eV.Is(is.rJU(), is.bTR(), f);
        } else {
            is.bTR.getClass();
            EM();
            Da();
            throw null;
        }
    }

    public float VH() {
        return Eq(Eq(), eV());
    }

    /* renamed from: vDE */
    public Float Is(Is<Float> is, float f) {
        return Float.valueOf(Eq(is, f));
    }
}
