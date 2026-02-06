package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.Eq;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.activity.Da;
import com.bytedance.sdk.openadsdk.core.Da.Xfp;
import com.bytedance.sdk.openadsdk.core.Da.sWS;
import com.bytedance.sdk.openadsdk.core.Da.uQ;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.rJU.vDE;
import com.bytedance.sdk.openadsdk.eAq.bTR;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.ySz.Is.Is;
import java.util.Objects;
import org.json.JSONObject;

public class EM extends ySz {
    public static float Is = 100.0f;
    public int EM = 1;
    uQ Eq;
    private Is bTR;
    /* access modifiers changed from: private */
    public final com.bytedance.sdk.openadsdk.component.reward.Is.Is eV;
    private float rJU = -1.0f;
    sWS vDE;

    public EM(com.bytedance.sdk.openadsdk.component.reward.Is.Is is, AdSlot adSlot, String str) {
        super(is.Vf, is.vDE, adSlot, str, is.sO, !is.AE);
        this.eV = is;
        setVideoBusiness(is.Ki);
    }

    /* access modifiers changed from: private */
    public void EM(Bm bm) {
        if (bm != null) {
            double rJU2 = bm.rJU();
            double bTR2 = bm.bTR();
            double Da = bm.Da();
            double VH = bm.VH();
            int vDE2 = Ayh.vDE(this.VH, (float) rJU2);
            int vDE3 = Ayh.vDE(this.VH, (float) bTR2);
            int vDE4 = Ayh.vDE(this.VH, (float) Da);
            int vDE5 = Ayh.vDE(this.VH, (float) VH);
            if ((VH == 0.0d || Da == 0.0d) && this.vW.Eq() != 7 && this.vW.Eq() != 10) {
                return;
            }
            if ((this.vW.Eq() == 7 || this.vW.Eq() == 10) && (bm instanceof vDE)) {
                FrameLayout YWK = ((vDE) bm).YWK();
                if (YWK != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    YWK.addView(this.vZ, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.vZ.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(vDE4, vDE5);
            }
            layoutParams2.width = vDE4;
            layoutParams2.height = vDE5;
            layoutParams2.topMargin = vDE3;
            layoutParams2.leftMargin = vDE2;
            layoutParams2.setMarginStart(vDE2);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.vZ.setLayoutParams(layoutParams2);
        }
    }

    private void Eq(Bm bm) {
        FrameLayout uQ;
        boolean z;
        boolean z2;
        try {
            if ((bm instanceof vDE) && (uQ = ((vDE) bm).uQ()) != null) {
                Da da = this.eV.Pal;
                boolean z3 = true;
                if (da == null || da.Vf() == null) {
                    z2 = true;
                    z = false;
                } else {
                    Da Da = this.eV.Pal.Vf().Da();
                    Da da2 = this.eV.Pal;
                    z = Da == da2;
                    if (!da2.Vf().ID()) {
                        if (z) {
                            z3 = false;
                        }
                    }
                    z2 = z3;
                }
                Is is = new Is(this.VH, this.eAq, this.eV.SFV, z2, uQ);
                this.bTR = is;
                is.Is(this.eV.Ki);
                this.bTR.Is(false, (rJU) null);
                this.bTR.Is();
                com.bytedance.sdk.component.utils.ySz.Is("TTAD.FRExpressView", "initPlayable success mute = " + this.eV.sO + ",isCurrentScene->" + z + ",isMute = " + z2);
            }
        } catch (Throwable unused) {
        }
    }

    private void vZ() {
        setBackupListener(new Eq() {
            public boolean Is(ViewGroup viewGroup, int i) {
                try {
                    ((ySz) viewGroup).ySz();
                    EM.this.Eq = new uQ(viewGroup.getContext());
                    EM em = EM.this;
                    em.Eq.Is(em.eAq, (ySz) viewGroup, (ViewGroup) EM.this.eV.Ayh);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    public boolean Da() {
        Da da = this.eV.Pal;
        if (da == null || !da.Vf().HO()) {
            return true;
        }
        return this.eV.vNj;
    }

    public void PLq() {
        super.PLq();
        if (this.bTR != null) {
            Da da = this.eV.Pal;
            if (!(da == null || da.Vf() == null)) {
                this.bTR.Is(true);
            }
            this.bTR.Eq();
        }
    }

    public boolean VH() {
        Da da = this.eV.Pal;
        return da == null || !da.Vf().HO();
    }

    public void bTR() {
        this.sWS = true;
        this.vZ = new FrameLayout(this.VH);
        if (!com.bytedance.sdk.openadsdk.core.nO.EM.Is(this.eAq) && !com.bytedance.sdk.openadsdk.core.nO.EM.vDE(this.eAq)) {
            addView(this.vZ, new FrameLayout.LayoutParams(-1, -1));
        }
        super.bTR();
        com.bytedance.sdk.component.VH.rJU webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        vZ();
        setVideoFrameChangeListener(new bTR() {
            public void Is(Bm bm) {
                EM.this.vDE(bm);
            }
        });
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0017, code lost:
        if (r1 != 1) goto L_0x0032;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r0 = r4.eV
            com.bytedance.sdk.openadsdk.component.reward.view.eAq r0 = r0.sp
            if (r0 == 0) goto L_0x0032
            com.bytedance.sdk.openadsdk.core.model.ID r0 = r0.sWS
            if (r0 == 0) goto L_0x0032
            boolean r1 = r0.VH()
            if (r1 == 0) goto L_0x0032
            int r1 = r5.getAction()
            if (r1 == 0) goto L_0x001a
            r2 = 1
            if (r1 == r2) goto L_0x0020
            goto L_0x0032
        L_0x001a:
            float r1 = r5.getY()
            r4.rJU = r1
        L_0x0020:
            float r1 = r5.getY()
            float r2 = r4.rJU
            android.content.Context r3 = r4.VH
            boolean r1 = com.bytedance.sdk.openadsdk.utils.Ayh.Is((float) r2, (float) r1, (android.content.Context) r3)
            if (r1 == 0) goto L_0x0032
            r1 = 5
            r0.Is((int) r1)
        L_0x0032:
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.view.EM.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void eAq() {
        try {
            Is is = this.bTR;
            if (is != null) {
                is.EM();
            }
        } catch (Throwable unused) {
        }
        super.eAq();
    }

    public int eV() {
        sWS sws = this.vDE;
        if (sws == null) {
            return 0;
        }
        int eV2 = sws.eV();
        bTR(eV2);
        return eV2;
    }

    public View getBackupContainerBackgroundView() {
        if (feP()) {
            return this.Eq.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        return feP() ? this.Eq.getVideoContainer() : this.vZ;
    }

    public void nO() {
        super.nO();
        if (this.bTR != null) {
            Da da = this.eV.Pal;
            if (!(da == null || da.Vf() == null)) {
                this.bTR.Is(this.eV.Pal.Vf().ID());
            }
            this.bTR.vDE();
        }
    }

    public void rJU() {
        sWS sws = this.vDE;
        if (sws != null) {
            sws.rJU();
        }
    }

    public void setExpressVideoListenerProxy(sWS sws) {
        this.vDE = sws;
    }

    public void setSoundMute(boolean z) {
        super.setSoundMute(z);
        Is is = this.bTR;
        if (is != null) {
            is.Is(z);
        }
    }

    public void vDE(final Bm bm) {
        if (bm != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    EM.this.EM(bm);
                }
            });
        }
    }

    public void Is(com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em, Bm bm) {
        this.vW = em;
        feP fep = this.eAq;
        if (fep == null || !fep.aQC()) {
            if (em instanceof Xfp) {
                Xfp xfp = (Xfp) em;
                if (xfp.YWK() != null) {
                    xfp.YWK().Is((sWS) this);
                }
            }
            if (bm != null && bm.Eq()) {
                vDE(bm);
                int Eq2 = em.Eq();
                this.EM = Eq2;
                if (Eq2 == 10 && SSI.Eq(this.eAq)) {
                    Eq(bm);
                }
            }
            super.Is(em, bm);
            return;
        }
        super.Is(em, bm);
    }

    public boolean vDE(JSONObject jSONObject) {
        return com.bytedance.sdk.openadsdk.component.reward.Is.Is(this.eV);
    }

    public void vDE() {
        sWS sws = this.vDE;
        if (sws != null) {
            sws.vDE();
        }
    }

    public void vDE(int i) {
        sWS sws = this.vDE;
        if (sws != null) {
            sws.vDE(i);
        }
    }

    public long Eq() {
        sWS sws = this.vDE;
        if (sws != null) {
            return sws.Eq();
        }
        return 0;
    }

    public eV.Is Eq(int i) {
        Da da;
        eV.Is Eq2 = super.Eq(i);
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.eV;
        if (is.AE && (da = is.Pal) != null) {
            Eq2.vDE = da.eAq;
        }
        return Eq2;
    }

    public boolean Is(Bm bm) {
        feP fep = this.eAq;
        if (fep == null || !fep.lP() || !bm.Eq() || bm.vDE() != 1) {
            return super.Is(bm);
        }
        return false;
    }

    public void Is(String str, JSONObject jSONObject) {
        super.Is(str, jSONObject);
        sWS sws = this.vDE;
        if (sws != null) {
            sws.Is(str, jSONObject);
        }
    }

    public void Is(boolean z, String str) {
        sWS sws = this.vDE;
        if (sws != null) {
            sws.Is(z, str);
        }
        setSoundMute(z);
    }

    public boolean Is(JSONObject jSONObject) {
        Objects.toString(jSONObject);
        sWS sws = this.vDE;
        if (sws != null) {
            return sws.Is(jSONObject);
        }
        return super.Is(jSONObject);
    }

    public long EM() {
        sWS sws = this.vDE;
        if (sws != null) {
            return sws.EM();
        }
        return 0;
    }

    public void Is() {
        sWS sws = this.vDE;
        if (sws != null) {
            sws.Is();
        }
    }

    public void Is(int i) {
        sWS sws = this.vDE;
        if (sws != null) {
            sws.Is(i);
        }
    }

    public void Is(int i, Bm bm) {
        sWS sws = this.vDE;
        if (sws != null) {
            sws.Is(i, bm);
        }
    }

    public void Is(View view, int i, com.bytedance.sdk.component.adexpress.Eq eq) {
        if (i == -1 || eq == null || i != 3) {
            super.Is(view, i, eq);
        } else {
            rJU();
        }
    }

    public void Is(int i, String str) {
        sWS sws = this.vDE;
        if (sws != null) {
            sws.Is(i, str);
        }
    }

    public void Is(long j, long j2) {
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (em instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) {
            ((com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) em).Is(j, j2);
        }
    }
}
