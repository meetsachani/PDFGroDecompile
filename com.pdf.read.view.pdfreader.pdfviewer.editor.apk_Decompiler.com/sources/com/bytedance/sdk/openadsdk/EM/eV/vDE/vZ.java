package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class vZ implements Eq {
    public long Eq;
    public long Is;
    public int vDE;

    public void Is(long j) {
        this.Is = j;
    }

    public void vDE(long j) {
        this.Eq = j;
    }

    public void Is(int i) {
        this.vDE = i;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("buffers_time", this.Is);
                jSONObject.put("buffers_count", this.vDE);
                jSONObject.put("total_duration", this.Eq);
            } catch (Throwable th) {
                ySz.Eq("PlayBufferModel", th.getMessage());
            }
        }
    }
}
