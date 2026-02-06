package com.bytedance.adsdk.Is.vDE.EM;

import java.util.HashMap;
import java.util.Map;

public enum Is implements eV {
    TRUE,
    FALSE,
    NULL;
    
    private static final Map<String, Is> EM = null;

    static {
        int i;
        EM = new HashMap(128);
        for (Is is : values()) {
            EM.put(is.name().toLowerCase(), is);
        }
    }

    public static Is Is(String str) {
        return EM.get(str.toLowerCase());
    }
}
