package com.bytedance.sdk.openadsdk.EM.eV.vDE;

import com.bytedance.sdk.openadsdk.EM.eV.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import org.json.JSONObject;

public class Is<T extends Eq> {
    private T EM;
    private JSONObject Eq;
    private feP Is;
    private boolean eV = false;
    private String vDE;

    public Is(feP fep, String str, JSONObject jSONObject, T t) {
        this.Is = fep;
        this.vDE = str;
        this.Eq = jSONObject;
        this.EM = t;
    }

    public T EM() {
        return this.EM;
    }

    public JSONObject Eq() {
        if (this.Eq == null) {
            this.Eq = new JSONObject();
        }
        return this.Eq;
    }

    public feP Is() {
        return this.Is;
    }

    public boolean eV() {
        return this.eV;
    }

    public String vDE() {
        return this.vDE;
    }

    public void Is(boolean z) {
        this.eV = z;
    }
}
