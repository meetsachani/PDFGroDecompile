package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

public class vZ {
    private final int Is;
    private final int vDE;

    public vZ(JSONObject jSONObject) {
        this.Is = jSONObject.optInt("auto_click", 0);
        this.vDE = jSONObject.optInt("hidden_bar", 0);
    }

    public JSONObject Eq() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i = this.Is;
            if (i == 1) {
                jSONObject.put("auto_click", i);
            }
            if (this.vDE == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public int Is() {
        return this.Is;
    }

    public boolean vDE() {
        return this.vDE == 1;
    }

    public static boolean Is(feP fep) {
        if (fep == null || !fep.sZy() || fep.JgR() == null) {
            return false;
        }
        return fep.JgR().vDE();
    }
}
