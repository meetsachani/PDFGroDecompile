package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.openadsdk.core.settings.eAq;
import com.bytedance.sdk.openadsdk.core.settings.eV;
import org.json.JSONObject;

public class Is extends eAq {
    public Is() {
        super("tt_set_apm.prop", new eAq.Is() {
            public void Is() {
            }

            public void vDE() {
            }
        });
    }

    public void Is(JSONObject jSONObject) {
        eV.Is Is = Is();
        if (jSONObject.has("apm_url")) {
            Is.Is("apm_url", jSONObject.optString("apm_url"));
        }
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("perf_con");
                if (optJSONObject != null && optJSONObject.has("perf_con_apm")) {
                    Is.Is("perf_con_apm", optJSONObject.optInt("perf_con_apm"));
                }
            } catch (Exception unused) {
            }
        }
        Is.Is();
        EM();
    }
}
