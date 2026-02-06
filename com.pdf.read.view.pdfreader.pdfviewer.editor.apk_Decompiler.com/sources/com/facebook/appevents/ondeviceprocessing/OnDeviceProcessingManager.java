package com.facebook.appevents.ondeviceprocessing;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.internal.Utility;
import com.facebook.internal.cWbN6pumKk;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.Set;
import oOOO0O0O.o0O0oo.C3942HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OnDeviceProcessingManager {
    @NotNull
    private static final Set<String> ALLOWED_IMPLICIT_EVENTS = C8179OooO0oO.o00000O0(new String[]{AppEventsConstants.EVENT_NAME_PURCHASED, AppEventsConstants.EVENT_NAME_START_TRIAL, AppEventsConstants.EVENT_NAME_SUBSCRIBE});
    @NotNull
    public static final OnDeviceProcessingManager INSTANCE = new Object();

    public static final boolean isOnDeviceProcessingEnabled() {
        Class<OnDeviceProcessingManager> cls = OnDeviceProcessingManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            return !FacebookSdk.getLimitEventAndDataUsage(FacebookSdk.getApplicationContext()) && !Utility.isDataProcessingRestricted() && RemoteServiceWrapper.isServiceAvailable();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final void sendCustomEventAsync(@NotNull String str, @NotNull AppEvent appEvent) {
        OnDeviceProcessingManager onDeviceProcessingManager;
        Class<OnDeviceProcessingManager> cls = OnDeviceProcessingManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(str, "applicationId");
                C8255OooO0o0.OooOOO0(appEvent, NotificationCompat.CATEGORY_EVENT);
                onDeviceProcessingManager = INSTANCE;
                onDeviceProcessingManager.getClass();
                if (!CrashShieldHandler.isObjectCrashing(onDeviceProcessingManager)) {
                    boolean z = appEvent.isImplicit() && ALLOWED_IMPLICIT_EVENTS.contains(appEvent.getName());
                    if ((!appEvent.isImplicit()) || z) {
                        FacebookSdk.getExecutor().execute(new C3942HISPj7KHQ7(str, appEvent, 1));
                    }
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final void sendInstallEventAsync(@Nullable String str, @Nullable String str2) {
        Class<OnDeviceProcessingManager> cls = OnDeviceProcessingManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                Context applicationContext = FacebookSdk.getApplicationContext();
                if (applicationContext != null && str != null && str2 != null) {
                    FacebookSdk.getExecutor().execute(new cWbN6pumKk(applicationContext, str2, str, 2));
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }
}
