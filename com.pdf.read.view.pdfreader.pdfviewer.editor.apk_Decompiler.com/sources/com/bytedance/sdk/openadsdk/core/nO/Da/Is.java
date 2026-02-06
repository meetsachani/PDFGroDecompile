package com.bytedance.sdk.openadsdk.core.nO.Da;

import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    private String EM;
    private String Eq;
    private String Is;
    private String eV;
    private String vDE;

    public String EM() {
        return this.EM;
    }

    public String Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public String eV() {
        return this.eV;
    }

    public String vDE() {
        return this.vDE;
    }

    public Is EM(String str) {
        this.EM = str;
        return this;
    }

    public Is Eq(String str) {
        this.Eq = str;
        return this;
    }

    public Is Is(String str) {
        this.Is = str;
        return this;
    }

    public Is eV(String str) {
        this.eV = str;
        return this;
    }

    public Is vDE(String str) {
        this.vDE = str;
        return this;
    }

    public JSONObject Is(Is is) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.Is);
            jSONObject.put("md5", this.vDE);
            jSONObject.put("url", this.Eq);
            if (is != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", is.Is());
                jSONObject2.put("md5", is.vDE());
                jSONObject2.put("url", is.Eq());
                jSONObject.put("overlay", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
