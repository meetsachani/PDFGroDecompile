package com.bytedance.sdk.openadsdk.core.nO.Eq;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.sWS;
import com.bytedance.sdk.openadsdk.core.vW;

public class vDE {
    private Is EM;
    private feP Eq;
    private Eq Is;
    private Context vDE;

    public static class Is {
        public static Eq Is(Context context, feP fep) {
            if (sWS.Is(fep)) {
                return new EM(context, fep);
            }
            return null;
        }
    }

    public vDE(Context context, feP fep) {
        this.vDE = context;
        this.Eq = fep;
    }

    public void Eq() {
        Eq eq = this.Is;
        if (eq != null) {
            eq.Eq();
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.core.Da.sWS sws) {
        Eq Is2 = Is.Is(this.vDE, this.Eq);
        this.Is = Is2;
        if (Is2 != null) {
            Is2.Is();
            this.Is.Is(sws);
        }
    }

    public View vDE() {
        Eq eq = this.Is;
        if (eq != null) {
            return eq.EM();
        }
        return null;
    }

    public void Is(Is is) {
        this.EM = is;
        Eq eq = this.Is;
        if (eq != null) {
            eq.Is(is);
        }
    }

    public void Is(int i) {
        vW eV;
        Eq eq = this.Is;
        if ((eq instanceof EM) && (eV = ((EM) eq).eV()) != null && eV.Is() != null) {
            eV.Is().Is(i);
        }
    }

    public void Is() {
        Eq eq = this.Is;
        if (eq != null) {
            eq.vDE();
        }
    }
}
