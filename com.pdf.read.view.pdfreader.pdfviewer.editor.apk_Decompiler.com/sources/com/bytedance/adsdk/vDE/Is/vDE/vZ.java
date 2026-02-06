package com.bytedance.adsdk.vDE.Is.vDE;

import android.graphics.Path;
import com.bytedance.adsdk.vDE.Eq.vDE.Bm;
import com.bytedance.adsdk.vDE.Is.Is.Dv;
import com.bytedance.adsdk.vDE.bTR.Is;
import com.bytedance.adsdk.vDE.rJU.eV;
import java.util.List;

public class vZ extends Is<Bm, Path> {
    private final Bm EM = new Bm();
    private final Path eV = new Path();
    private List<Dv> rJU;

    public vZ(List<Is<Bm>> list) {
        super(list);
    }

    /* renamed from: vDE */
    public Path Is(Is<Bm> is, float f) {
        this.EM.Is((Bm) is.Is, (Bm) is.vDE, f);
        Bm bm = this.EM;
        List<Dv> list = this.rJU;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                bm = this.rJU.get(size).Is(bm);
            }
        }
        eV.Is(bm, this.eV);
        return this.eV;
    }

    public void Is(List<Dv> list) {
        this.rJU = list;
    }
}
