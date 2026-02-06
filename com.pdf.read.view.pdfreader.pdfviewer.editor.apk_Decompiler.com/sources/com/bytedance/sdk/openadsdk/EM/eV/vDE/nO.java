package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.component.utils.ySz;
import org.json.JSONObject;

public class nO implements Eq {
    private int EM;
    private long Eq;
    private String Is;
    private String eV;
    private String rJU;
    private long vDE;

    public void Eq(String str) {
        this.rJU = str;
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

    public void vDE(String str) {
        this.eV = str;
    }

    public void Is(int i) {
        this.EM = i;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("preload_url", this.Is);
                jSONObject.put("preload_size", this.vDE);
                jSONObject.put("load_time", this.Eq);
                jSONObject.put("error_code", this.EM);
                jSONObject.put("error_message", this.eV);
                jSONObject.put("error_message_server", this.rJU);
            } catch (Throwable th) {
                ySz.Eq("LoadVideoErrorModel", th.getMessage());
            }
        }
    }
}
