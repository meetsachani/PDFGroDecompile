package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class eV implements Eq {
    private long Is;
    private long vDE;

    public void Is(long j) {
        this.Is = j;
    }

    public void vDE(long j) {
        this.vDE = j;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("buffers_time", this.Is);
                jSONObject.put("total_duration", this.vDE);
            } catch (Throwable th) {
                ySz.Eq("FeedContinueModel", th.getMessage());
            }
        }
    }
}
