package com.ironsource.adqualitysdk.sdk;

public interface ISAdQualityInitListener {
    void adQualitySdkInitFailed(ISAdQualityInitError iSAdQualityInitError, String str);

    void adQualitySdkInitSuccess();
}
