package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import java.util.Map;
import org.json.JSONObject;

public class PLq {
    private Map<String, Object> EM;
    private JSONObject Eq;
    private Context Is;
    private JSONObject vDE;

    public void Is(Context context) {
        this.Is = context;
    }

    public void vDE(JSONObject jSONObject) {
        this.Eq = jSONObject;
    }

    public void Is(JSONObject jSONObject) {
        this.vDE = jSONObject;
    }

    public Map<String, Object> vDE() {
        return this.EM;
    }

    public JSONObject Is() {
        return this.Eq;
    }

    public void Is(Map<String, Object> map) {
        this.EM = map;
    }
}
