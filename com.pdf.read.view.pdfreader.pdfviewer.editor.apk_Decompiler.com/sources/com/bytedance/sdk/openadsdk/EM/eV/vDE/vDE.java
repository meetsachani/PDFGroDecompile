package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class vDE implements Eq {
    private int EM;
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

    public void vDE(int i) {
        this.EM = i;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("buffers_time", this.Is);
                jSONObject.put("total_duration", this.vDE);
                jSONObject.put("vbtt_skip_type", this.Eq);
                jSONObject.put("skip_reason", this.EM);
            } catch (Throwable th) {
                ySz.Eq("EndcardSkipModel", th.getMessage());
            }
        }
    }
}
