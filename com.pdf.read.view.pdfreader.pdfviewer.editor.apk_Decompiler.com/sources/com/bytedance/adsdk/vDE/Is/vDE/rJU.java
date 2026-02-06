package com.bytedance.adsdk.vDE.Is.vDE;

import com.bytedance.adsdk.vDE.bTR.Is;
import com.bytedance.adsdk.vDE.rJU.eV;
import java.util.List;

public class rJU extends bTR<Integer> {
    public rJU(List<Is<Integer>> list) {
        super(list);
    }

    public int Eq(Is<Integer> is, float f) {
        if (is.Is == null || is.vDE == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        } else if (this.Eq == null) {
            return eV.Is(is.Da(), is.VH(), f);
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
