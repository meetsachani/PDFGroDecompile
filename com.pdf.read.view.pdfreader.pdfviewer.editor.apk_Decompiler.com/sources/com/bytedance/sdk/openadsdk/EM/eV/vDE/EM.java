package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class EM implements Eq {
    public int EM = 0;
    public int Eq;
    public long Is;
    public long vDE;

    public void Is(long j) {
        this.Is = j;
    }

    public void vDE(long j) {
        this.vDE = j;
    }

    public void Is(int i) {
        this.Eq = i;
    }

    public void vDE(int i) {
        this.EM = i;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("total_duration", this.Is);
                jSONObject.put("buffers_time", this.vDE);
                jSONObject.put("break_reason", this.Eq);
                jSONObject.put("video_backup", this.EM);
            } catch (Throwable th) {
                ySz.Eq("FeedBreakModel", th.getMessage());
            }
        }
    }
}
