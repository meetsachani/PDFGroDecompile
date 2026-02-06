package com.bytedance.sdk.openadsdk.component.reward.vDE;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.vDE.vDE;
import com.bytedance.sdk.openadsdk.component.reward.view.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;

public class VH extends vDE {
    /* access modifiers changed from: private */
    public Eq sWS;

    public VH(Is is) {
        super(is);
    }

    private boolean vW() {
        return feP.eV(this.vDE);
    }

    public vDE.Is EM() {
        return new vDE.Is() {
            public void Is(boolean z) {
                if (VH.this.sWS != null) {
                    VH.this.sWS.setIsMute(z);
                }
            }
        };
    }

    public FrameLayout aW() {
        Eq eq = this.sWS;
        if (eq != null) {
            return eq.getVideoContainer();
        }
        return null;
    }

    public void bTR() {
        this.rJU.EM(8);
        this.rJU.vDE(8);
        if (this.vDE.Lv() == 2) {
            this.Da.Is(false);
            this.Da.Eq(false);
            this.Da.EM(false);
            this.rJU.rJU(8);
            return;
        }
        this.Da.Is(this.vDE.BI());
        this.Da.Eq(vW());
        this.Da.EM(vW());
        if (vW()) {
            this.rJU.rJU(8);
            return;
        }
        this.Da.eV();
        this.rJU.rJU(0);
    }

    public boolean eV() {
        return vW();
    }

    public boolean rJU() {
        return vW();
    }

    public void Is(FrameLayout frameLayout) {
        Eq eq = new Eq(this.Is.Vf, this.PLq);
        this.sWS = eq;
        eq.setDownloadListener(this.eAq);
        Eq eq2 = this.sWS;
        feP fep = this.vDE;
        Is is = this.Is;
        eq2.Is(fep, is.Zc, is.SFV, this.Eq, this.EM);
        frameLayout.addView(this.sWS.getInteractionStyleRootView());
    }

    public static boolean Is(feP fep) {
        if (!fep.hD() && fep.DDX() != 100.0f) {
            return true;
        }
        return false;
    }
}
