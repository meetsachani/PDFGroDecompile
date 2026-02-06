package com.facebook.appevents;

import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import org.jetbrains.annotations.NotNull;

public final class AppEventsManager {
    @NotNull
    public static final AppEventsManager INSTANCE = new Object();

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, com.facebook.internal.FetchedAppSettingsManager$FetchedAppSettingsCallback] */
    public static final void start() {
        Class<AppEventsManager> cls = AppEventsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                FetchedAppSettingsManager.getAppSettingsAsync(new Object());
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }
}
