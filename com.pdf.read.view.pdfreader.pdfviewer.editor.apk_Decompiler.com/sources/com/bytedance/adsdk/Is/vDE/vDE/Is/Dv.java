package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.eV;
import com.bytedance.adsdk.Is.vDE.EM.rJU;
import com.bytedance.adsdk.Is.vDE.vDE.Is;
import com.bytedance.adsdk.Is.vDE.vDE.vDE;
import java.util.Map;
import org.json.JSONObject;

public class Dv implements vDE {
    private Is Eq;
    private Is Is;
    private Is vDE;

    public void Eq(Is is) {
        this.Eq = is;
    }

    public Object Is(Map<String, JSONObject> map) {
        Object Is2 = this.Is.Is(map);
        if (Is2 == null) {
            return null;
        }
        if (((Boolean) Is2).booleanValue()) {
            return this.vDE.Is(map);
        }
        return this.Eq.Is(map);
    }

    public String toString() {
        return vDE();
    }

    public void vDE(Is is) {
        this.vDE = is;
    }

    public String vDE() {
        return this.Is.vDE() + "?" + this.vDE.vDE() + ":" + this.Eq.vDE();
    }

    public eV Is() {
        return rJU.OPERATOR_RESULT;
    }

    public void Is(Is is) {
        this.Is = is;
    }
}
