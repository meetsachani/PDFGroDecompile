package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vDE.Eq;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.Da.Is;
import com.bytedance.sdk.openadsdk.component.VH.bTR;
import com.bytedance.sdk.openadsdk.core.Da.Da;
import com.bytedance.sdk.openadsdk.core.Da.VH;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.ironsource.d9;
import org.json.JSONObject;

public class vDE extends Eq {
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.component.VH.vDE Bm;
    /* access modifiers changed from: private */
    public bTR YWK;
    /* access modifiers changed from: private */
    public boolean sWS;
    private final com.bytedance.sdk.openadsdk.component.rJU.vDE vZ;

    public vDE(Activity activity, feP fep, FrameLayout frameLayout, Is is, int i, boolean z, Is is2, com.bytedance.sdk.openadsdk.component.rJU.vDE vde) {
        super(activity, fep, frameLayout, is, i, z, is2);
        this.vZ = vde;
    }

    public void eV() {
        com.bytedance.sdk.openadsdk.component.VH.vDE vde = this.Bm;
        if (vde != null) {
            vde.ID();
        }
    }

    public int EM() {
        return this.Bm.getDynamicShowType();
    }

    public void Eq() {
        super.Eq();
        com.bytedance.sdk.openadsdk.component.VH.vDE vde = this.Bm;
        if (vde != null) {
            vde.eAq();
        }
    }

    public void vDE() {
        this.Bm.Dv();
    }

    public void Is(ViewGroup viewGroup) {
        Pair<Float, Float> Is = com.bytedance.sdk.openadsdk.core.Da.Is.Is.Is(this.Is.getWindow(), this.bTR);
        com.bytedance.sdk.openadsdk.component.VH.vDE vde = new com.bytedance.sdk.openadsdk.component.VH.vDE(this.Is, this.vDE, new AdSlot.Builder().setCodeId(String.valueOf(this.vDE.aqf())).setExpressViewAcceptedSize(((Float) Is.first).floatValue(), ((Float) Is.second).floatValue()).build(), "open_ad", this.eV, this.vZ, this.eAq);
        this.Bm = vde;
        vde.setTopListener(this.eV);
        this.Bm.setExpressVideoListenerProxy(this.eV);
        this.Bm.setExpressInteractionListener(new PAGExpressAdWrapperListener() {
            public void onAdClicked() {
            }

            public void onAdDismissed() {
            }

            public void onAdShow(View view, int i) {
            }

            public void onRenderFail(View view, String str, int i) {
                vDE.this.eV.EM();
            }

            public void onRenderSuccess(View view, float f, float f2) {
                if (vDE.this.Bm.feP()) {
                    boolean unused = vDE.this.sWS = true;
                    if (vDE.this.YWK != null) {
                        vDE vde = vDE.this;
                        if (vde.EM == vde.YWK.getParent()) {
                            vDE vde2 = vDE.this;
                            vde2.EM.removeView(vde2.YWK);
                        }
                    }
                    vDE vde3 = vDE.this;
                    vDE.super.Is((ViewGroup) vde3.EM);
                    vDE.super.Is();
                    vDE.super.vDE();
                } else if (vDE.this.vDE.Xfp()) {
                    vDE.this.eV.Eq();
                } else {
                    vDE vde4 = vDE.this;
                    if (!vde4.Eq) {
                        vde4.eV.Eq();
                    } else if (vde4.Is(vde4.Bm.getVideoFrameLayout())) {
                        vDE.this.Bm.setVideoManager(vDE.this.bTR());
                        vDE.this.eV.Eq();
                    } else {
                        vDE.this.eV.EM();
                    }
                }
            }
        });
        this.vDE.Bm(1);
        this.EM.addView(this.Bm, new FrameLayout.LayoutParams(-1, -1));
        bTR btr = new bTR(this.Is);
        this.YWK = btr;
        this.EM.addView(btr);
        this.VH = this.YWK.getTopDislike();
        this.nO = this.YWK.getTopSkip();
        this.PLq = this.YWK.getTopCountDown();
    }

    public void Is() {
        VH Is = com.bytedance.sdk.openadsdk.component.Is.vDE.Is(this.vDE, this.Is, this.eAq, this.Bm);
        Is.Is((vDE.Is) new vDE.Is() {
            public void Is(View view, int i) {
                vDE.this.eV.eV();
            }
        });
        this.Bm.setClickListener(Is);
        Da vDE = com.bytedance.sdk.openadsdk.component.Is.vDE.vDE(this.vDE, this.Is, this.eAq, this.Bm);
        this.Bm.setClickCreativeListener(vDE);
        vDE.Is((vDE.Is) new vDE.Is() {
            public void Is(View view, int i) {
                vDE.this.eV.eV();
            }
        });
        super.rJU();
        this.Bm.setBackupListener(new Eq() {
            public boolean Is(ViewGroup viewGroup, int i) {
                StringBuilder sb = new StringBuilder("isUseBackup() called with: view = [");
                sb.append(viewGroup);
                sb.append("], errCode = [");
                sb.append(i);
                sb.append(d9.i.e);
                try {
                    ((ySz) viewGroup).ySz();
                    new com.bytedance.sdk.openadsdk.component.VH.Is(vDE.this.Is).Is(vDE.this.Bm);
                    return true;
                } catch (Exception e) {
                    Log.e("AppOpenAdExpressManager", "", e);
                    return false;
                }
            }
        });
    }

    public void Is(int i, boolean z) {
        super.Is(i, z);
    }

    public JSONObject Is(JSONObject jSONObject) {
        return this.Bm.Is(jSONObject, this.vDE);
    }

    public void Is(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.VH.vDE vde = this.Bm;
        if (vde != null) {
            vde.Is(j, j2);
        }
    }
}
