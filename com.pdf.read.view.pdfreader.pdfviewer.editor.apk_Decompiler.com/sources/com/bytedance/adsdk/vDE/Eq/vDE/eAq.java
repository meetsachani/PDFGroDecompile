package com.bytedance.adsdk.vDE.Eq.vDE;

import com.bytedance.adsdk.vDE.Eq.Eq.Is;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.Is.Is.YWK;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;

public class eAq implements Eq {
    private final com.bytedance.adsdk.vDE.Eq.Is.eAq EM;
    private final vDE Eq;
    private final String Is;
    private final boolean eV;
    private final vDE vDE;

    public eAq(String str, vDE vde, vDE vde2, com.bytedance.adsdk.vDE.Eq.Is.eAq eaq, boolean z) {
        this.Is = str;
        this.vDE = vde;
        this.Eq = vde2;
        this.EM = eaq;
        this.eV = z;
    }

    public com.bytedance.adsdk.vDE.Eq.Is.eAq EM() {
        return this.EM;
    }

    public vDE Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public boolean eV() {
        return this.eV;
    }

    public vDE vDE() {
        return this.vDE;
    }

    public Eq Is(VH vh, bTR btr, Is is) {
        return new YWK(vh, is, this);
    }
}
