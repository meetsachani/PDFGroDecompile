package com.google.ads.mediation.applovin;

import com.applovin.sdk.AppLovinSdkUtils;

public class AppLovinSdkUtilsWrapper {
    public void runOnUiThread(Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(runnable);
    }
}
