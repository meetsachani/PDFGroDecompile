package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import org.json.JSONException;
import org.json.JSONObject;

public class EM {
    public static void Is(feP fep, String str, int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i);
        } catch (JSONException unused) {
        }
        Eq.vDE(fep, str, "convert_track", jSONObject);
    }
}
