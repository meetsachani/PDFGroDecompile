package com.bytedance.sdk.openadsdk.Xfp.vDE;

import org.json.JSONObject;

public class Is {
    private final float Eq;
    private final int Is;
    private final int vDE;

    public Is(int i, int i2, float f) {
        this.Is = i;
        this.vDE = i2;
        this.Eq = f;
    }

    public static JSONObject Is(Is is) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", is.Is);
        jSONObject.put("height", is.vDE);
        jSONObject.put("alpha", (double) is.Eq);
        return jSONObject;
    }
}
