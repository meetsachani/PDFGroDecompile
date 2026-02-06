package com.bytedance.adsdk.vDE.Is.Is;

import com.bytedance.adsdk.vDE.Eq.vDE.Dv;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import java.util.ArrayList;
import java.util.List;

public class feP implements Eq, Is.C0043Is {
    private final Dv.Is EM;
    private final List<Is.C0043Is> Eq = new ArrayList();
    private final String Is;
    private final Is<?, Float> bTR;
    private final Is<?, Float> eV;
    private final Is<?, Float> rJU;
    private final boolean vDE;

    public feP(com.bytedance.adsdk.vDE.Eq.Eq.Is is, Dv dv) {
        this.Is = dv.Is();
        this.vDE = dv.rJU();
        this.EM = dv.vDE();
        Is<Float, Float> Is2 = dv.EM().Is();
        this.eV = Is2;
        Is<Float, Float> Is3 = dv.Eq().Is();
        this.rJU = Is3;
        Is<Float, Float> Is4 = dv.eV().Is();
        this.bTR = Is4;
        is.Is((Is<?, ?>) Is2);
        is.Is((Is<?, ?>) Is3);
        is.Is((Is<?, ?>) Is4);
        Is2.Is((Is.C0043Is) this);
        Is3.Is((Is.C0043Is) this);
        Is4.Is((Is.C0043Is) this);
    }

    public Is<?, Float> EM() {
        return this.rJU;
    }

    public Is<?, Float> Eq() {
        return this.eV;
    }

    public void Is(List<Eq> list, List<Eq> list2) {
    }

    public Is<?, Float> eV() {
        return this.bTR;
    }

    public boolean rJU() {
        return this.vDE;
    }

    public Dv.Is vDE() {
        return this.EM;
    }

    public void Is() {
        for (int i = 0; i < this.Eq.size(); i++) {
            this.Eq.get(i).Is();
        }
    }

    public void Is(Is.C0043Is is) {
        this.Eq.add(is);
    }
}
