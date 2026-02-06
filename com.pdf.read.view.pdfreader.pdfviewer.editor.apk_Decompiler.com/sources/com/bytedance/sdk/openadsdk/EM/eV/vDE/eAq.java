package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class eAq implements Eq {
    private long EM;
    private long Eq;
    private String Is;
    private long vDE;

    public void Eq(long j) {
        this.EM = j;
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(long j) {
        this.Eq = j;
    }

    public void Is(long j) {
        this.vDE = j;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("preload_url", this.Is);
                jSONObject.put("preload_size", this.vDE);
                jSONObject.put("load_time", this.Eq);
                jSONObject.put("local_cache", this.EM);
            } catch (Throwable th) {
                ySz.Eq("LoadVideoSuccessModel", th.getMessage());
            }
        }
    }
}
