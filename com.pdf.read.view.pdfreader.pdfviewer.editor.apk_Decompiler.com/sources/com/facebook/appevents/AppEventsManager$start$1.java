package com.facebook.appevents;

import com.facebook.OyIbF7L6XB;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import org.jetbrains.annotations.Nullable;

public final class AppEventsManager$start$1 implements FetchedAppSettingsManager.FetchedAppSettingsCallback {
    public void onError() {
    }

    public void onSuccess(@Nullable FetchedAppSettings fetchedAppSettings) {
        FeatureManager.checkFeature(FeatureManager.Feature.AAM, new OyIbF7L6XB(6));
        FeatureManager.checkFeature(FeatureManager.Feature.RestrictiveDataFiltering, new OyIbF7L6XB(19));
        FeatureManager.checkFeature(FeatureManager.Feature.PrivacyProtection, new OyIbF7L6XB(20));
        FeatureManager.checkFeature(FeatureManager.Feature.EventDeactivation, new OyIbF7L6XB(21));
        FeatureManager.checkFeature(FeatureManager.Feature.BannedParamFiltering, new OyIbF7L6XB(7));
        FeatureManager.checkFeature(FeatureManager.Feature.IapLogging, new OyIbF7L6XB(8));
        FeatureManager.checkFeature(FeatureManager.Feature.StdParamEnforcement, new OyIbF7L6XB(9));
        FeatureManager.checkFeature(FeatureManager.Feature.ProtectedMode, new OyIbF7L6XB(10));
        FeatureManager.checkFeature(FeatureManager.Feature.MACARuleMatching, new OyIbF7L6XB(11));
        FeatureManager.checkFeature(FeatureManager.Feature.BlocklistEvents, new OyIbF7L6XB(12));
        FeatureManager.checkFeature(FeatureManager.Feature.FilterRedactedEvents, new OyIbF7L6XB(13));
        FeatureManager.checkFeature(FeatureManager.Feature.FilterSensitiveParams, new OyIbF7L6XB(14));
        FeatureManager.checkFeature(FeatureManager.Feature.CloudBridge, new OyIbF7L6XB(15));
        FeatureManager.checkFeature(FeatureManager.Feature.GPSARATriggers, new OyIbF7L6XB(16));
        FeatureManager.checkFeature(FeatureManager.Feature.GPSPACAProcessing, new OyIbF7L6XB(17));
        FeatureManager.checkFeature(FeatureManager.Feature.GPSTopicsObservation, new OyIbF7L6XB(18));
    }
}
