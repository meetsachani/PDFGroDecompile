package com.facebook.internal.instrument;

import com.facebook.FacebookSdk;
import com.facebook.internal.FeatureManager;
import oOOO0O0O.o00OOO.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class InstrumentManager {
    @NotNull
    public static final InstrumentManager INSTANCE = new Object();

    public static final void start() {
        if (FacebookSdk.getAutoLogAppEventsEnabled()) {
            FeatureManager.checkFeature(FeatureManager.Feature.CrashReport, new eyd3OXAZgV(27));
            FeatureManager.checkFeature(FeatureManager.Feature.ErrorReport, new eyd3OXAZgV(28));
            FeatureManager.checkFeature(FeatureManager.Feature.AnrReport, new eyd3OXAZgV(29));
        }
    }
}
