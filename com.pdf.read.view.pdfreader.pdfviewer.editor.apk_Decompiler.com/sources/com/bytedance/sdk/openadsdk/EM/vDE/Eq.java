package com.bytedance.sdk.openadsdk.EM.vDE;

import org.json.JSONException;
import org.json.JSONObject;

public class Eq implements vDE {
    vDE Is;

    public void Is(JSONObject jSONObject, long j) throws JSONException {
        vDE vde = this.Is;
        if (vde != null) {
            vde.Is(jSONObject, j);
        }
        if (j <= 0) {
            j = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j);
    }
}
