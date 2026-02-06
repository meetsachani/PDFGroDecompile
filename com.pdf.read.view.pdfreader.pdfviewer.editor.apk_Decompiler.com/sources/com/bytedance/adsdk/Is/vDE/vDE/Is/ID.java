package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.Eq;
import com.bytedance.adsdk.Is.vDE.eV.Is.Da;
import java.util.Map;
import org.json.JSONObject;

public class ID extends uQ {
    private static final ThreadLocal<StringBuilder> EM = new ThreadLocal<StringBuilder>() {
        /* renamed from: Is */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public ID() {
        super(Eq.PLUS);
    }

    public Object Is(Map<String, JSONObject> map) {
        Object Is;
        Object Is2 = this.Is.Is(map);
        if (Is2 == null || (Is = this.vDE.Is(map)) == null) {
            return null;
        }
        if (!(Is2 instanceof String) && !(Is instanceof String)) {
            return Da.Is((Number) Is2, (Number) Is);
        }
        StringBuilder sb = EM.get();
        sb.append(Is2);
        sb.append(Is);
        String sb2 = sb.toString();
        sb.setLength(0);
        return sb2;
    }
}
