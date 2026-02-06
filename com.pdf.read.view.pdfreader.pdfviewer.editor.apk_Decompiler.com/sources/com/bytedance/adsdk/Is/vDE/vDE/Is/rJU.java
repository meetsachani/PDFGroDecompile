package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.Eq;
import java.util.Map;
import org.json.JSONObject;

public class rJU extends uQ {
    public rJU() {
        super(Eq.GT);
    }

    public Object Is(Map<String, JSONObject> map) {
        Object Is;
        Object Is2 = this.Is.Is(map);
        if (Is2 == null || (Is = this.vDE.Is(map)) == null) {
            return null;
        }
        return com.bytedance.adsdk.Is.vDE.eV.Is.Eq.Is(Is2, (Number) Is);
    }
}
