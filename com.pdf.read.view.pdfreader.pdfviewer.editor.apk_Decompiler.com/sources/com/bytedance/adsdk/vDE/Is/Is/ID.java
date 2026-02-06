package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Path;
import com.bytedance.adsdk.vDE.Eq.vDE.Dv;
import com.bytedance.adsdk.vDE.Eq.vDE.uQ;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.Is.vDE.vZ;
import com.bytedance.adsdk.vDE.VH;
import java.util.ArrayList;
import java.util.List;

public class ID implements vZ, Is.C0043Is {
    private final VH EM;
    private final boolean Eq;
    private final Path Is = new Path();
    private final vDE bTR = new vDE();
    private final vZ eV;
    private boolean rJU;
    private final String vDE;

    public ID(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, uQ uQVar) {
        this.vDE = uQVar.Is();
        this.Eq = uQVar.Eq();
        this.EM = vh;
        vZ EM2 = uQVar.vDE().Is();
        this.eV = EM2;
        is.Is((Is<?, ?>) EM2);
        EM2.Is((Is.C0043Is) this);
    }

    private void vDE() {
        this.rJU = false;
        this.EM.invalidateSelf();
    }

    public Path EM() {
        if (this.rJU) {
            return this.Is;
        }
        this.Is.reset();
        if (this.Eq) {
            this.rJU = true;
            return this.Is;
        }
        Path path = (Path) this.eV.bTR();
        if (path == null) {
            return this.Is;
        }
        this.Is.set(path);
        this.Is.setFillType(Path.FillType.EVEN_ODD);
        this.bTR.Is(this.Is);
        this.rJU = true;
        return this.Is;
    }

    public void Is() {
        vDE();
    }

    public void Is(List<Eq> list, List<Eq> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            Eq eq = list.get(i);
            if (eq instanceof feP) {
                feP fep = (feP) eq;
                if (fep.vDE() == Dv.Is.SIMULTANEOUSLY) {
                    this.bTR.Is(fep);
                    fep.Is(this);
                }
            }
            if (eq instanceof Dv) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((Dv) eq);
            }
        }
        this.eV.Is(arrayList);
    }
}
