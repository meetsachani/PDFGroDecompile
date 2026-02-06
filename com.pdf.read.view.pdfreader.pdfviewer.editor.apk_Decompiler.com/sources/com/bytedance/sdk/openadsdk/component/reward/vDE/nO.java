package com.bytedance.sdk.openadsdk.component.reward.vDE;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.Is.Da;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.vDE;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

public class nO extends vDE {
    public nO(Is is) {
        super(is);
    }

    public void Dv() {
        if (this.Is.DaZ.Da(Da.Eq) && SSI.uQ(this.Is.vDE)) {
            this.Is.DaZ.Eq("return_foreground");
            vDE vde = this.vZ;
            if ((vde == null || !vde.isShowing()) && this.Is.DaZ.vDE() >= 0.0f) {
                this.Is.DaZ.eV(0);
            }
        }
    }

    public void Is(FrameLayout frameLayout) {
    }

    public void bTR() {
    }

    public boolean eV() {
        return true;
    }

    public void feP() {
        super.feP();
        if (SSI.uQ(this.Is.vDE)) {
            this.nO.removeMessages(600);
            this.Is.DaZ.Eq("go_background");
        }
    }

    public boolean rJU() {
        return true;
    }

    public void uQ() {
        if (SSI.Da(this.vDE) && this.Is.Tf.Ayh() && !this.Is.Tf.oGK()) {
            ID();
        }
        if (SSI.bTR(this.Is.vDE)) {
            if (DeviceUtils.bTR() == 0) {
                this.Is.sO = true;
            }
            Is is = this.Is;
            if (is.sO) {
                is.jT.vDE(true);
                this.Is.DaZ.eV(true);
            }
        }
        this.Is.mKm.Is();
    }

    public void ySz() {
        super.ySz();
        if (SSI.uQ(this.Is.vDE)) {
            this.nO.removeMessages(600);
            this.Is.DaZ.Eq("go_background");
        }
    }

    public static boolean Is(feP fep) {
        return SSI.bTR(fep) || SSI.uQ(fep);
    }
}
