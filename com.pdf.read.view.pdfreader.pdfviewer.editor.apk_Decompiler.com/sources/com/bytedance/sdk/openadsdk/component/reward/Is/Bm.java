package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.Da.Is;
import com.bytedance.sdk.openadsdk.core.nO.EM.vDE;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.atomic.AtomicBoolean;

public class Bm {
    /* access modifiers changed from: private */
    public Eq Bm;
    private volatile long Da;
    /* access modifiers changed from: private */
    public final AtomicBoolean EM = new AtomicBoolean(false);
    private FrameLayout Eq;
    final feP Is;
    /* access modifiers changed from: private */
    public long PLq = 0;
    /* access modifiers changed from: private */
    public String VH;
    /* access modifiers changed from: private */
    public boolean YWK = false;
    /* access modifiers changed from: private */
    public volatile long bTR;
    /* access modifiers changed from: private */
    public long eAq = 0;
    /* access modifiers changed from: private */
    public final AtomicBoolean eV = new AtomicBoolean(false);
    private final AtomicBoolean nO = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public volatile long rJU;
    /* access modifiers changed from: private */
    public String sWS = null;
    private boolean uQ;
    /* access modifiers changed from: private */
    public final Is vDE;
    /* access modifiers changed from: private */
    public Eq vZ;

    public Bm(Is is) {
        this.vDE = is;
        this.Is = is.vDE;
        this.VH = is.eV;
    }

    /* access modifiers changed from: private */
    public void Bm() {
        Is zN;
        feP fep = this.Is;
        if (fep != null && (zN = fep.zN()) != null) {
            vDE vde = new vDE(this.vDE.Vf, this.Is, zN, this.VH, new com.bytedance.sdk.openadsdk.core.nO.bTR.vDE() {
                public void Is() {
                }

                public void vDE(String str) {
                    Bm bm = Bm.this;
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(bm.Is, true, bm.VH, "success", SystemClock.elapsedRealtime() - Bm.this.eAq, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, (String) null);
                }

                public void Is(String str) {
                    long unused = Bm.this.eAq = SystemClock.elapsedRealtime();
                }

                public void Is(int i, String str, String str2) {
                    Bm.this.eV.set(false);
                    Bm bm = Bm.this;
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(bm.Is, true, bm.VH, d9.f.e, SystemClock.elapsedRealtime() - Bm.this.eAq, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i, str);
                }

                public void Is(int i, String str) {
                    Bm.this.eV.set(false);
                }

                public void Is(Eq<View> eq) {
                    Eq unused = Bm.this.Bm = eq;
                    Bm.this.eV.set(true);
                }
            });
            vde.Is((com.bytedance.sdk.openadsdk.core.nO.bTR.Is) new com.bytedance.sdk.openadsdk.core.nO.bTR.Is() {
                public String Is() {
                    return "overlay";
                }

                public void vDE() {
                    boolean unused = Bm.this.YWK = true;
                    Bm.this.vDE.sp.nO().performClick();
                }
            });
            vde.Is();
            vde.Is(this.vDE.sp.nO());
        }
    }

    public void PLq() {
        com.bytedance.sdk.openadsdk.EM.Eq.Is(SystemClock.elapsedRealtime() - this.Da, this.Is, this.VH);
    }

    public boolean eAq() {
        return this.EM.get();
    }

    public void nO() {
        com.bytedance.sdk.openadsdk.EM.Eq.Eq(this.Is, this.VH);
    }

    public boolean vZ() {
        return this.eV.get();
    }

    public void Da() {
        Eq eq = this.Bm;
        if (eq != null) {
            this.Eq.addView(eq.PLq(), new FrameLayout.LayoutParams(this.Bm.jT(), this.Bm.Zgl()));
        }
    }

    public boolean EM() {
        return this.YWK;
    }

    public void VH() {
        if (this.Da > 0 && this.bTR > 0 && !this.nO.getAndSet(true)) {
            com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.bTR - this.Da, this.Is, this.VH, this.sWS);
        }
    }

    public void bTR() {
        nO();
        VH();
        Eq eq = this.vZ;
        if (eq != null) {
            this.Eq.addView(eq.PLq(), new FrameLayout.LayoutParams(this.vZ.jT(), this.vZ.Zgl()));
        }
    }

    public void eV() {
        this.rJU = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.EM.Eq.Is(this.Is, this.VH);
    }

    public void rJU() {
        this.Da = SystemClock.elapsedRealtime();
    }

    public void Eq() {
        Is hi;
        feP fep = this.Is;
        if (fep != null && (hi = fep.hi()) != null) {
            vDE vde = new vDE(this.vDE.Vf, this.Is, hi, this.VH, new com.bytedance.sdk.openadsdk.core.nO.bTR.vDE() {
                public void Is(String str) {
                    long unused = Bm.this.PLq = SystemClock.elapsedRealtime();
                }

                public void vDE(String str) {
                    String unused = Bm.this.sWS = str;
                    Bm bm = Bm.this;
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(bm.Is, false, bm.VH, "success", SystemClock.elapsedRealtime() - Bm.this.PLq, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, 0, (String) null);
                }

                public void Is(int i, String str, String str2) {
                    String unused = Bm.this.sWS = str2;
                    Bm.this.EM.set(false);
                    Bm bm = Bm.this;
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(bm.Is, false, bm.VH, d9.f.e, SystemClock.elapsedRealtime() - Bm.this.PLq, str2, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, i, str);
                }

                public void Is() {
                    Bm.this.eV();
                }

                public void Is(int i, String str) {
                    Bm.this.EM.set(false);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    Bm bm = Bm.this;
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(bm.Is, bm.VH, elapsedRealtime - Bm.this.rJU, i, str, (String) null);
                }

                public void Is(Eq<View> eq) {
                    Eq unused = Bm.this.vZ = eq;
                    Bm.this.EM.set(true);
                    long unused2 = Bm.this.bTR = SystemClock.elapsedRealtime();
                    if (Bm.this.vDE.Tf.SSI()) {
                        View nO = Bm.this.vDE.sp.nO();
                        if (nO instanceof EM) {
                            ((EM) nO).setImageResource(iEF.EM(Bm.this.vDE.oGK, "tt_skip_btn"));
                        }
                    }
                    Bm.this.Bm();
                    Bm.this.VH();
                    Bm bm = Bm.this;
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(bm.Is, bm.VH, Bm.this.bTR - Bm.this.rJU);
                }
            });
            if (this.Is.zN() != null) {
                vde.Is((com.bytedance.sdk.openadsdk.core.nO.bTR.Is) new com.bytedance.sdk.openadsdk.core.nO.bTR.Is() {
                    public String Is() {
                        return "normal";
                    }

                    public void vDE() {
                    }
                });
            }
            vde.Is();
            vde.Is(this.vDE.sp.nO());
        }
    }

    public void vDE() {
        this.Eq = (FrameLayout) this.vDE.Ayh.findViewById(YWK.sWS);
    }

    public void Is() {
        if (!this.uQ) {
            this.uQ = true;
            vDE();
        }
    }

    public void Is(int i) {
        Ayh.Is((View) this.Eq, i);
    }
}
