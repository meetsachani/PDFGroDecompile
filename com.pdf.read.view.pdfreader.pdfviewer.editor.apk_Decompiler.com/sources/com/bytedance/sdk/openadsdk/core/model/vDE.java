package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE {
    private String EM;
    private String Eq;
    private String Is;
    private boolean eV;
    private String vDE;

    public String EM() {
        return this.EM;
    }

    public String Eq() {
        return this.Eq;
    }

    public void Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.Is = jSONObject.optString("icon");
            this.vDE = jSONObject.optString("text");
            this.Eq = jSONObject.optString(CampaignEx.JSON_KEY_PRIVACY_URL);
            this.EM = jSONObject.optString("privacy_title");
        }
    }

    public boolean eV() {
        return this.eV;
    }

    public JSONObject rJU() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CampaignEx.JSON_KEY_PRIVACY_URL, this.Eq);
            jSONObject.put("privacy_title", this.EM);
            jSONObject.put("text", this.vDE);
            jSONObject.put("icon", this.Is);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String vDE() {
        return this.vDE;
    }

    public String Is() {
        return this.Is;
    }

    public void Is(boolean z) {
        this.eV = z;
    }
}
