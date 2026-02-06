package com.bytedance.adsdk.vDE.Is.vDE;

import com.bytedance.adsdk.vDE.bTR.Is;
import com.bytedance.adsdk.vDE.rJU.eV;
import java.util.List;

public class vDE extends bTR<Integer> {
    public vDE(List<Is<Integer>> list) {
        super(list);
    }

    public int Eq(Is<Integer> is, float f) {
        if (is.Is == null || is.vDE == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        } else if (this.Eq == null) {
            return com.bytedance.adsdk.vDE.rJU.vDE.Is(eV.vDE(f, 0.0f, 1.0f), ((Integer) is.Is).intValue(), ((Integer) is.vDE).intValue());
        } else {
            is.bTR.getClass();
            EM();
            Da();
            throw null;
        }
    }

    public int VH() {
        return Eq(Eq(), eV());
    }

    /* renamed from: vDE */
    public Integer Is(Is<Integer> is, float f) {
        return Integer.valueOf(Eq(is, f));
    }
}
