package com.bytedance.sdk.openadsdk.EM.Is;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.rJU.Is.rJU.EM;
import com.bytedance.sdk.openadsdk.sWS.Is.Eq;
import com.bytedance.sdk.openadsdk.sWS.vDE;
import org.json.JSONArray;
import org.json.JSONObject;

public class vZ implements vDE {
    private final EM Is;
    private final boolean vDE;

    public vZ(boolean z, EM em) {
        this.Is = em;
        this.vDE = z;
    }

    @Nullable
    public Eq getLogStats() throws Exception {
        if (this.Is == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", this.vDE);
        jSONObject.put("url", this.Is.vDE());
        int EM = this.Is.EM();
        if (EM <= 0) {
            EM = 0;
        }
        jSONObject.put("retry_times", EM);
        jSONObject.put("ad_id", this.Is.rJU());
        jSONObject.put("track_type", this.Is.eV());
        jSONObject.put("upload_scene", this.vDE ? this.Is.nO() ? 3 : this.Is.EM() <= 0 ? 1 : 2 : 4);
        String bTR = this.Is.bTR();
        if (!TextUtils.isEmpty(bTR)) {
            JSONArray jSONArray = new JSONArray();
            for (String put : bTR.split(",")) {
                jSONArray.put(put);
            }
            jSONObject.put("error_code", jSONArray);
        }
        String VH = this.Is.VH();
        if (!TextUtils.isEmpty(VH)) {
            JSONArray jSONArray2 = new JSONArray();
            for (String put2 : VH.split(",")) {
                jSONArray2.put(put2);
            }
            jSONObject.put("error_msg", jSONArray2);
        }
        return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("track_link_result").vDE(jSONObject.toString());
    }
}
