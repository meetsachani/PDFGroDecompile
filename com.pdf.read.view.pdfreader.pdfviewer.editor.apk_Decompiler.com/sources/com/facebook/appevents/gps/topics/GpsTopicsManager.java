package com.facebook.appevents.gps.topics;

import com.facebook.FacebookSdk;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import kotlin.collections.EmptyList;
import oOOO0O0O.eyd3OXAZgV.Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class GpsTopicsManager {
    @NotNull
    public static final GpsTopicsManager INSTANCE = new Object();
    private static final boolean RECORD_OBSERVATION = true;
    @NotNull
    private static final String TAG;
    @NotNull
    private static final C8218SJowARcXwM executor$delegate = HISPj7KHQ7.Wja3o2vx62(GpsTopicsManager$executor$2.INSTANCE);
    @NotNull
    private static final AtomicBoolean isTopicsObservationEnabled = new AtomicBoolean(false);

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, com.facebook.appevents.gps.topics.GpsTopicsManager] */
    static {
        String cls = GpsTopicsManager.class.toString();
        C8255OooO0o0.OooOO0o(cls, "GpsTopicsManager::class.java.toString()");
        TAG = cls;
    }

    public static final /* synthetic */ String access$getTAG$p() {
        Class<GpsTopicsManager> cls = GpsTopicsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return TAG;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final List access$processObservedTopics(GpsTopicsManager gpsTopicsManager, Wja3o2vx62 wja3o2vx62) {
        Class<GpsTopicsManager> cls = GpsTopicsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            gpsTopicsManager.getClass();
            if (!CrashShieldHandler.isObjectCrashing(gpsTopicsManager)) {
                throw null;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
        return null;
    }

    public static final void enableTopicsObservation() {
        Class<GpsTopicsManager> cls = GpsTopicsManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                isTopicsObservationEnabled.set(true);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @NotNull
    public static final CompletableFuture<List<TopicData>> getTopics() {
        CompletableFuture<List<TopicData>> completableFuture;
        Class<GpsTopicsManager> cls = GpsTopicsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            if (!shouldObserveTopics()) {
                CompletableFuture<List<TopicData>> completedFuture = CompletableFuture.completedFuture(EmptyList.INSTANCE);
                C8255OooO0o0.OooOO0o(completedFuture, "completedFuture(emptyList())");
                return completedFuture;
            }
            completableFuture = new CompletableFuture<>();
            FacebookSdk.getApplicationContext();
            throw new RuntimeException("Stub!");
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final boolean shouldObserveTopics() {
        Class<GpsTopicsManager> cls = GpsTopicsManager.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return false;
        }
        try {
            return isTopicsObservationEnabled.get();
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return false;
        }
    }
}
