package com.bytedance.adsdk.vDE.Is.vDE;

import com.bytedance.adsdk.vDE.Eq.vDE.EM;
import com.bytedance.adsdk.vDE.bTR.Is;
import java.util.List;

public class eV extends bTR<EM> {
    private final EM EM;

    public eV(List<Is<EM>> list) {
        super(list);
        int i = 0;
        EM em = (EM) list.get(0).Is;
        i = em != null ? em.Eq() : i;
        this.EM = new EM(new float[i], new int[i]);
    }

    /* renamed from: vDE */
    public EM Is(Is<EM> is, float f) {
        this.EM.Is((EM) is.Is, (EM) is.vDE, f);
        return this.EM;
    }
}
