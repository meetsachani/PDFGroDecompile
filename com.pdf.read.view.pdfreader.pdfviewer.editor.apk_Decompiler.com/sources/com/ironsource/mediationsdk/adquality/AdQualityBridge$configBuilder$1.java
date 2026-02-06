package com.ironsource.mediationsdk.adquality;

import com.ironsource.ac;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class AdQualityBridge$configBuilder$1 implements ISAdQualityInitListener {
    public void adQualitySdkInitFailed(@NotNull ISAdQualityInitError iSAdQualityInitError, @NotNull String str) {
        C8255OooO0o0.OooOOO0(iSAdQualityInitError, "isAdQualityInitError");
        C8255OooO0o0.OooOOO0(str, "message");
        ac acVar = ac.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT;
        if (iSAdQualityInitError == ISAdQualityInitError.AD_QUALITY_ALREADY_INITIALIZED) {
            acVar = ac.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT;
        }
        AdQualityBridge.Companion.logEvent(acVar, Integer.valueOf(iSAdQualityInitError.getValue()), str);
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, "Ad Quality failed to initialize: ".concat(str), 3);
    }

    public void adQualitySdkInitSuccess() {
        AdQualityBridge.Companion.logEvent$default(AdQualityBridge.Companion, ac.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT, (Integer) null, (String) null, 6, (Object) null);
    }
}
