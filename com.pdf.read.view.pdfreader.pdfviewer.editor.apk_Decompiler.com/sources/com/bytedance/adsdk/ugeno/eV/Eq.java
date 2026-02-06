package com.bytedance.adsdk.ugeno.eV;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

public class Eq {
    List<Integer> Bm = new ArrayList();
    int Da;
    int EM = Integer.MIN_VALUE;
    int Eq = Integer.MIN_VALUE;
    boolean ID;
    int Is = Integer.MAX_VALUE;
    float PLq;
    int VH;
    int YWK;
    int bTR;
    int eAq;
    int eV;
    float nO;
    int rJU;
    int sWS;
    boolean uQ;
    int vDE = Integer.MAX_VALUE;
    int vZ;

    public int Is() {
        return this.bTR;
    }

    public int vDE() {
        return this.Da - this.VH;
    }

    public void Is(View view, int i, int i2, int i3, int i4) {
        vDE vde = (vDE) view.getLayoutParams();
        this.Is = Math.min(this.Is, (view.getLeft() - vde.vZ()) - i);
        this.vDE = Math.min(this.vDE, (view.getTop() - vde.Bm()) - i2);
        this.Eq = Math.max(this.Eq, vde.sWS() + view.getRight() + i3);
        this.EM = Math.max(this.EM, vde.YWK() + view.getBottom() + i4);
    }
}
