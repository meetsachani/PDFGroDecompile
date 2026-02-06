package com.bytedance.sdk.openadsdk.component.reward.vDE;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.component.reward.Is.YWK;
import com.bytedance.sdk.openadsdk.component.reward.Is.uQ;
import com.bytedance.sdk.openadsdk.component.reward.Is.vZ;
import com.bytedance.sdk.openadsdk.component.reward.view.EM;
import com.bytedance.sdk.openadsdk.component.reward.view.eAq;
import com.bytedance.sdk.openadsdk.core.eAq.EM.vDE;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

public class Is {
    protected final vZ Da;
    protected int EM;
    protected int Eq;
    protected com.bytedance.sdk.openadsdk.component.reward.Is.Is Is;
    protected vDE VH;
    protected final uQ bTR;
    protected final YWK eV;
    protected zN nO;
    protected final eAq rJU;
    protected feP vDE;

    public Is(com.bytedance.sdk.openadsdk.component.reward.Is.Is is) {
        this.Is = is;
        this.vDE = is.vDE;
        this.Eq = is.sIi;
        this.EM = is.UJ;
        this.eV = is.iEF;
        this.rJU = is.sp;
        this.bTR = is.Tf;
        this.Da = is.jT;
    }

    public void Eq() {
        if (SSI.vDE(this.Is.vDE) && DeviceUtils.bTR() == 0) {
            this.Is.sO = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        is.jT.vDE(is.sO);
    }

    public void Is(vDE vde, zN zNVar) {
        this.VH = vde;
        this.nO = zNVar;
    }

    public boolean vDE() {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
        if (is.Pal == null && is.iEF.bTR() && (ID.Eq(this.Is.vDE) || !feP.eV(this.Is.vDE))) {
            return false;
        }
        if (!ID.vDE(this.Is.vDE) || !this.Is.Dv.get()) {
            return !this.Is.nO.get() && !this.Is.PLq.get() && !SSI.uQ(this.Is.vDE);
        }
        FrameLayout rJU2 = this.Is.sp.rJU();
        rJU2.setVisibility(4);
        rJU2.setVisibility(0);
        return false;
    }

    public boolean Is() {
        return this.Is.vDE.sZy() || this.Is.vDE.sLi() == 15 || this.Is.vDE.sLi() == 5 || this.Is.vDE.sLi() == 50;
    }

    public void Is(boolean z) {
        if (!this.Is.nO.get()) {
            feP fep = this.vDE;
            if (fep == null || !fep.aQC()) {
                if (!z) {
                    this.Da.Eq(false);
                    this.Da.Is(false);
                    this.Da.EM(false);
                    this.Is.sp.rJU(8);
                } else {
                    this.Da.Is(this.Is.vDE.BI());
                    if (SSI.uQ(this.Is.vDE) || Is()) {
                        this.Da.Eq(true);
                    }
                    if (Is() || ((this instanceof Da) && this.Is.vDE.EM())) {
                        this.Da.EM(true);
                    } else {
                        this.Da.eV();
                        this.Is.sp.rJU(0);
                    }
                }
                if (z) {
                    com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.Is;
                    if (is.Zc != EM.Is) {
                        is.sp.vDE(8);
                        this.Is.sp.EM(8);
                        return;
                    }
                    is.sp.vDE(0);
                    this.Is.sp.Eq(0);
                    this.Is.sp.EM(0);
                    return;
                }
                this.Is.sp.vDE(4);
                this.Is.sp.Eq(8);
                this.Is.sp.EM(8);
                return;
            }
            this.Da.Eq(false);
            this.Da.Is(true);
            this.Is.sp.vDE(8);
            this.Is.sp.EM(8);
        }
    }
}
