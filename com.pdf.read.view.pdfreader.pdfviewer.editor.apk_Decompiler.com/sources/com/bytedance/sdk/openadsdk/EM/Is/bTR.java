package com.bytedance.sdk.openadsdk.EM.Is;

import com.bytedance.sdk.component.bTR.vDE.vDE;
import com.bytedance.sdk.component.rJU.Is.eV.EM;
import com.bytedance.sdk.component.rJU.Is.eV.Eq;

class bTR implements Eq {
    private final vDE Is;

    public bTR() {
        vDE Eq = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().Eq();
        this.Is = Eq;
        Eq.Is(7);
        Eq.Is("track_url");
    }

    public void Is(String str) {
        this.Is.vDE(str);
    }

    public void Is(String str, String str2) {
        this.Is.vDE(str, str2);
    }

    public EM Is() {
        return new VH(this.Is.Is());
    }
}
