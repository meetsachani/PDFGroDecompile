package com.bytedance.adsdk.ugeno.EM.Is;

import java.util.HashMap;
import java.util.Map;

public class Is {
    private volatile Map<String, Eq> Is = new HashMap();

    public Eq Is(String str) {
        if (this.Is.containsKey(str) && this.Is.get(str) != null) {
            return this.Is.get(str);
        }
        vDE vde = new vDE();
        this.Is.put(str, vde);
        return vde;
    }

    public void Is(String str, Eq eq) {
        if (!this.Is.containsKey(str) || this.Is.get(str) == null) {
            this.Is.put(str, eq);
        }
    }
}
