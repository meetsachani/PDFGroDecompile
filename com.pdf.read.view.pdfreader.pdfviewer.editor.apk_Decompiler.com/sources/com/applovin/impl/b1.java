package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

public class b1 {
    private final JSONObject a;

    public b1(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public Integer a() {
        return JsonUtils.getInteger(this.a, "dark_mode_toolbar_color", (Integer) null);
    }

    public String b() {
        return JsonUtils.getString(this.a, "digital_asset_link_url", (String) null);
    }

    public Boolean c() {
        return JsonUtils.getBoolean(this.a, "instant_apps_enabled", (Boolean) null);
    }

    public String d() {
        return JsonUtils.getString(this.a, "referrer", (String) null);
    }

    public Integer e() {
        return JsonUtils.getInteger(this.a, "session_url_relation", (Integer) null);
    }

    public Integer f() {
        return JsonUtils.getInteger(this.a, "share_state", (Integer) null);
    }

    public Boolean g() {
        return JsonUtils.getBoolean(this.a, "should_show_title", (Boolean) null);
    }

    public Integer h() {
        return JsonUtils.getInteger(this.a, "toolbar_color", (Integer) null);
    }

    public Boolean i() {
        return JsonUtils.getBoolean(this.a, "url_bar_hiding_enabled", (Boolean) null);
    }
}
