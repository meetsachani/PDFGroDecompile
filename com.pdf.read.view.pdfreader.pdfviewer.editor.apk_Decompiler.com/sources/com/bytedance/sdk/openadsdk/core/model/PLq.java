package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import org.json.JSONObject;

public class PLq {
    private int Eq;
    private String Is;
    private String vDE;

    @Nullable
    public JSONObject EM() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("u", this.Is);
            jSONObject.put("ft", this.Eq);
            jSONObject.put("fu", this.vDE);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public int Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public String vDE() {
        return this.vDE;
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(String str) {
        this.vDE = str;
    }

    public void Is(int i) {
        this.Eq = i;
    }
}
