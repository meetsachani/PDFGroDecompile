package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import org.json.JSONObject;

public abstract class n5 extends f5 {
    private final AppLovinNativeAdLoadListener i;

    public n5(t tVar, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, k kVar) {
        super(tVar, str, kVar);
        this.i = appLovinNativeAdLoadListener;
    }

    public w4 a(JSONObject jSONObject) {
        return new u5(jSONObject, this.i, this.a);
    }

    public String e() {
        return n0.d(this.a);
    }

    public String f() {
        return n0.e(this.a);
    }

    public void a(int i2, String str) {
        super.a(i2, str);
        this.i.onNativeAdLoadFailed(new AppLovinError(i2, str));
    }
}
