package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.Eq;
import java.util.Map;
import org.json.JSONObject;

public class Da extends uQ {
    public Da() {
        super(Eq.LT_EQ);
    }

    public Object Is(Map<String, JSONObject> map) {
        Object Is;
        Object Is2 = this.Is.Is(map);
        if (Is2 == null || (Is = this.vDE.Is(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.Is.vDE.eV.Is.Eq.Is(Is2, (Number) Is)).booleanValue());
    }
}
