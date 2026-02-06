package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.Eq;
import com.bytedance.adsdk.Is.vDE.EM.eV;
import com.bytedance.adsdk.Is.vDE.vDE.Is;
import java.util.Map;
import org.json.JSONObject;

public class YWK implements Is {
    private final Eq Is;

    public YWK(Eq eq) {
        this.Is = eq;
    }

    public Object Is(Map<String, JSONObject> map) {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        return vDE();
    }

    public String vDE() {
        return this.Is.Is();
    }

    public eV Is() {
        return this.Is;
    }
}
