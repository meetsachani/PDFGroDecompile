package com.bytedance.sdk.openadsdk.EM.Is;

import com.bytedance.sdk.component.bTR.vDE;
import com.bytedance.sdk.component.rJU.Is.eV.EM;

class VH implements EM {
    private final vDE Is;

    public VH(vDE vde) {
        this.Is = vde;
    }

    public String Eq() {
        vDE vde = this.Is;
        return vde != null ? vde.vDE() : "";
    }

    public boolean Is() {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.rJU();
        }
        return false;
    }

    public int vDE() {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.Is();
        }
        return -1;
    }
}
