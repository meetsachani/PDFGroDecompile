package com.bytedance.adsdk.Is.vDE.vDE.Is;

import com.bytedance.adsdk.Is.vDE.EM.eV;
import com.bytedance.adsdk.Is.vDE.EM.rJU;
import com.bytedance.adsdk.Is.vDE.vDE.Is;
import java.util.Map;
import org.json.JSONObject;

public class sWS implements Is {
    private Number Is;

    public sWS(String str) {
        if (str.indexOf(46) >= 0) {
            Float valueOf = Float.valueOf(str);
            this.Is = valueOf;
            if (Float.isInfinite(valueOf.floatValue())) {
                this.Is = Double.valueOf(str);
                return;
            }
            return;
        }
        try {
            this.Is = Integer.valueOf(str);
        } catch (NumberFormatException unused) {
            this.Is = Long.valueOf(str);
        }
    }

    public Object Is(Map<String, JSONObject> map) {
        return this.Is;
    }

    public String toString() {
        return vDE();
    }

    public String vDE() {
        return this.Is.toString();
    }

    public eV Is() {
        return rJU.NUMBER;
    }
}
