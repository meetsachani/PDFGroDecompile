package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;

public class iEF {
    private int Is;

    public int Is() {
        return this.Is;
    }

    public JSONObject vDE() {
        JSONObject jSONObject = new JSONObject();
        try {
            int i = this.Is;
            if (i != -1) {
                jSONObject.put("endcard_show_time", i);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void Is(int i) {
        this.Is = i;
    }

    public static iEF Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        iEF ief = new iEF();
        try {
            ief.Is(Math.max(jSONObject.optInt("endcard_show_time", 0), 0));
        } catch (Throwable unused) {
        }
        return ief;
    }
}
