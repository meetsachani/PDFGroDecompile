package com.bytedance.adsdk.vDE.Eq.vDE;

import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Eq.Is;
import com.bytedance.adsdk.vDE.rJU.eV;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Bm {
    private boolean Eq;
    private final List<Is> Is;
    private PointF vDE;

    public Bm(PointF pointF, boolean z, List<Is> list) {
        this.vDE = pointF;
        this.Eq = z;
        this.Is = new ArrayList(list);
    }

    public List<Is> Eq() {
        return this.Is;
    }

    public void Is(float f, float f2) {
        if (this.vDE == null) {
            this.vDE = new PointF();
        }
        this.vDE.set(f, f2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ShapeData{numCurves=");
        sb.append(this.Is.size());
        sb.append("closed=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.Eq, '}');
    }

    public boolean vDE() {
        return this.Eq;
    }

    public PointF Is() {
        return this.vDE;
    }

    public Bm() {
        this.Is = new ArrayList();
    }

    public void Is(boolean z) {
        this.Eq = z;
    }

    public void Is(Bm bm, Bm bm2, float f) {
        if (this.vDE == null) {
            this.vDE = new PointF();
        }
        this.Eq = bm.vDE() || bm2.vDE();
        if (bm.Eq().size() != bm2.Eq().size()) {
            bm.Eq().size();
            bm2.Eq().size();
        }
        int min = Math.min(bm.Eq().size(), bm2.Eq().size());
        if (this.Is.size() < min) {
            for (int size = this.Is.size(); size < min; size++) {
                this.Is.add(new Is());
            }
        } else if (this.Is.size() > min) {
            for (int size2 = this.Is.size() - 1; size2 >= min; size2--) {
                List<Is> list = this.Is;
                list.remove(list.size() - 1);
            }
        }
        PointF Is2 = bm.Is();
        PointF Is3 = bm2.Is();
        Is(eV.Is(Is2.x, Is3.x, f), eV.Is(Is2.y, Is3.y, f));
        for (int size3 = this.Is.size() - 1; size3 >= 0; size3--) {
            Is is = bm.Eq().get(size3);
            Is is2 = bm2.Eq().get(size3);
            PointF Is4 = is.Is();
            PointF vDE2 = is.vDE();
            PointF Eq2 = is.Eq();
            PointF Is5 = is2.Is();
            PointF vDE3 = is2.vDE();
            PointF Eq3 = is2.Eq();
            this.Is.get(size3).Is(eV.Is(Is4.x, Is5.x, f), eV.Is(Is4.y, Is5.y, f));
            this.Is.get(size3).vDE(eV.Is(vDE2.x, vDE3.x, f), eV.Is(vDE2.y, vDE3.y, f));
            this.Is.get(size3).Eq(eV.Is(Eq2.x, Eq3.x, f), eV.Is(Eq2.y, Eq3.y, f));
        }
    }
}
