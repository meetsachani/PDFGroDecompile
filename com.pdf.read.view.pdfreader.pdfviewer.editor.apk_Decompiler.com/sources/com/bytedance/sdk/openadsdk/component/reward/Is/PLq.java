package com.bytedance.sdk.openadsdk.component.reward.Is;

import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.activity.Da;
import com.bytedance.sdk.openadsdk.component.reward.Is.EM;
import com.bytedance.sdk.openadsdk.component.reward.view.eAq;
import com.bytedance.sdk.openadsdk.component.reward.view.nO;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.nO;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import com.bytedance.sdk.openadsdk.core.vDE.eV;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class PLq {
    private final eV Eq;
    /* access modifiers changed from: private */
    public final Is Is;
    private final vDE vDE;

    public PLq(Is is) {
        this.Is = is;
        this.Eq = Is(is, is.vDE);
        this.vDE = new vDE(is.Vf, is.vDE, is.eV, is.EM ? 7 : 5) {
            public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
                try {
                    PLq.this.Is(view, f, f2, f3, f4, sparseArray, this.aW, this.hi, this.zN);
                } catch (Exception e) {
                    ySz.Eq("TTAD.RFReportManager", "onClickReport error :" + e.getMessage());
                }
                com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(PLq.this.Is.vDE, 9);
                PLq.this.Is.iEF.Ki();
            }
        };
    }

    private boolean Da() {
        feP fep = this.Is.vDE;
        return fep != null && fep.rQ() == 1;
    }

    private JSONObject VH() {
        try {
            long HO = this.Is.iEF.HO();
            int iEF = this.Is.iEF.iEF();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, HO);
                jSONObject.put("percent", iEF);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public vDE EM() {
        return this.vDE;
    }

    public eV Eq() {
        this.Eq.Is(this.Is.Vf.findViewById(16908290));
        this.Eq.vDE(this.Is.Ayh.findViewById(520093713));
        if (this.Is.Xfp.Eq() != null) {
            this.Eq.Is(this.Is.Xfp.Eq());
        }
        this.Is.DaZ.Is(this.Eq);
        this.Eq.Is((Is.C0087Is) new Is.C0087Is() {
            public long getVideoProgress() {
                return PLq.this.Is.iEF.eAq();
            }
        });
        eAq eaq = this.Is.sp;
        eV eVVar = this.Eq;
        eaq.Is(eVVar, eVVar, this.vDE);
        this.Is.Zgl.Is(this.Eq);
        return this.Eq;
    }

    public void bTR() {
        JSONObject jSONObject = new JSONObject();
        Is(jSONObject);
        Is is = this.Is;
        com.bytedance.sdk.openadsdk.EM.Eq.eV(is.vDE, is.eV, jSONObject);
    }

    public eV eV() {
        return this.Eq;
    }

    public void rJU() {
        JSONObject jSONObject = new JSONObject();
        if (SSI.uQ(this.Is.vDE)) {
            this.Is.DaZ.Is(jSONObject);
        }
        int i = 1;
        if (this.Is.nO.get()) {
            if (!this.Is.Tf.Eq()) {
                i = this.Is.JB.EM() ? 3 : this.Is.Tf.EM() ? 2 : 0;
            }
            try {
                jSONObject.put("endcard_content", i);
            } catch (JSONException unused) {
            }
        } else {
            jSONObject.put("endCardNotShow", 1);
        }
        Is is = this.Is;
        com.bytedance.sdk.openadsdk.EM.Eq.vDE(is.vDE, is.eV, "click_close", jSONObject);
    }

    public void vDE() {
        boolean z;
        nO nOVar;
        if (!this.Is.vZ.get()) {
            Da da = this.Is.Pal;
            if (da != null && da.Vf().HO()) {
                Is is = this.Is;
                if (!is.vNj && !is.Pal.Dr()) {
                    return;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (!this.Is.vDE.EM() || (nOVar = this.Is.SSI) == null) {
                    z = false;
                } else {
                    jSONObject.put("dynamic_show_type", nOVar.nO());
                    this.Is.SSI.Is(jSONObject);
                    z = true;
                }
                feP fep = this.Is.vDE;
                Is(jSONObject);
                View findViewById = this.Is.Vf.findViewById(16908290);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("width", findViewById.getWidth());
                    jSONObject2.put("height", findViewById.getHeight());
                    jSONObject2.put("alpha", (double) findViewById.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
                if (this.Is.vZ.compareAndSet(false, true)) {
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, this.Is.eV, jSONObject);
                    this.Is.Ki.VH();
                    eV.Is is2 = new eV.Is(z ? this.Is.SSI.nO() : -1);
                    Is(is2);
                    com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(this.Is.Vf.findViewById(16908290), fep, is2);
                    com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(fep);
                }
            } catch (JSONException e) {
                ySz.Is("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", e);
            }
        }
    }

    public void Is() {
        if (!this.Is.vZ.get()) {
            Da da = this.Is.Pal;
            if (da != null && da.Vf().HO()) {
                Is is = this.Is;
                if (!is.vNj && !is.Pal.Dr()) {
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject();
            feP fep = this.Is.vDE;
            Is(jSONObject);
            if (this.Is.vZ.compareAndSet(false, true)) {
                com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, this.Is.eV, jSONObject);
                this.Is.Ki.VH();
                eV.Is is2 = new eV.Is(-1);
                Is(is2);
                com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(this.Is.Vf.findViewById(16908290), fep, is2);
                com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(fep);
            }
        }
    }

    public void Eq(boolean z) {
        Is is = this.Is;
        if (is != null && z && is.vDE.nQz() && !this.Is.vDE.feP()) {
            this.Is.vDE.rJU(true);
            Is is2 = this.Is;
            feP fep = is2.vDE;
            com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, is2.eV, fep.VeN());
        }
    }

    /* access modifiers changed from: private */
    public void Is(JSONObject jSONObject) {
        Da da;
        feP fep = this.Is.vDE;
        if (fep != null && fep.TX()) {
            try {
                jSONObject.put("choose_one_ad_real_show", true);
            } catch (JSONException e) {
                ySz.Is("TTAD.RFReportManager", "reportShow json error", e);
            }
        }
        Is is = this.Is;
        if (is.AE && (da = is.Pal) != null) {
            try {
                com.bytedance.sdk.openadsdk.EM.Eq.Is(da.eAq + 1, jSONObject);
            } catch (Throwable unused) {
            }
        }
    }

    public void vDE(boolean z) {
        Is is = this.Is;
        if (is != null) {
            if (z || !is.vZ.get() || this.Is.Hnc <= 0) {
                this.Is.Hnc = SystemClock.elapsedRealtime();
            } else {
                String valueOf = String.valueOf(SystemClock.elapsedRealtime() - this.Is.Hnc);
                Is is2 = this.Is;
                com.bytedance.sdk.openadsdk.EM.Eq.Is(valueOf, is2.vDE, is2.eV, is2.iEF.eV());
                this.Is.Hnc = 0;
            }
            int i = 8;
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(this.Is.vDE, z ? 4 : 8);
            feP fep = this.Is.vDE;
            if (z) {
                i = 4;
            }
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(fep, i);
        }
    }

    public void Is(final Map<String, Object> map) {
        if (!this.Is.vZ.get()) {
            Da da = this.Is.Pal;
            if (da != null && da.Vf().HO()) {
                Is is = this.Is;
                if (!is.vNj && !is.Pal.Dr()) {
                    return;
                }
            }
            this.Is.vZ.set(true);
            final View findViewById = this.Is.Vf.findViewById(16908290);
            if (findViewById == null) {
                findViewById = this.Is.Vf.getWindow().getDecorView();
            }
            findViewById.post(new Runnable() {
                public void run() {
                    Map map;
                    feP fep = PLq.this.Is.vDE;
                    JSONObject jSONObject = null;
                    try {
                        jSONObject = map != null ? new JSONObject(map) : new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("width", findViewById.getWidth());
                        jSONObject2.put("height", findViewById.getHeight());
                        jSONObject2.put("alpha", (double) findViewById.getAlpha());
                        jSONObject.put("root_view", jSONObject2.toString());
                        PLq.this.Is(jSONObject);
                    } catch (Throwable th) {
                        ySz.Is("TTAD.RFReportManager", "run: ", th);
                    }
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, PLq.this.Is.eV, jSONObject);
                    PLq.this.Is.Ki.VH();
                    eV.Is is = new eV.Is(PLq.this.Is.SSI != null && (map = map) != null && map.containsKey("dynamic_show_type") ? PLq.this.Is.SSI.nO() : -1);
                    PLq.this.Is(is);
                    com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(PLq.this.Is.Vf.findViewById(16908290), fep, is);
                    com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(fep);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void Is(eV.Is is) {
        Da da;
        Is is2 = this.Is;
        if (is2.AE && (da = is2.Pal) != null) {
            is.vDE = da.eAq;
        }
    }

    private void vDE(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, int i, int i2, int i3) {
        if (Da() && this.Is.vDE != null && view != null) {
            int id = view.getId();
            if (id == YWK.eV || id == YWK.EM || id == YWK.Eq || id == YWK.vDE || id == YWK.eAq || id == YWK.Zz || id == YWK.uQ || id == 520093705 || id == YWK.PLq || id == 520093707 || id == YWK.bTR) {
                int VH = Ayh.VH(uQ.Is());
                com.bytedance.sdk.openadsdk.core.model.nO Is2 = new nO.Is().rJU(f).eV(f2).EM(f3).Eq(f4).vDE(System.currentTimeMillis()).Is(0).vDE(Ayh.Is(this.Is.sp.PLq())).Is(Ayh.Is((View) null)).Eq(Ayh.Eq(this.Is.sp.PLq())).EM(Ayh.Eq((View) null)).EM(i2).eV(i3).rJU(i).Is(sparseArray).vDE(VH.vDE().Is() ? 1 : 2).Eq(VH).Is(Ayh.bTR(uQ.Is())).vDE(Ayh.Da(uQ.Is())).Is();
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.Is.iEF.eAq()));
                Is is = this.Is;
                com.bytedance.sdk.openadsdk.EM.Eq.Is("click_other", is.vDE, Is2, is.eV, true, (Map<String, Object>) hashMap, -1);
            }
        }
    }

    public void Is(boolean z) {
        feP fep = this.Is.vDE;
        if (fep != null) {
            EM eV = EM.vDE().Is(z ? 7 : 8).Eq(String.valueOf(fep.aqf())).eV(this.Is.vDE.EX());
            eV.vDE(this.Is.Tf.iEF()).rJU(this.Is.Tf.Xfp());
            eV.bTR(this.Is.vDE.TO()).EM(this.Is.vDE.GVh());
            com.bytedance.sdk.openadsdk.sWS.Eq.Is().vDE(eV);
        }
    }

    /* access modifiers changed from: private */
    public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, int i, int i2, int i3) {
        if (view != null) {
            if (view.getId() == YWK.eV) {
                Is("click_play_star_level", (JSONObject) null);
            } else if (view.getId() == YWK.EM || view.getId() == YWK.bTR) {
                Is("click_play_star_nums", (JSONObject) null);
            } else if (view.getId() == YWK.Eq) {
                Is("click_play_source", (JSONObject) null);
            } else if (view.getId() == YWK.vDE) {
                Is("click_play_logo", (JSONObject) null);
            } else if (view.getId() == YWK.eAq || view.getId() == YWK.Zz || view.getId() == YWK.uQ) {
                Is("click_start_play_bar", VH());
            } else if (view.getId() == 520093705) {
                Is("click_start_play", VH());
            } else if (view.getId() == YWK.PLq) {
                Is("click_video", VH());
            } else if (view.getId() == 520093707 || view.getId() == YWK.Da) {
                Is("fallback_endcard_click", VH());
            }
            vDE(view, f, f2, f3, f4, sparseArray, i, i2, i3);
        }
    }

    /* access modifiers changed from: private */
    public void Is(String str, JSONObject jSONObject) {
        Is is = this.Is;
        feP fep = is.vDE;
        String str2 = is.eV;
        if (!is.EM) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, str2, str, jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.vDE.eV Is(Is is, feP fep) {
        final feP fep2 = fep;
        final Is is2 = is;
        return new com.bytedance.sdk.openadsdk.core.vDE.eV(is.Vf, fep, is.eV, is.EM ? 7 : 5) {
            public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, int i, int i2, int i3, boolean z) {
                View view2 = view;
                if (fep2.sZy() && view2 != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        Is((String) tag);
                    }
                }
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(is2.iEF.eAq()));
                if (is2.nO.get()) {
                    hashMap.put("click_scence", 2);
                } else if (SSI.uQ(fep2)) {
                    hashMap.put("click_scence", 3);
                } else {
                    hashMap.put("click_scence", 1);
                }
                Da da = is2.Pal;
                float f5 = f;
                float f6 = f2;
                if (da != null) {
                    da.Is((Map<String, Object>) hashMap, f, f6);
                }
                Is((Map<String, Object>) hashMap);
                is2.Ki.e_();
                if (view.getId() == YWK.slp && SSI.uQ(fep2)) {
                    JSONObject jSONObject = new JSONObject();
                    if (fep2.Zs() != null) {
                        try {
                            jSONObject.put("playable_url", fep2.Zs().OooOOO0());
                        } catch (JSONException e) {
                            ySz.Is("TTAD.RFReportManager", "onRewardBarClick json error", e);
                        }
                    }
                    com.bytedance.sdk.openadsdk.EM.Eq.vDE(fep2, is2.eV, "click_playable_download_button_loading", jSONObject);
                }
                is2.Xfp.Is(view, f, f2, f3, f4, sparseArray, i, i2, i3, new EM.Is() {
                    public void Is(String str, JSONObject jSONObject) {
                        PLq.this.Is(str, jSONObject);
                    }

                    public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, int i, int i2, int i3) {
                        PLq.this.Is(view, f, f2, f3, f4, sparseArray, i, i2, i3);
                    }
                });
                com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(fep2, 9);
                is2.iEF.Ki();
            }
        };
    }
}
