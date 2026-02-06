package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import java.util.HashMap;
import java.util.Map;

public class l5 extends n5 {
    private final j j;

    public l5(j jVar, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, k kVar) {
        super(t.a("adtoken_zone"), "TaskFetchNativeTokenAd", appLovinNativeAdLoadListener, kVar);
        this.j = jVar;
    }

    public Map h() {
        HashMap hashMap = new HashMap(2);
        hashMap.put("adtoken", this.j.b());
        hashMap.put("adtoken_prefix", this.j.d());
        return hashMap;
    }
}
