package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.vDE;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.PLq;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.core.feP;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.eAq.rJU;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import oOOO0O0O.o0O0OOoo.eyd3OXAZgV;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import org.json.JSONObject;

public abstract class Da {
    public boolean Bm;
    protected IListenerManager Dv;
    public boolean ID = false;
    private boolean Is;
    public int PLq;
    protected final feP VH;
    public String YWK;
    public int eAq;
    protected final vDE nO;
    public String sWS;
    public boolean uQ = false;
    private boolean vDE;
    public boolean vZ;
    protected rJU ySz = new rJU() {
        public void Is() {
            Da.this.Dv();
        }
    };

    public Da(vDE vde, feP fep, int i, int i2, boolean z) {
        this.nO = vde;
        this.VH = fep;
        this.PLq = i;
        this.eAq = i2;
        this.ID = z;
    }

    public boolean Ayh() {
        vDE vde = this.nO;
        return vde != null && vde.Is(this, this.PLq);
    }

    public abstract String DaZ();

    public boolean Dr() {
        return this.vDE;
    }

    public void Dv() {
    }

    public void EM() {
    }

    public void Eq() {
    }

    public abstract void Eq(boolean z);

    public void HO() {
    }

    public abstract VH Is();

    public void Is(Activity activity) {
    }

    public abstract void Is(Activity activity, vDE.eV eVVar);

    public abstract void Is(String str);

    public Activity Ki() {
        return this.nO.eV();
    }

    public void OD() {
        if (!this.nO.sWS()) {
            if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                vDE("onAdShow");
            } else {
                this.nO.eAq();
            }
            this.nO.YWK();
        }
    }

    public void Tf() {
    }

    public final void UYW() {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            vDE("onAdVideoBarClick");
        } else {
            this.nO.nO();
        }
    }

    public vDE Vf() {
        return this.nO;
    }

    public abstract boolean Xfp();

    public abstract boolean a_();

    public abstract String b_();

    public abstract void c_();

    public abstract boolean d_();

    public void eAq() {
    }

    public void eV(boolean z) {
        this.vDE = z;
    }

    public abstract Is hi();

    public void oGK() {
        if (this.VH != null) {
            com.bytedance.sdk.openadsdk.rJU.vDE.Is().Is("videoForceBreak", this.VH);
        }
        this.nO.EM();
    }

    public void qE() {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            vDE("onAdClose");
        } else {
            this.nO.PLq();
        }
    }

    public void qeX() {
        ySz.Is("Scene", "tryPreloadVideo scene = " + this + ",index =" + this.PLq);
        com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(this.VH.sEn())).eyd3OXAZgV(), this.VH);
        Is2.Is("material_meta", this.VH);
        Is2.Is("ad_slot", this.VH.yy());
        com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(Is2, new eyd3OXAZgV() {
            public void Is(Eq eq, int i) {
            }

            public void Is(Eq eq, int i, String str) {
            }
        });
    }

    public void sO() {
        EM(0);
    }

    public void sp() {
    }

    public final void vDE(Activity activity, vDE.eV eVVar) {
        if (!this.Is) {
            this.Is = true;
            Is(activity, eVVar);
        }
    }

    public JSONObject vNj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("media_extra", this.YWK);
            jSONObject.put("play_start_ts", 0);
            jSONObject.put("play_end_ts", 0);
            jSONObject.put("user_id", this.sWS);
            jSONObject.put("trans_id", Xfp.Is().replace("-", ""));
            if (hi() != null) {
                Is hi = hi();
                jSONObject.put(IronSourceConstants.EVENTS_DURATION, (int) hi.iEF.SSI());
                jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, hi.vDE.pM());
                jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, hi.vDE.lc());
                jSONObject.put("network", ID.Eq(hi.oGK));
                JSONObject sgz = hi.vDE.sgz();
                sgz.put(ne.T0, com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().vDE());
                jSONObject.put("extra", sgz);
                jSONObject.put("video_duration", hi.vDE.Zs().OooOo00());
                String str = "unKnow";
                int CM = hi.vDE.CM();
                if (CM == 2) {
                    str = sp.vDE();
                } else if (CM == 1) {
                    str = sp.EM();
                }
                jSONObject.put("user_agent", str);
            }
            return jSONObject;
        } catch (Throwable th) {
            ySz.Is("Scene", "", th);
            return null;
        }
    }

    public abstract void vW();

    public void vZ() {
    }

    public void ySz() {
    }

    public boolean zN() {
        return false;
    }

    private void Eq(final String str) {
        jT.Eq(new com.bytedance.sdk.component.Da.Da("FullScreen_executeMultiProcessCallback") {
            public void run() {
                try {
                    Da.this.Eq(1).executeFullVideoCallback(Da.this.DaZ(), str);
                } catch (Throwable th) {
                    ySz.Eq("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void EM(final int i) {
        if (!this.nO.VH().getBoolean("reward_verify", false) && !this.nO.vZ() && !this.nO.VH().getBoolean("user_has_give_up_reward", false)) {
            this.nO.VH().putBoolean("reward_verify", true);
            if (hi() != null) {
                Is hi = hi();
                if (uQ.EM().sWS(String.valueOf(hi.rJU))) {
                    Is(true, hi.vDE.lc(), hi.vDE.pM(), 0, "", i);
                    return;
                }
                uQ.Eq().Is(vNj(), (ySz.vDE) new ySz.vDE() {
                    public void Is(int i, String str) {
                        Da.this.Is(false, 0, "", i, str, i);
                    }

                    public void Is(feP.vDE vde) {
                        Da.this.Is(vde.vDE, vde.Eq.Is(), vde.Eq.vDE(), 0, "", i);
                    }
                });
            }
        }
    }

    public void Is(Activity activity, Bundle bundle) {
    }

    public final IListenerManager Eq(int i) {
        if (this.Dv == null) {
            this.Dv = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is().Is(i));
        }
        return this.Dv;
    }

    public void Is(Da da, Da da2, vDE.eV eVVar) {
    }

    public void Is(Map<String, Object> map, float f, float f2) {
    }

    public void vDE(String str) {
        if (a_()) {
            Is(str, false, 0, "", 0, "");
        } else {
            Eq(str);
        }
    }

    public void Is(boolean z, boolean z2, boolean z3, int i) {
        this.nO.Is(this, z, z2, z3, i);
    }

    private void Is(String str, boolean z, int i, String str2, int i2, String str3) {
        final String str4 = str;
        final boolean z2 = z;
        final int i3 = i;
        final String str5 = str2;
        final int i4 = i2;
        final String str6 = str3;
        jT.Eq(new com.bytedance.sdk.component.Da.Da("Reward_executeMultiProcessCallback") {
            public void run() {
                try {
                    Da.this.Eq(0).executeRewardVideoCallback(Da.this.DaZ(), str4, z2, i3, str5, i4, str6);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ySz.Eq("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public final void Is(boolean z, int i, String str, int i2, String str2, int i3) {
        if (!this.nO.vZ()) {
            if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                Is("onRewardVerify", z, i, str, i2, str2);
            } else {
                this.nO.Is(this, z, i, str, i2, str2);
            }
            PLq.Is(this.VH, z, i3);
        }
    }
}
