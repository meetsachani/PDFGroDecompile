package com.bytedance.adsdk.vDE;

import java.util.Map;

public class ySz {
    private final Map<String, String> Is;
    private boolean vDE;

    public String Is(String str) {
        return str;
    }

    public final String vDE(String str, String str2) {
        if (this.vDE && this.Is.containsKey(str2)) {
            return this.Is.get(str2);
        }
        String Is2 = Is(str, str2);
        if (this.vDE) {
            this.Is.put(str2, Is2);
        }
        return Is2;
    }

    public String Is(String str, String str2) {
        return Is(str2);
    }
}
