package com.facebook.appevents.suggestedevents;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import com.facebook.FacebookSdk;
import com.facebook.appevents.Wja3o2vx62;
import com.facebook.appevents.internal.ActivityLifecycleTracker;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

public final class SuggestedEventsManager {
    @NotNull
    private static final String ELIGIBLE_EVENTS_KEY = "eligible_for_prediction_events";
    @NotNull
    public static final SuggestedEventsManager INSTANCE = new Object();
    @NotNull
    private static final String PRODUCTION_EVENTS_KEY = "production_events";
    @NotNull
    private static final Set<String> eligibleEvents = new LinkedHashSet();
    @NotNull
    private static final AtomicBoolean enabled = new AtomicBoolean(false);
    @NotNull
    private static final Set<String> productionEvents = new LinkedHashSet();

    public static void HISPj7KHQ7() {
        Class<SuggestedEventsManager> cls = SuggestedEventsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                AtomicBoolean atomicBoolean = enabled;
                if (!atomicBoolean.get()) {
                    atomicBoolean.set(true);
                    INSTANCE.Wja3o2vx62();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public static final synchronized void enable() {
        synchronized (SuggestedEventsManager.class) {
            if (!CrashShieldHandler.isObjectCrashing(SuggestedEventsManager.class)) {
                try {
                    FacebookSdk.getExecutor().execute(new Wja3o2vx62(18));
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, SuggestedEventsManager.class);
                }
            }
        }
    }

    public static final boolean isEligibleEvents$facebook_core_release(@NotNull String str) {
        Class<SuggestedEventsManager> cls = SuggestedEventsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            C8255OooO0o0.OooOOO0(str, NotificationCompat.CATEGORY_EVENT);
            return eligibleEvents.contains(str);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean isEnabled() {
        Class<SuggestedEventsManager> cls = SuggestedEventsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            return enabled.get();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final boolean isProductionEvents$facebook_core_release(@NotNull String str) {
        Class<SuggestedEventsManager> cls = SuggestedEventsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            C8255OooO0o0.OooOOO0(str, NotificationCompat.CATEGORY_EVENT);
            return productionEvents.contains(str);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }

    public static final void trackActivity(@NotNull Activity activity) {
        Class<SuggestedEventsManager> cls = SuggestedEventsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(activity, "activity");
                try {
                    if (enabled.get() && FeatureExtractor.isInitialized()) {
                        if (productionEvents.isEmpty()) {
                            if (!eligibleEvents.isEmpty()) {
                            }
                        }
                        ViewObserver.Companion.startTrackingActivity(activity);
                        return;
                    }
                    ViewObserver.Companion.stopTrackingActivity(activity);
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public final void Wja3o2vx62() {
        String suggestedEventsSetting;
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                FetchedAppSettings queryAppSettings = FetchedAppSettingsManager.queryAppSettings(FacebookSdk.getApplicationId(), false);
                if (queryAppSettings != null && (suggestedEventsSetting = queryAppSettings.getSuggestedEventsSetting()) != null) {
                    populateEventsFromRawJsonString$facebook_core_release(suggestedEventsSetting);
                    if (!(!productionEvents.isEmpty())) {
                        if (!(!eligibleEvents.isEmpty())) {
                            return;
                        }
                    }
                    File ruleFile = ModelManager.getRuleFile(ModelManager.Task.MTML_APP_EVENT_PREDICTION);
                    if (ruleFile != null) {
                        FeatureExtractor.initialize(ruleFile);
                        Activity currentActivity = ActivityLifecycleTracker.getCurrentActivity();
                        if (currentActivity != null) {
                            trackActivity(currentActivity);
                        }
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void populateEventsFromRawJsonString$facebook_core_release(@Nullable String str) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(PRODUCTION_EVENTS_KEY)) {
                    JSONArray jSONArray = jSONObject.getJSONArray(PRODUCTION_EVENTS_KEY);
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        Set<String> set = productionEvents;
                        String string = jSONArray.getString(i);
                        C8255OooO0o0.OooOO0o(string, "jsonArray.getString(i)");
                        set.add(string);
                    }
                }
                if (jSONObject.has(ELIGIBLE_EVENTS_KEY)) {
                    JSONArray jSONArray2 = jSONObject.getJSONArray(ELIGIBLE_EVENTS_KEY);
                    int length2 = jSONArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        Set<String> set2 = eligibleEvents;
                        String string2 = jSONArray2.getString(i2);
                        C8255OooO0o0.OooOO0o(string2, "jsonArray.getString(i)");
                        set2.add(string2);
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
