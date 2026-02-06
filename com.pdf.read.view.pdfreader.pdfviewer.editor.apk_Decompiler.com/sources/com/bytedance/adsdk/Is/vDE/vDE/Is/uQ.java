package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.Eq;
import com.bytedance.adsdk.Is.vDE.EM.eV;
import com.bytedance.adsdk.Is.vDE.EM.rJU;
import com.bytedance.adsdk.Is.vDE.vDE.Is;

public abstract class uQ implements Is {
    protected Eq Eq;
    protected Is Is;
    protected Is vDE;

    public uQ(Eq eq) {
        this.Eq = eq;
    }

    public void Is(Is is) {
        this.Is = is;
    }

    public String toString() {
        return vDE();
    }

    public void vDE(Is is) {
        this.vDE = is;
    }

    public eV Is() {
        return rJU.OPERATOR_RESULT;
    }

    public String vDE() {
        return this.Is.vDE() + this.Eq.Is() + this.vDE.vDE();
    }
}
