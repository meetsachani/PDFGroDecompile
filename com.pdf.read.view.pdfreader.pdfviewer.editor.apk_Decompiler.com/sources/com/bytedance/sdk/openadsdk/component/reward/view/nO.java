package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.core.Da.Da;
import com.bytedance.sdk.openadsdk.core.Da.VH;
import com.bytedance.sdk.openadsdk.core.Da.sWS;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import org.json.JSONObject;

public class nO {
    private final String Da;
    boolean EM = false;
    boolean Eq = false;
    rJU Is;
    private boolean PLq;
    private EM VH;
    private final feP bTR;
    boolean eV = false;
    private final Is nO;
    private final Activity rJU;
    Handler vDE;

    public nO(Is is) {
        this.nO = is;
        this.rJU = is.Vf;
        this.bTR = is.vDE;
        this.Da = is.eV;
    }

    public void Bm() {
        if (feP.eV(this.bTR) && this.bTR.ZFE() == 3 && this.bTR.Pal() == 0) {
            try {
                if (this.bTR.rXH() == 1) {
                    int vDE2 = Ayh.vDE(uQ.Is(), 90.0f);
                    FrameLayout frameLayout = (FrameLayout) this.VH.getBackupContainerBackgroundView();
                    if (frameLayout != null) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                        layoutParams.bottomMargin = vDE2;
                        frameLayout.setLayoutParams(layoutParams);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void Da() {
        EM em = this.VH;
        if (em != null) {
            em.PLq();
        }
    }

    public boolean EM() {
        return this.EM;
    }

    public boolean Eq() {
        return this.Eq;
    }

    public void Is(AdSlot adSlot, ID id) {
        if (!this.eV) {
            this.eV = true;
            EM em = new EM(this.nO, adSlot, this.Da);
            this.VH = em;
            id.Is((ySz) em, em.getVideoFrameLayout());
        }
    }

    public boolean PLq() {
        EM em = this.VH;
        if (em != null) {
            return em.vW instanceof com.bytedance.sdk.component.adexpress.eV.Is;
        }
        return false;
    }

    public boolean VH() {
        EM em = this.VH;
        if (em == null) {
            return false;
        }
        return em.feP();
    }

    public void bTR() {
        EM em = this.VH;
        if (em != null) {
            em.nO();
        }
    }

    public void eAq() {
        EM em = this.VH;
        if (em != null) {
            em.ID();
        }
    }

    public Handler eV() {
        if (this.vDE == null) {
            this.vDE = new Handler(Looper.getMainLooper());
        }
        return this.vDE;
    }

    public int nO() {
        EM em = this.VH;
        if (em != null) {
            return em.getDynamicShowType();
        }
        return 0;
    }

    public void rJU() {
        if (!this.PLq) {
            this.PLq = true;
            EM em = this.VH;
            if (em != null) {
                em.eAq();
            }
            Handler handler = this.vDE;
            if (handler != null) {
                handler.removeCallbacksAndMessages((Object) null);
            }
        }
    }

    public FrameLayout vDE() {
        EM em = this.VH;
        if (em == null) {
            return null;
        }
        FrameLayout videoFrameLayout = em.getVideoFrameLayout();
        if (this.VH.feP()) {
            Bm();
        }
        return videoFrameLayout;
    }

    public void vZ() {
        EM em = this.VH;
        if (em != null) {
            em.Dv();
            this.VH.nO();
        }
    }

    public EM Is() {
        return this.VH;
    }

    public void vDE(boolean z) {
        this.EM = z;
    }

    public void Is(boolean z) {
        this.Eq = z;
    }

    public void Is(VH vh, Da da) {
        feP fep;
        if (this.VH != null && (fep = this.bTR) != null) {
            this.Is = Is(fep);
            vh.Is((View) this.VH);
            vh.Is(this.Is);
            this.VH.setClickListener(vh);
            da.Is((View) this.VH);
            da.Is(this.Is);
            this.VH.setClickCreativeListener(da);
        }
    }

    private rJU Is(feP fep) {
        if (fep.tm() == 4) {
            return bTR.Is(this.rJU, this.Da);
        }
        return null;
    }

    public void Is(sWS sws) {
        EM em = this.VH;
        if (em != null) {
            em.setExpressVideoListenerProxy(sws);
        }
    }

    public void Is(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        EM em = this.VH;
        if (em != null) {
            em.setExpressInteractionListener(pAGExpressAdWrapperListener);
        }
    }

    public JSONObject Is(JSONObject jSONObject) {
        EM em = this.VH;
        if (em != null) {
            return em.Is(jSONObject, this.nO.vDE);
        }
        return null;
    }

    public void Is(int i, boolean z) {
        EM em = this.VH;
        if (em != null) {
            em.Is(i, z, false);
        }
    }

    public void Is(int i, String str) {
        EM em = this.VH;
        if (em != null) {
            em.vDE(i, str);
        }
    }
}
