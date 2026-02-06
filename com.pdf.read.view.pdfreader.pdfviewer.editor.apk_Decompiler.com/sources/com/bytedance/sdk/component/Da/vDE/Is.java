package com.bytedance.sdk.component.Da.vDE;

import org.json.JSONObject;

public class Is {
    public int EM;
    public int Eq;
    public int Is;
    public int vDE;

    public Is(int i, int i2, int i3, int i4) {
        this.Is = i;
        this.vDE = i2;
        this.Eq = i3;
        this.EM = i4;
    }

    public JSONObject Is() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_thread_num", this.Is);
            jSONObject.put("sdk_max_thread_num", this.vDE);
            jSONObject.put("app_thread_num", this.Eq);
            jSONObject.put("app_max_thread_num", this.EM);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
