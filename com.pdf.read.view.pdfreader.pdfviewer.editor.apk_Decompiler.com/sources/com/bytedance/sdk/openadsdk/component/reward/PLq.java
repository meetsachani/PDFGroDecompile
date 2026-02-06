package com.bytedance.sdk.openadsdk.component.reward;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.sp;
import org.json.JSONObject;

public class PLq {
    private long EM;
    private long Eq;
    private final Is Is;
    private boolean eV = true;
    private boolean rJU;
    private long vDE;

    public interface Is {
        void Is();
    }

    public PLq(Is is) {
        this.Is = is;
        int Is2 = com.bytedance.sdk.openadsdk.feP.Is.Is("reward_callback_fallback", 0);
        if (Is2 != 0) {
            this.eV = false;
            if (Is2 == 2) {
                this.rJU = true;
            }
        }
    }

    public static void Is(feP fep, boolean z, final int i) {
        Eq.Is(System.currentTimeMillis(), fep, sp.Is(fep), z ? "reward_callback" : "reward_fail_callback", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
            public JSONObject Is() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("reason", i);
                    jSONObject2.put("pag_json_data", jSONObject3);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public void EM() {
        if (this.Is != null) {
            long j = this.EM;
            long j2 = 0;
            if (this.Eq > 0) {
                j2 = SystemClock.elapsedRealtime() - this.Eq;
            }
            long j3 = (j + j2) / 1000;
            if (!this.eV) {
                if (this.rJU || j3 >= this.vDE) {
                    this.Is.Is();
                }
            }
        }
    }

    public void Eq() {
        this.eV = true;
    }

    public void vDE() {
        if (!this.eV) {
            this.Eq = SystemClock.elapsedRealtime();
        }
    }

    public void Is(long j) {
        if (j > this.vDE) {
            this.vDE = j;
        }
    }

    public void Is() {
        if (!this.eV && this.Eq > 0) {
            this.EM = (SystemClock.elapsedRealtime() - this.Eq) + this.EM;
            this.Eq = 0;
        }
    }
}
