package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class PLq implements Eq {
    private final String Is;
    private final long vDE;

    public PLq(String str, long j) {
        this.Is = str;
        this.vDE = j;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("preload_url", this.Is);
                jSONObject.put("preload_size", this.vDE);
            } catch (Throwable th) {
                ySz.Eq("LoadVideoStartModel", th.getMessage());
            }
        }
    }
}
