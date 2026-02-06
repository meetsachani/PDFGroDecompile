package com.bytedance.sdk.openadsdk.uQ;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.uQ.vDE.Is;

class eV implements EM {
    private int EM;
    private int Eq;
    long Is = System.currentTimeMillis();
    private int eV;
    private EM vDE;

    public eV(EM em, int i, int i2, int i3) {
        this.vDE = em;
        this.Eq = i;
        this.EM = i2;
        this.eV = i3;
    }

    public Is generatorModel() {
        Is generatorModel = this.vDE.generatorModel();
        generatorModel.Is(BuildConfig.VERSION_NAME);
        generatorModel.Is(this.Eq);
        generatorModel.vDE(this.EM);
        generatorModel.Eq(this.eV);
        generatorModel.vDE(this.Is);
        generatorModel.rJU(VH.vDE().bTR());
        generatorModel.EM(Bm.EM());
        return generatorModel;
    }
}
