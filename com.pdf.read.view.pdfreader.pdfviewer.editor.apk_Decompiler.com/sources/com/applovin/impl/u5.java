package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.mbridge.msdk.foundation.entity.b;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONArray;
import org.json.JSONObject;

public class u5 extends w4 {
    private final JSONObject g;
    private final AppLovinNativeAdLoadListener h;

    public u5(JSONObject jSONObject, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, k kVar) {
        super("TaskProcessNativeAdResponse", kVar);
        this.g = jSONObject;
        this.h = appLovinNativeAdLoadListener;
    }

    public void run() {
        JSONArray OooO = C3038OoooO.OooO(this.g, b.JSON_KEY_ADS);
        if (OooO.length() > 0) {
            if (o.a()) {
                this.c.a(this.f3570b, "Processing ad...");
            }
            this.a.q0().a((w4) new com.applovin.impl.sdk.nativeAd.b(JsonUtils.getJSONObject(OooO, 0, new JSONObject()), this.g, this.h, this.a));
            return;
        }
        if (o.a()) {
            this.c.k(this.f3570b, "No ads were returned from the server");
        }
        a7.a("native_native", MaxAdFormat.NATIVE, this.g, this.a);
        this.h.onNativeAdLoadFailed(AppLovinError.NO_FILL);
    }
}
