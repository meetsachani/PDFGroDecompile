package com.facebook.internal;

import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppGateKeepersManager;

public final class FeatureManager$checkFeature$1 implements FetchedAppGateKeepersManager.Callback {
    public final /* synthetic */ FeatureManager.Callback HISPj7KHQ7;
    public final /* synthetic */ FeatureManager.Feature Wja3o2vx62;

    public FeatureManager$checkFeature$1(FeatureManager.Feature feature, FeatureManager.Callback callback) {
        this.HISPj7KHQ7 = callback;
        this.Wja3o2vx62 = feature;
    }

    public void onCompleted() {
        this.HISPj7KHQ7.onCompleted(FeatureManager.isEnabled(this.Wja3o2vx62));
    }
}
