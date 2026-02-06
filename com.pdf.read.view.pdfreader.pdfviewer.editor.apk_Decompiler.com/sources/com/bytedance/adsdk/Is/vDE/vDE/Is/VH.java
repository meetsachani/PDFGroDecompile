package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.Eq;
import com.bytedance.adsdk.Is.vDE.eV.Is.EM;
import java.util.Map;
import org.json.JSONObject;

public class VH extends uQ {
    public VH() {
        super(Eq.LT);
    }

    public Object Is(Map<String, JSONObject> map) {
        Object Is;
        Object Is2 = this.Is.Is(map);
        if (Is2 == null || (Is = this.vDE.Is(map)) == null) {
            return null;
        }
        return EM.Is(Is2, (Number) Is);
    }
}
