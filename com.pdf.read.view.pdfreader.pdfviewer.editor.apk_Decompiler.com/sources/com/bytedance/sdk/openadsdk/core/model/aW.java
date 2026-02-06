package com.bytedance.sdk.openadsdk.core.model;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class aW {
    private String EM;
    private String Eq;
    private String Is;
    private JSONObject eV;
    private Is rJU;
    private String vDE;

    public static class Is {
        private JSONArray Eq;
        private JSONArray Is;
        private JSONArray vDE;

        public JSONObject EM() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("image", this.Is);
                jSONObject.put(RemoteConfigComponent.FETCH_FILE_NAME, this.vDE);
                jSONObject.put("script", this.Eq);
            } catch (JSONException e) {
                e.getMessage();
            }
            return jSONObject;
        }

        public JSONArray Eq() {
            return this.Eq;
        }

        public JSONArray Is() {
            return this.Is;
        }

        public JSONArray vDE() {
            return this.vDE;
        }

        public void Eq(JSONArray jSONArray) {
            this.Eq = jSONArray;
        }

        public void Is(JSONArray jSONArray) {
            this.Is = jSONArray;
        }

        public void vDE(JSONArray jSONArray) {
            this.vDE = jSONArray;
        }

        public static Is Is(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("image");
            Is is = new Is();
            is.Is(optJSONArray);
            is.vDE(jSONObject.optJSONArray(RemoteConfigComponent.FETCH_FILE_NAME));
            is.Eq(jSONObject.optJSONArray("script"));
            return is;
        }
    }

    public String EM() {
        return this.EM;
    }

    public String Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public JSONObject bTR() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.Is);
            jSONObject.put("md5", this.vDE);
            jSONObject.put("url", this.Eq);
            jSONObject.put("data", this.EM);
            jSONObject.put("custom_components", this.eV);
            Is is = this.rJU;
            if (is != null) {
                jSONObject.put("preload", is.EM());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public JSONObject eV() {
        return this.eV;
    }

    public Is rJU() {
        return this.rJU;
    }

    public String vDE() {
        return this.vDE;
    }

    public static aW Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        aW aWVar = new aW();
        aWVar.Is = jSONObject.optString("id");
        aWVar.EM = jSONObject.optString("data");
        aWVar.Eq = jSONObject.optString("url");
        aWVar.vDE = jSONObject.optString("md5");
        aWVar.eV = jSONObject.optJSONObject("custom_components");
        JSONObject optJSONObject = jSONObject.optJSONObject("preload");
        if (optJSONObject != null) {
            aWVar.rJU = Is.Is(optJSONObject);
        }
        return aWVar;
    }
}
