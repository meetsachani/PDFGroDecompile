package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.Da;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.component.reward.Is;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.Da.VH;
import com.bytedance.sdk.openadsdk.core.Da.sWS;
import com.bytedance.sdk.openadsdk.core.eAq.EM.vDE;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class rJU {
    /* access modifiers changed from: private */
    public final Is Is;

    public rJU(Is is) {
        this.Is = is;
    }

    public void Is(float[] fArr, vDE vde, com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde2) {
        FrameLayout.LayoutParams layoutParams;
        Da da;
        nO nOVar;
        final vDE vde3 = vde;
        final com.bytedance.sdk.openadsdk.component.reward.vDE.vDE vde4 = vde2;
        Arrays.toString(fArr);
        AdSlot build = new AdSlot.Builder().setCodeId(String.valueOf(this.Is.vDE.aqf())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build();
        Is is = this.Is;
        is.SSI.Is(build, is.sp.sWS);
        Is is2 = this.Is;
        vZ vZVar = is2.jT;
        if (!(vZVar == null || (nOVar = is2.SSI) == null)) {
            vZVar.Is((EM) nOVar.Is());
        }
        this.Is.SSI.Is((sWS) new sWS() {
            public long EM() {
                return rJU.this.Is.iEF.Is();
            }

            public long Eq() {
                return rJU.this.Is.iEF.vZ();
            }

            public void Is(boolean z, String str) {
                if (rJU.this.Is.sO != z) {
                    rJU.this.Is.jT.Is(str);
                }
            }

            public int eV() {
                if (rJU.this.Is.SSI.Eq()) {
                    return 4;
                }
                if (rJU.this.Is.SSI.EM()) {
                    return 5;
                }
                if (rJU.this.Is.iEF.nO()) {
                    return 1;
                }
                if (rJU.this.Is.iEF.rJU()) {
                    return 2;
                }
                rJU.this.Is.iEF.VH();
                return 3;
            }

            public void rJU() {
                rJU.this.Is.vW.Is(vde4);
            }

            public boolean vDE(JSONObject jSONObject) {
                return Is.Is(rJU.this.Is);
            }

            public void vDE() {
                if (rJU.this.Is.sp != null && rJU.this.Is.sp.nO() != null) {
                    rJU.this.Is.sp.nO().performClick();
                }
            }

            public void Is() {
                rJU.this.Is.jT.EM();
            }

            public void Is(String str, JSONObject jSONObject) {
                if (rJU.this.Is != null && rJU.this.Is.Ki != null) {
                    rJU.this.Is.Ki.Is(str, jSONObject);
                }
            }

            public void vDE(int i) {
                rJU.this.Is.qeX = i;
            }

            public boolean Is(JSONObject jSONObject) {
                if (rJU.this.Is == null || rJU.this.Is.iEF == null) {
                    return false;
                }
                return rJU.this.Is.iEF.Is(jSONObject);
            }

            public void Is(int i) {
                if (i != 1) {
                    if (i == 2) {
                        rJU.this.Is.iEF.JB();
                        return;
                    } else if (i == 3) {
                        rJU.this.Is.iEF.Is(vde3);
                        return;
                    } else if (i == 4) {
                        rJU.this.Is.iEF.ID();
                        return;
                    } else if (i != 5) {
                        return;
                    }
                }
                if (!rJU.this.Is.iEF.rJU() && !rJU.this.Is.iEF.VH()) {
                    vde3.Is(0, false);
                }
            }

            public void Is(int i, String str) {
                rJU.this.Is.iEF.Is(i, str);
            }

            public void Is(int i, Bm bm) {
                rJU.this.Is.sp.Is(i, bm);
            }
        });
        this.Is.SSI.Is((PAGExpressAdWrapperListener) new PAGExpressAdWrapperListener() {
            public void onAdClicked() {
                if (rJU.this.Is != null && rJU.this.Is.vDE != null && rJU.this.Is.vDE.jEv()) {
                    vde3.e_();
                }
            }

            public void onAdDismissed() {
            }

            public void onAdShow(View view, int i) {
            }

            public void onRenderFail(View view, String str, int i) {
                if (!rJU.this.Is.vDE.aQC()) {
                    rJU.this.Is.Tf.Is(true);
                    rJU.this.Is.Tf.eV();
                }
                rJU.this.Is.SSI.eV().post(new Runnable() {
                    public void run() {
                        vde4.Is(false, false, false, 90);
                    }
                });
                rJU.this.Is.sp.vZ();
            }

            public void onRenderSuccess(View view, float f, float f2) {
                ID id;
                if (!SSI.uQ(rJU.this.Is.vDE)) {
                    if (!rJU.this.Is.vDE.aQC()) {
                        if (rJU.this.Is.SSI.VH()) {
                            vde4.Is(true);
                            rJU.this.Is.iEF.EM(false);
                        } else {
                            rJU.this.Is.iEF.EM(true);
                        }
                        rJU.this.Is.sp.Is(8);
                        rJU.this.Is.Tf.Is(true);
                        rJU.this.Is.Tf.eV();
                        if (rJU.this.Is.SSI.VH()) {
                            rJU.this.Is.SSI.vDE().setBackgroundColor(-16777216);
                            vde4.Is(rJU.this.Is.sp.rJU());
                        } else if (rJU.this.Is.vDE.Zs() != null && vde4.Is()) {
                            rJU.this.Is.Dr = true;
                        }
                    }
                    vde4.SSI();
                    if (ID.Eq(rJU.this.Is.vDE) && (id = rJU.this.Is.sp.sWS) != null) {
                        id.Eq();
                    }
                    if (vde4 instanceof com.bytedance.sdk.openadsdk.component.reward.vDE.rJU) {
                        com.bytedance.sdk.openadsdk.component.reward.vDE.rJU.Is(rJU.this.Is.vDE, rJU.this.Is.SSI.VH(), rJU.this.Is.eV);
                        if (!rJU.this.Is.SSI.VH()) {
                            rJU.this.Is.Ki.VH();
                        }
                    }
                    rJU.this.Is.sp.vZ();
                }
            }
        });
        Is is3 = this.Is;
        Activity activity = is3.Vf;
        feP fep = is3.vDE;
        String str = is3.eV;
        AnonymousClass3 r0 = new VH(activity, fep, str, sp.Is(str)) {
            public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
                super.Is(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        r0.Is((vDE.Is) new vDE.Is() {
            public void Is(View view, int i) {
                vde3.e_();
            }
        });
        HashMap hashMap = new HashMap();
        if (SSI.uQ(this.Is.vDE)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 1);
        }
        Is is4 = this.Is;
        if (is4.AE && (da = is4.Pal) != null) {
            int i = da.eAq + 1;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i);
                hashMap.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
        }
        r0.Is((Map<String, Object>) hashMap);
        Is is5 = this.Is;
        Activity activity2 = is5.Vf;
        feP fep2 = is5.vDE;
        String str2 = is5.eV;
        AnonymousClass5 r02 = new com.bytedance.sdk.openadsdk.core.Da.Da(activity2, fep2, str2, sp.Is(str2)) {
            public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(rJU.this.Is.iEF.eAq()));
                if (rJU.this.Is.Pal != null) {
                    rJU.this.Is.Pal.Is((Map<String, Object>) hashMap, f, f2);
                }
                Is((Map<String, Object>) hashMap);
                super.Is(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        r02.Is((vDE.Is) new vDE.Is() {
            public void Is(View view, int i) {
                vde3.e_();
            }
        });
        HashMap hashMap2 = new HashMap();
        if (SSI.uQ(this.Is.vDE)) {
            hashMap2.put("click_scence", 3);
        } else {
            hashMap2.put("click_scence", 1);
        }
        r02.Is((Map<String, Object>) hashMap2);
        this.Is.SSI.Is((VH) r0, (com.bytedance.sdk.openadsdk.core.Da.Da) r02);
        if (this.Is.vDE.aQC()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else if (com.bytedance.sdk.openadsdk.core.nO.EM.Is(this.Is.vDE.mKm())) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else if (ID.Eq(this.Is.vDE)) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-2, -2);
        }
        layoutParams.gravity = 17;
        this.Is.sp.rJU().addView(this.Is.SSI.Is(), layoutParams);
        if (!this.Is.SSI.VH()) {
            vde4.Is(false);
        }
        this.Is.SSI.vZ();
    }
}
