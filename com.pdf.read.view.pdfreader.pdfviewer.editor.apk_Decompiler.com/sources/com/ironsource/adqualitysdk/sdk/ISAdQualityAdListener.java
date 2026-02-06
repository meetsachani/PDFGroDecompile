package com.ironsource.adqualitysdk.sdk;

public interface ISAdQualityAdListener {
    void adClosed(String str, ISAdQualityAdType iSAdQualityAdType);

    void adDisplayed(String str, ISAdQualityAdType iSAdQualityAdType);
}
