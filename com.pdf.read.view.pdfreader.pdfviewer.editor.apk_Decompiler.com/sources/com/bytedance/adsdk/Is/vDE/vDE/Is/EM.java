package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.Eq;
import com.bytedance.adsdk.Is.vDE.eV.Is.vDE;
import java.util.Map;
import org.json.JSONObject;

public class EM extends uQ {
    public EM() {
        super(Eq.EQ);
    }

    public Object Is(Map<String, JSONObject> map) {
        Object Is = this.Is.Is(map);
        Object Is2 = this.vDE.Is(map);
        return (Is == null && Is2 == null) ? Boolean.TRUE : (Is != null || Is2 == null) ? (Is == null || Is2 != null) ? (!(Is instanceof Number) || !(Is2 instanceof Number)) ? Boolean.valueOf(Is.equals(Is2)) : Boolean.valueOf(vDE.Is((Number) Is, (Number) Is2)) : Boolean.FALSE : Boolean.FALSE;
    }
}
