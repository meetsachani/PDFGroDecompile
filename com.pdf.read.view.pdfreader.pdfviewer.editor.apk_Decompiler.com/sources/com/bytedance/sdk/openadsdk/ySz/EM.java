package com.bytedance.sdk.openadsdk.ySz;

import com.ironsource.z8;

public enum EM {
    TYPE_2G("2g"),
    TYPE_3G(z8.a),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI(z8.f5374b),
    TYPE_MOBILE("mobile"),
    TYPE_UNKNOWN("unknown");
    
    private String Da;

    private EM(String str) {
        this.Da = str;
    }

    public String toString() {
        return this.Da;
    }
}
