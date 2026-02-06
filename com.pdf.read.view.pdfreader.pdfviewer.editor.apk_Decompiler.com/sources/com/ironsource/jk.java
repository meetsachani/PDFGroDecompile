package com.ironsource;

import com.ironsource.mh;
import java.util.UUID;
import org.json.JSONObject;

public class jk {
    static String a = "ManRewInst_";

    public static String a() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static String b() {
        return UUID.randomUUID().toString();
    }

    public static String a(zj zjVar) {
        return (zjVar.i() ? mh.e.Banner : zjVar.n() ? mh.e.RewardedVideo : mh.e.Interstitial).toString();
    }

    public static String a(JSONObject jSONObject) {
        if (!jSONObject.optBoolean("rewarded")) {
            return jSONObject.optString("name");
        }
        return a + jSONObject.optString("name");
    }
}
