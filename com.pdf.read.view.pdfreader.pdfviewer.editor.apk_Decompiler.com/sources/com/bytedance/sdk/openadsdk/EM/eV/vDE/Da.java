package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class Da implements Eq {
    private int Eq;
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
                jSONObject.put("video_start_duration", this.Is);
                jSONObject.put("video_cache_size", this.vDE);
                jSONObject.put("is_auto_play", this.Eq);
            } catch (Throwable th) {
                ySz.Eq("FeedPlayModel", th.getMessage());
            }
        }
    }
}
