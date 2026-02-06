package com.applovin.impl;

import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Collections;

public class m3 implements MaxAd {
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final MaxAdFormat f3364b;
    private final String c;

    public m3(String str, MaxAdFormat maxAdFormat, String str2) {
        this.a = str;
        this.f3364b = maxAdFormat;
        this.c = str2;
    }

    public String getAdReviewCreativeId() {
        return null;
    }

    public String getAdUnitId() {
        return this.a;
    }

    public String getAdValue(String str) {
        return null;
    }

    public String getCreativeId() {
        return null;
    }

    public String getDspId() {
        return null;
    }

    public String getDspName() {
        return null;
    }

    public MaxAdFormat getFormat() {
        return this.f3364b;
    }

    public MaxNativeAd getNativeAd() {
        return null;
    }

    public String getNetworkName() {
        return "";
    }

    public String getNetworkPlacement() {
        return null;
    }

    public String getPlacement() {
        return this.c;
    }

    public long getRequestLatencyMillis() {
        return 0;
    }

    public double getRevenue() {
        return 0.0d;
    }

    public String getRevenuePrecision() {
        return AdError.UNDEFINED_DOMAIN;
    }

    public AppLovinSdkUtils.Size getSize() {
        return getFormat().getSize();
    }

    public MaxAdWaterfallInfo getWaterfall() {
        return new MaxAdWaterfallInfoImpl((q2) null, "", "", 0, new ArrayList(), Collections.EMPTY_LIST, "");
    }

    public String toString() {
        return "MaxAd{adUnitId=" + this.a + ", format=" + this.f3364b + "}";
    }

    public String getAdValue(String str, String str2) {
        return null;
    }
}
