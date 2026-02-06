package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

public class m5 extends f5 {
    private final AppLovinAdLoadListener i;

    public m5(t tVar, AppLovinAdLoadListener appLovinAdLoadListener, k kVar) {
        this(tVar, appLovinAdLoadListener, "TaskFetchNextAd", kVar);
    }

    public w4 a(JSONObject jSONObject) {
        return new s5(jSONObject, this.g, this.i, this.a);
    }

    public String e() {
        return n0.a(this.a);
    }

    public String f() {
        return n0.b(this.a);
    }

    public m5(t tVar, AppLovinAdLoadListener appLovinAdLoadListener, String str, k kVar) {
        super(tVar, str, kVar);
        this.i = appLovinAdLoadListener;
    }

    public void a(int i2, String str) {
        super.a(i2, str);
        AppLovinAdLoadListener appLovinAdLoadListener = this.i;
        if (appLovinAdLoadListener instanceof g2) {
            ((g2) this.i).failedToReceiveAdV2(new AppLovinError(i2, str));
            return;
        }
        appLovinAdLoadListener.failedToReceiveAd(i2);
    }
}
