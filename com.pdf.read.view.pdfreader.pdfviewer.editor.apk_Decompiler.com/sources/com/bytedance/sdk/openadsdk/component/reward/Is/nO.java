package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.eV;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.ySz.Is.Is;
import java.util.concurrent.atomic.AtomicBoolean;

public class nO {
    protected boolean Bm;
    protected final Activity Da;
    protected AtomicBoolean ID = new AtomicBoolean(false);
    protected final Is PLq;
    @NonNull
    protected final feP VH;
    protected FrameLayout YWK;
    protected volatile boolean bTR;
    protected boolean eAq;
    protected final String nO;
    protected boolean sWS;
    protected Is uQ;
    protected boolean vZ;

    public nO(Is is) {
        this.PLq = is;
        this.Da = is.Vf;
        this.nO = is.eV;
        feP fep = is.vDE;
        this.VH = fep;
        this.vZ = SSI.eV(fep);
    }

    private void bTR() {
        int UIW = this.VH.UIW();
        if (UIW == -1) {
            if (SSI.VH(this.VH)) {
                Is is = this.uQ;
                if (is == null || !is.eV()) {
                    this.PLq.fbV.Xfp();
                    return;
                } else {
                    this.PLq.Dv.set(true);
                    this.PLq.fbV.sWS();
                }
            } else {
                this.PLq.Dv.set(true);
                this.PLq.fbV.sWS();
            }
        } else if (UIW >= 0) {
            this.PLq.jT.EM(false);
            if (SSI.VH(this.VH)) {
                Is is2 = this.uQ;
                if (is2 == null || !is2.eV()) {
                    this.PLq.qE.sendEmptyMessageDelayed(1, (long) UIW);
                    return;
                }
                this.PLq.qE.sendEmptyMessageDelayed(600, (long) UIW);
            } else {
                this.PLq.qE.sendEmptyMessageDelayed(600, (long) UIW);
            }
        } else {
            return;
        }
        Is is3 = this.PLq;
        if (is3.mKm != null && is3.EM()) {
            this.PLq.mKm.Is((long) UIW);
        }
    }

    public void Da() {
    }

    public void EM() {
        Is is;
        if (this.vZ && !this.ID.get() && (is = this.uQ) != null) {
            is.vDE();
        }
    }

    public void Eq() {
        if (this.vZ) {
            this.bTR = true;
            Eq(this.PLq.sO);
            this.uQ.Is();
            bTR();
            if (SSI.nO(this.VH)) {
                this.PLq.Tf.rJU();
            }
        }
    }

    public void Is(int i) {
    }

    public void PLq() {
        if (this.ID.compareAndSet(false, true)) {
            Is is = this.uQ;
            if (is != null) {
                is.Is(true);
            }
            this.PLq.Tf.bTR(true);
            Is is2 = this.PLq;
            is2.Zgl.Is(true, is2.fbV);
            if (this.PLq.Zgl.rJU()) {
                Is is3 = this.PLq;
                is3.mKm.Is((long) is3.Da);
                return;
            }
            Is is4 = this.PLq;
            is4.Tf.Is(is4.sO, true);
            this.PLq.Tf.Eq(true);
            this.PLq.Tf.vDE(true);
            this.PLq.qE.removeMessages(600);
            return;
        }
        this.PLq.Tf.VH();
    }

    public boolean VH() {
        return false;
    }

    public void eV() {
        Is is;
        if (this.vZ && !this.ID.get() && (is = this.uQ) != null) {
            is.Eq();
        }
    }

    public boolean nO() {
        return this.bTR;
    }

    public void rJU() {
        if (this.vZ && !this.sWS) {
            this.sWS = true;
            Is is = this.uQ;
            if (is != null) {
                is.EM();
            }
            FrameLayout frameLayout = this.YWK;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    public void vDE(boolean z) {
        if (this.vZ) {
            Is is = this.PLq;
            if (is.OD) {
                this.YWK = (FrameLayout) is.Ayh.findViewById(YWK.HDQ);
                Is(z);
            }
        }
    }

    public void Is(long j) {
    }

    public void Is() {
        if (this.vZ && !this.eAq) {
            this.eAq = true;
        }
    }

    public rJU vDE() {
        return new rJU() {
            public void Is() {
                nO.this.PLq.Ki.vDE(false);
            }
        };
    }

    public void Is(boolean z) {
        FrameLayout frameLayout = this.YWK;
        if (frameLayout != null) {
            Is is = this.PLq;
            Is is2 = new Is(is.oGK, this.VH, is.SFV, z, frameLayout);
            this.uQ = is2;
            is2.Is(this.PLq.Ki);
            this.uQ.Is(true, vDE());
        }
    }

    public void Eq(boolean z) {
        if (this.vZ && this.uQ != null && this.bTR) {
            this.uQ.Is(z);
        }
    }

    public void Is(eV eVVar) {
        Is is;
        if (this.vZ && (is = this.uQ) != null) {
            is.Is((com.bytedance.sdk.openadsdk.core.vDE.Is) eVVar);
        }
    }
}
