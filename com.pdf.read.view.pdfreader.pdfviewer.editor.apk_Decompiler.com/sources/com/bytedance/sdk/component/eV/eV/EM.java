package com.bytedance.sdk.component.eV.eV;

import com.bytedance.sdk.component.eV.Eq.Eq;
import com.bytedance.sdk.component.eV.vDE;

public class EM extends Is {
    public void Is(Eq eq) {
        vDE Dv = eq.Dv();
        if (Dv != null) {
            if (Dv.eV()) {
                eq.Is((VH) new nO());
                return;
            } else if (Dv.bTR()) {
                eq.Is((VH) new rJU());
                return;
            }
        }
        eq.Is((VH) new PLq());
    }

    public String Is() {
        return "cache_policy";
    }
}
