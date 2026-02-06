package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class rJU implements Eq {
    private int Eq = 0;
    private long Is;
    private long vDE;

    public void Is(long j) {
        this.Is = j;
    }

    public void vDE(long j) {
        this.vDE = j;
    }

    public void Is(int i) {
        this.Eq = i;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("total_duration", this.Is);
                jSONObject.put("buffers_time", this.vDE);
                jSONObject.put("video_backup", this.Eq);
            } catch (Throwable th) {
                ySz.Eq("FeedOverModel", th.getMessage());
            }
        }
    }
}
