package com.bytedance.adsdk.vDE.Is.vDE;

import com.bytedance.adsdk.vDE.bTR.Eq;
import com.bytedance.adsdk.vDE.bTR.Is;
import com.bytedance.adsdk.vDE.rJU.eV;
import java.util.List;

public class eAq extends bTR<Eq> {
    private final Eq EM = new Eq();

    public eAq(List<Is<Eq>> list) {
        super(list);
    }

    /* renamed from: vDE */
    public Eq Is(Is<Eq> is, float f) {
        T t;
        T t2 = is.Is;
        if (t2 == null || (t = is.vDE) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        Eq eq = (Eq) t2;
        Eq eq2 = (Eq) t;
        if (this.Eq == null) {
            this.EM.Is(eV.Is(eq.Is(), eq2.Is(), f), eV.Is(eq.vDE(), eq2.vDE(), f));
            return this.EM;
        }
        is.bTR.getClass();
        EM();
        Da();
        throw null;
    }
}
