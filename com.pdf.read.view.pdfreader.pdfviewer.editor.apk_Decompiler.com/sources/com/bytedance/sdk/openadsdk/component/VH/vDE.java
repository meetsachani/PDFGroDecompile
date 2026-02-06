package com.bytedance.sdk.openadsdk.component.VH;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.Da.Eq;
import com.bytedance.sdk.openadsdk.component.Da.Is;
import com.bytedance.sdk.openadsdk.core.Da.Xfp;
import com.bytedance.sdk.openadsdk.core.Da.sWS;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.EM;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.eAq.bTR;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import org.json.JSONObject;

public class vDE extends ySz {
    private Eq Da;
    float EM = 1.0f;
    int Eq = 0;
    boolean Is = true;
    private C3794eyd3OXAZgV JB;
    private FrameLayout Tf;
    private final Is bTR;
    private com.bytedance.sdk.openadsdk.component.rJU.Is by;
    private final com.bytedance.sdk.openadsdk.component.Is eV;
    private final com.bytedance.sdk.openadsdk.component.rJU.vDE rJU;
    boolean vDE = false;

    public vDE(@NonNull Context context, feP fep, AdSlot adSlot, String str, com.bytedance.sdk.openadsdk.component.Is is, com.bytedance.sdk.openadsdk.component.rJU.vDE vde, Is is2) {
        super(context, fep, adSlot, str, true, true);
        this.eV = is;
        this.rJU = vde;
        this.bTR = is2;
        if (fep != null && fep.CJq() != null) {
            this.Eq = fep.CJq().vDE();
            this.EM = fep.CJq().Is();
        }
    }

    /* access modifiers changed from: private */
    public void Eq(Bm bm) {
        if (bm != null) {
            if (bm.Is() == null) {
                double rJU2 = bm.rJU();
                double bTR2 = bm.bTR();
                double Da2 = bm.Da();
                double VH = bm.VH();
                int vDE2 = Ayh.vDE(this.VH, (float) rJU2);
                int vDE3 = Ayh.vDE(this.VH, (float) bTR2);
                int vDE4 = Ayh.vDE(this.VH, (float) Da2);
                int vDE5 = Ayh.vDE(this.VH, (float) VH);
                if ((VH == 0.0d || Da2 == 0.0d) && this.vW.Eq() != 7 && this.vW.Eq() != 10) {
                    return;
                }
                if ((this.vW.Eq() == 7 || this.vW.Eq() == 10) && (bm instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.vDE)) {
                    FrameLayout YWK = ((com.bytedance.sdk.openadsdk.core.nO.rJU.vDE) bm).YWK();
                    if (YWK != null) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams.gravity = 17;
                        YWK.addView(this.Tf, layoutParams);
                        return;
                    }
                    return;
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.Tf.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new FrameLayout.LayoutParams(vDE4, vDE5);
                }
                layoutParams2.width = vDE4;
                layoutParams2.height = vDE5;
                layoutParams2.topMargin = vDE3;
                layoutParams2.leftMargin = vDE2;
                layoutParams2.setMarginStart(vDE2);
                layoutParams2.setMarginEnd(layoutParams2.rightMargin);
                this.Tf.setLayoutParams(layoutParams2);
            } else if (this.Is) {
                bm.Is().setTag(com.bytedance.sdk.component.adexpress.dynamic.Is.rJU, 1);
                ((FrameLayout) bm.Is()).removeAllViews();
                FrameLayout frameLayout = (FrameLayout) bm.Is();
                this.Tf = frameLayout;
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).gravity = 17;
                this.Is = false;
            }
        }
    }

    public long EM() {
        return this.bTR.Eq();
    }

    public void Is(int i, String str) {
    }

    public void bTR() {
        this.sWS = true;
        this.Tf = new FrameLayout(this.VH);
        if (!EM.Is(this.eAq) && !EM.vDE(this.eAq)) {
            addView(this.Tf, new FrameLayout.LayoutParams(-1, -1));
        }
        super.bTR();
        setVideoFrameChangeListener(new bTR() {
            public void Is(Bm bm) {
                vDE.this.vDE(bm);
            }
        });
    }

    public int eV() {
        Eq eq = this.Da;
        if (eq != null && eq.bTR()) {
            return 1;
        }
        Eq eq2 = this.Da;
        if (eq2 != null && eq2.rJU()) {
            return 3;
        }
        Eq eq3 = this.Da;
        if (eq3 != null && eq3.eV()) {
            return 2;
        }
        Eq eq4 = this.Da;
        if (eq4 == null || !eq4.Eq()) {
            Eq eq5 = this.Da;
            return (eq5 == null || !eq5.EM()) ? 3 : 5;
        }
        bTR(4);
        return 4;
    }

    public int getDynamicShowType() {
        if (this.vW == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.component.bTR.Is.Is(this.eAq, uQ.EM().rJU(String.valueOf(this.eAq.aqf())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.Tf;
    }

    public void rJU() {
        com.bytedance.sdk.openadsdk.component.rJU.Is is = this.by;
        if (is != null) {
            is.vDE(this);
        }
    }

    public void setExpressVideoListenerProxy(C3794eyd3OXAZgV eyd3oxazgv) {
        this.JB = eyd3oxazgv;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.rJU.Is is) {
        this.by = is;
    }

    public void setVideoManager(Eq eq) {
        this.Da = eq;
    }

    public void vDE(final Bm bm) {
        if (bm != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    vDE.this.Eq(bm);
                }
            });
        }
    }

    public void vDE() {
        super.vDE();
    }

    public void Is(com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em, Bm bm) {
        this.vW = em;
        if (em instanceof Xfp) {
            Xfp xfp = (Xfp) em;
            if (xfp.YWK() != null) {
                xfp.YWK().Is((sWS) this);
            }
        }
        if (bm != null && bm.Eq()) {
            vDE(bm);
        }
        super.Is(em, bm);
    }

    public void Is() {
        com.bytedance.sdk.openadsdk.component.rJU.Is is = this.by;
        if (is != null) {
            is.Is(this);
        }
    }

    public void Is(long j, long j2) {
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (em instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) {
            ((com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) em).Is(j, j2);
        }
    }

    public boolean Is(JSONObject jSONObject) {
        feP fep;
        if (jSONObject == null) {
            this.vDE = false;
            return false;
        }
        int i = this.Eq;
        if (i == 1 || i == 2) {
            int optInt = jSONObject.optInt("switch", 0);
            float optDouble = (float) jSONObject.optDouble("speed", 0.0d);
            this.EM = optDouble;
            if (!(optDouble > 0.0f || (fep = this.eAq) == null || fep.CJq() == null)) {
                this.EM = this.eAq.CJq().Is();
            }
            boolean z = optInt == 1;
            this.vDE = z;
            com.bytedance.sdk.openadsdk.component.rJU.vDE vde = this.rJU;
            if (vde != null) {
                vde.Is(this.Eq, this.EM, z);
                Eq eq = this.Da;
                if (!(eq == null || eq.vDE() == null || this.bTR == null)) {
                    this.Da.vDE().Is(this.bTR.Is());
                    com.bytedance.sdk.component.utils.ySz.Is("PAGAppOpenAdExpressView", "isAccelerate =" + this.vDE + ",total duration = " + this.Da.vDE().uQ());
                }
            }
            if (this.Eq == 1) {
                return true;
            }
            if (!this.vDE) {
                this.EM = 1.0f;
            }
            Eq eq2 = this.Da;
            if (eq2 != null) {
                return eq2.Is(this.EM);
            }
            return false;
        }
        this.vDE = false;
        return false;
    }

    public long Eq() {
        return this.bTR.Eq();
    }

    public void Is(int i) {
        Eq eq = this.Da;
        if (eq != null) {
            if (i != 1) {
                if (i == 2) {
                    eq.Da();
                    this.rJU.EM();
                    return;
                } else if (i == 3) {
                    eq.VH();
                    this.rJU.Eq();
                    return;
                } else if (i == 4) {
                    eq.nO();
                    return;
                } else if (i != 5) {
                    return;
                }
            }
            if (!eq.eV() && !this.Da.rJU()) {
                this.Da.Is(getVideoFrameLayout(), this.eV, this.eAq);
            }
        }
    }

    public void Eq(JSONObject jSONObject) {
        feP fep = this.eAq;
        int i = 0;
        boolean z = fep != null && fep.mKm() == 0;
        feP fep2 = this.eAq;
        if (fep2 != null) {
            i = fep2.aqf();
        }
        com.bytedance.sdk.openadsdk.component.bTR.Is.Is(jSONObject, i, z);
    }

    public void Is(View view, int i, com.bytedance.sdk.component.adexpress.Eq eq) {
        if (i == -1 || eq == null || i != 3) {
            super.Is(view, i, eq);
        } else {
            rJU();
        }
    }

    public void Is(vZ.Is is) {
        is.eV(com.bytedance.sdk.openadsdk.component.bTR.Is.Is());
    }
}
