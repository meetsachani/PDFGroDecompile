package com.bytedance.sdk.openadsdk.component.reward.vDE;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.Is.eV;
import com.bytedance.sdk.openadsdk.component.reward.view.EM;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.eAq.Da;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class rJU extends vDE implements Da {
    private boolean YWK;
    private final feP sWS;

    public rJU(Is is) {
        super(is);
        this.sWS = is.vDE;
    }

    public void Is(FrameLayout frameLayout) {
    }

    public void SSI() {
        vW jsObject;
        if (!this.Is.Vf.isFinishing()) {
            if (this.Is.SSI.VH() || this.YWK) {
                super.SSI();
                if (this.Is.SSI.VH()) {
                    hi();
                    this.Is.Zgl.vDE();
                    return;
                }
                return;
            }
            EM Is = this.Is.SSI.Is();
            if (Is != null && (jsObject = Is.getJsObject()) != null) {
                jsObject.Is((Da) this);
            }
        }
    }

    public void bTR() {
    }

    public boolean eV() {
        return true;
    }

    public boolean rJU() {
        return true;
    }

    public boolean vDE() {
        return this.YWK;
    }

    public boolean zN() {
        return false;
    }

    public static void Is(feP fep, boolean z, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("is_backup", Boolean.valueOf(z));
        Eq.Is("choose_ad_start_show", fep, str, (Map<String, Object>) hashMap);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("req_id", fep.EX());
            jSONObject.put("is_backup", z);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.sWS.Eq.Is().Is("choose_ad_start_show", jSONObject);
    }

    public void vDE(boolean z) {
        if (!this.YWK) {
            HashMap hashMap = new HashMap();
            hashMap.put("has_focus", Boolean.valueOf(z));
            Eq.Is("choose_ad_focus_changed", this.sWS, this.Is.eV, (Map<String, Object>) hashMap);
        }
    }

    public void Is(VH vh) {
        if (EM.Is(this.sWS)) {
            EM.Is(this.sWS, vh, this.Is);
        } else {
            super.Is(vh);
        }
    }

    public void Is(int i, long j) {
        this.YWK = true;
        int i2 = i - 1;
        feP SFV = this.sWS.SFV(i2);
        if (SFV != null) {
            this.Is.vDE = SFV;
        }
        Eq.Is(this.sWS, this.Is.eV, i, j);
        com.bytedance.sdk.openadsdk.component.reward.Is.Is(this.sWS.vDE(), i2, this.Is.EM);
        jT.Is((Runnable) new Runnable() {
            public void run() {
                rJU.this.SSI();
                rJU rju = rJU.this;
                Is is = rju.Is;
                if (is.OD) {
                    rju.hi();
                    rJU.this.Is.Zgl.vDE();
                    return;
                }
                eV.Is eV = is.Zgl.eV();
                if (eV != null) {
                    eV.feP();
                }
            }
        });
    }

    public void Is(Bm bm) {
        this.Is.SSI.Is().vDE(bm);
    }
}
