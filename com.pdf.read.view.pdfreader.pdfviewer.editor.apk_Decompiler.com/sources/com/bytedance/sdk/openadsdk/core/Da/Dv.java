package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.EM;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Is.vDE.Eq;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.rJU.vDE;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.eAq.bTR;
import com.bytedance.sdk.openadsdk.multipro.vDE.Is;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import oOOO0O0O.o0O0OOO.C3790HISPj7KHQ7;
import oOOO0O0O.o0O0OOO.C3792Wja3o2vx62;

public class Dv extends ySz implements C3790HISPj7KHQ7, C3792Wja3o2vx62 {
    int Da = -1;
    boolean EM = true;
    boolean Eq = false;
    /* access modifiers changed from: private */
    public YWK Is;
    private long JB;
    private long Tf;
    private boolean Zgl;
    boolean bTR = true;
    /* access modifiers changed from: private */
    public Is by;
    int eV;
    private Eq jT;
    boolean rJU = true;
    private rJU sp;
    int vDE = 1;

    public Dv(@NonNull Context context, feP fep, AdSlot adSlot, String str, boolean z) {
        super(context, fep, adSlot, str, false, true);
        this.Zgl = z;
        Bm();
    }

    private void DaZ() {
        try {
            this.by = new Is();
            YWK ywk = new YWK(this.VH, this.eAq, this.nO, this.hi, this.Zgl);
            this.Is = ywk;
            ywk.setShouldCheckNetChange(false);
            this.Is.setControllerStatusCallBack(new rJU.vDE() {
                public void Is(boolean z, long j, long j2, long j3, boolean z2) {
                    Dv.this.by.Is = z;
                    Dv.this.by.eV = j;
                    Dv.this.by.rJU = j2;
                    Dv.this.by.bTR = j3;
                    Dv.this.by.EM = z2;
                }
            });
            this.Is.setVideoAdLoadListener(this);
            this.Is.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.nO)) {
                this.Is.setIsAutoPlay(this.Eq ? this.PLq.isAutoPlay() : this.EM);
            } else if ("open_ad".equals(this.nO)) {
                this.Is.setIsAutoPlay(true);
            } else {
                this.Is.setIsAutoPlay(this.EM);
            }
            if ("open_ad".equals(this.nO)) {
                this.Is.Is(true, "initVideo");
            } else {
                boolean vDE2 = uQ.EM().vDE(String.valueOf(this.eV));
                this.Xfp = vDE2;
                this.Is.Is(vDE2, "initVideo");
            }
            this.Is.EM();
        } catch (Exception unused) {
            this.Is = null;
        }
    }

    /* access modifiers changed from: private */
    public void Eq(@NonNull Bm bm) {
        if (Is(bm, false)) {
            this.vZ.removeAllViews();
            if (this.Is != null) {
                int i = this.Da;
                if ((i == 7 || i == 10) && (bm instanceof vDE)) {
                    FrameLayout YWK = ((vDE) bm).YWK();
                    if (YWK != null) {
                        YWK.removeAllViews();
                        if (this.Da == 10) {
                            this.Is.setClickable(false);
                        }
                        YWK.addView(this.Is, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else if (bm.Is() == null) {
                    this.vZ.addView(this.Is);
                } else if (this.bTR) {
                    bm.Is().setTag(com.bytedance.sdk.component.adexpress.dynamic.Is.rJU, 1);
                    ((FrameLayout) bm.Is()).removeAllViews();
                    ((FrameLayout) bm.Is()).addView(this.Is, new FrameLayout.LayoutParams(-1, -1));
                    this.bTR = false;
                }
                this.Is.Is(0, true, false);
                EM(this.eV);
                if (!ID.EM(this.VH) && !this.EM && this.rJU) {
                    this.Is.eV();
                }
                if (!TextUtils.equals("embeded_ad", this.nO)) {
                    setShowAdInteractionView(false);
                }
            }
        }
    }

    private void setShowAdInteractionView(boolean z) {
        YWK ywk = this.Is;
        if (ywk != null) {
            ywk.setShowAdInteractionView(z);
        }
    }

    public void Bm() {
        this.vZ = new FrameLayout(this.VH);
        feP fep = this.eAq;
        int aqf = fep != null ? fep.aqf() : 0;
        this.eV = aqf;
        EM(aqf);
        DaZ();
        addView(this.vZ, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() != null) {
            getWebView().setBackgroundColor(0);
        }
        setVideoFrameChangeListener(new bTR() {
            public void Is(final Bm bm) {
                jT.Is((Runnable) new Runnable() {
                    public void run() {
                        boolean unused = Dv.this.Is(bm, true);
                    }
                });
            }
        });
    }

    public void EM(int i) {
        int vDE2 = uQ.EM().vDE(i);
        if (3 == vDE2) {
            this.Eq = false;
            this.EM = false;
        } else if (4 == vDE2) {
            this.Eq = true;
        } else {
            int Eq2 = ID.Eq(uQ.Is());
            if (1 == vDE2) {
                this.Eq = false;
                this.EM = sp.EM(Eq2);
            } else if (2 == vDE2) {
                if (sp.eV(Eq2) || sp.EM(Eq2) || sp.rJU(Eq2)) {
                    this.Eq = false;
                    this.EM = true;
                }
            } else if (5 == vDE2 && (sp.EM(Eq2) || sp.rJU(Eq2))) {
                this.Eq = false;
                this.EM = true;
            }
        }
        if (!this.EM) {
            this.vDE = 3;
        }
    }

    public void Is() {
    }

    public void YWK() {
        rJU rju = this.sp;
        if (rju != null) {
            rju.sWS();
            return;
        }
        YWK ywk = this.Is;
        if (ywk != null) {
            ywk.sWS();
        }
    }

    public int eV() {
        YWK ywk;
        if (this.vDE == 3 && (ywk = this.Is) != null) {
            ywk.EM();
        }
        YWK ywk2 = this.Is;
        if (ywk2 != null && ywk2.getNativeVideoController().Bm()) {
            this.vDE = 1;
        }
        bTR(this.vDE);
        return this.vDE;
    }

    public void g_() {
        this.rJU = false;
        this.vDE = 2;
        Eq eq = this.jT;
        if (eq != null) {
            eq.Is((PAGNativeAd) null);
        }
    }

    public YWK getExpressVideoView() {
        return this.Is;
    }

    public Eq getVideoAdListener() {
        return this.jT;
    }

    @Nullable
    public com.bytedance.sdk.openadsdk.core.eAq.vDE.Eq getVideoController() {
        YWK ywk = this.Is;
        if (ywk != null) {
            return ywk.getNativeVideoController();
        }
        return null;
    }

    public Is getVideoModel() {
        return this.by;
    }

    public void h_() {
        this.rJU = false;
        this.Bm = true;
        this.vDE = 3;
        Eq eq = this.jT;
        if (eq != null) {
            eq.vDE((PAGNativeAd) null);
        }
    }

    public void i_() {
        this.rJU = false;
        this.Bm = false;
        this.vDE = 2;
    }

    public void j_() {
        this.rJU = false;
        this.vDE = 5;
        com.bytedance.sdk.component.adexpress.vDE.vDE vde = this.aW;
        if (!(vde == null || vde.vDE() == null)) {
            this.aW.vDE().onvideoComplate();
        }
        Eq eq = this.jT;
        if (eq != null) {
            eq.Eq((PAGNativeAd) null);
        }
        EM<? extends View> em = this.vW;
        if (em instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) {
            ((com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) em).onvideoComplate();
        }
    }

    public void rJU() {
    }

    public void sWS() {
        rJU rju = this.sp;
        if (rju != null) {
            rju.vZ();
            return;
        }
        YWK ywk = this.Is;
        if (ywk != null) {
            ywk.vZ();
        }
    }

    public void setBackupVideoView(rJU rju) {
        this.sp = rju;
    }

    public void setVideoAdListener(Eq eq) {
        this.jT = eq;
    }

    public void uQ() {
        com.bytedance.sdk.openadsdk.core.eAq.vDE.Eq videoController = getVideoController();
        if (videoController instanceof com.bytedance.sdk.openadsdk.core.eAq.vDE.Eq) {
            videoController.Is(3, true);
        }
    }

    public void vDE() {
    }

    public boolean vZ() {
        return this.Zgl;
    }

    private void vDE(final Bm bm) {
        if (bm != null) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    Dv.this.Eq(bm);
                }
            });
        }
    }

    private void vDE(long j, long j2) {
        int abs = (int) Math.abs(((long) this.Dv) - j);
        int i = this.Dv;
        if (i >= 0 && abs <= 500 && ((long) i) <= j2 && abs < 500 && !this.feP.contains(this.ySz)) {
            if (((long) this.Dv) > j) {
                postDelayed(new Runnable() {
                    public void run() {
                        Dv.this.Is.setCanInterruptVideoPlay(true);
                        Dv.this.Is.performClick();
                        Dv dv = Dv.this;
                        dv.vDE(dv.Dv, dv.ySz);
                    }
                }, (long) abs);
            } else {
                this.Is.setCanInterruptVideoPlay(true);
                this.Is.performClick();
                vDE(this.Dv, this.ySz);
            }
            this.feP.add(this.ySz);
        }
    }

    public void Is(EM<? extends View> em, Bm bm) {
        this.vW = em;
        this.Da = em.Eq();
        EM<? extends View> em2 = this.vW;
        if ((em2 instanceof Xfp) && ((Xfp) em2).YWK() != null) {
            ((Xfp) this.vW).YWK().Is((sWS) this);
        }
        if (bm != null && bm.Eq()) {
            vDE(bm);
        }
        super.Is(em, bm);
    }

    /* access modifiers changed from: private */
    public boolean Is(Bm bm, boolean z) {
        int i;
        double rJU2 = bm.rJU();
        double bTR2 = bm.bTR();
        double Da2 = bm.Da();
        double VH = bm.VH();
        if ((Da2 == 0.0d || VH == 0.0d) && (i = this.Da) != 7 && i != 10 && i != 9) {
            return false;
        }
        int vDE2 = Ayh.vDE(this.VH, (float) rJU2);
        int vDE3 = Ayh.vDE(this.VH, (float) bTR2);
        int vDE4 = Ayh.vDE(this.VH, (float) Da2);
        int vDE5 = Ayh.vDE(this.VH, (float) VH);
        float min = Math.min(Math.min((float) Ayh.vDE(this.VH, bm.eAq()), (float) Ayh.vDE(this.VH, bm.vZ())), Math.min((float) Ayh.vDE(this.VH, bm.Bm()), (float) Ayh.vDE(this.VH, bm.sWS())));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.vZ.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(vDE4, vDE5);
        }
        layoutParams.width = vDE4;
        layoutParams.height = vDE5;
        layoutParams.topMargin = vDE3;
        layoutParams.leftMargin = vDE2;
        layoutParams.setMarginStart(vDE2);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        this.vZ.setLayoutParams(layoutParams);
        Ayh.vDE((View) this.vZ, min);
        YWK ywk = this.Is;
        if (ywk == null || !z) {
            return true;
        }
        ywk.Is(vDE4, vDE5);
        return true;
    }

    public long EM() {
        return this.Tf;
    }

    public long Eq() {
        return this.Tf;
    }

    public void Is(boolean z, String str) {
        YWK ywk;
        if (!this.eAq.ly() && (ywk = this.Is) != null) {
            ywk.Is(z, str);
            setSoundMute(z);
        }
    }

    public void Is(int i) {
        YWK ywk = this.Is;
        if (ywk != null) {
            if (i == 1) {
                ywk.Is(0, true, false);
            } else if (i == 2 || i == 3) {
                ywk.setCanInterruptVideoPlay(true);
                this.Is.performClick();
            } else if (i == 4) {
                ywk.getNativeVideoController().eV();
            } else if (i == 5) {
                ywk.Is(0, true, false);
            }
        }
    }

    public void Is(View view, int i, com.bytedance.sdk.component.adexpress.Eq eq) {
        if (i != -1 && eq != null) {
            if (i == 11) {
                try {
                    YWK ywk = this.Is;
                    if (ywk != null) {
                        ywk.setCanInterruptVideoPlay(true);
                        this.Is.performClick();
                        if (this.Bm) {
                            this.Is.findViewById(YWK.Kc).setVisibility(0);
                        }
                    }
                } catch (Exception unused) {
                }
            } else {
                super.Is(view, i, eq);
            }
        }
    }

    public void Is(long j, long j2) {
        this.rJU = false;
        int i = this.vDE;
        if (!(i == 5 || i == 3 || j <= this.Tf)) {
            this.vDE = 2;
        }
        this.Tf = j;
        this.JB = j2;
        com.bytedance.sdk.component.adexpress.vDE.vDE vde = this.aW;
        if (!(vde == null || vde.vDE() == null)) {
            this.aW.vDE().setTimeUpdate(((int) (j2 - j)) / 1000);
        }
        EM<? extends View> em = this.vW;
        if (em instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) {
            ((com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) em).setTimeUpdate(((int) (j2 - j)) / 1000);
            ((com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) this.vW).Is(j, j2);
        }
        vDE(j, j2);
    }

    public void Is(int i, int i2) {
        this.Tf = this.JB;
        this.vDE = 4;
        Eq eq = this.jT;
        if (eq != null) {
            eq.Is(i, i2);
        }
    }

    public void Is(int i, String str) {
        this.Dv = i;
        this.ySz = str;
    }
}
