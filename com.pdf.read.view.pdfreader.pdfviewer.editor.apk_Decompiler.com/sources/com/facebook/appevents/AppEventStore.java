package com.facebook.appevents;

import com.facebook.appevents.internal.AppEventUtility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class AppEventStore {
    @NotNull
    public static final AppEventStore INSTANCE = new Object();
    private static final String TAG = "com.facebook.appevents.AppEventStore";

    public static final synchronized void persistEvents(@NotNull AccessTokenAppIdPair accessTokenAppIdPair, @NotNull SessionEventsState sessionEventsState) {
        synchronized (AppEventStore.class) {
            if (!CrashShieldHandler.isObjectCrashing(AppEventStore.class)) {
                try {
                    C8255OooO0o0.OooOOO0(accessTokenAppIdPair, "accessTokenAppIdPair");
                    C8255OooO0o0.OooOOO0(sessionEventsState, "appEvents");
                    AppEventUtility.assertIsNotMainThread();
                    PersistedEvents readAndClearStore = AppEventDiskStore.readAndClearStore();
                    readAndClearStore.addEvents(accessTokenAppIdPair, sessionEventsState.getEventsToPersist());
                    AppEventDiskStore.saveEventsToDisk$facebook_core_release(readAndClearStore);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, AppEventStore.class);
                }
            }
        }
    }

    public static final synchronized void persistEvents(@NotNull AppEventCollection appEventCollection) {
        synchronized (AppEventStore.class) {
            if (!CrashShieldHandler.isObjectCrashing(AppEventStore.class)) {
                try {
                    C8255OooO0o0.OooOOO0(appEventCollection, "eventsToPersist");
                    AppEventUtility.assertIsNotMainThread();
                    PersistedEvents readAndClearStore = AppEventDiskStore.readAndClearStore();
                    for (AccessTokenAppIdPair next : appEventCollection.keySet()) {
                        SessionEventsState sessionEventsState = appEventCollection.get(next);
                        if (sessionEventsState != null) {
                            readAndClearStore.addEvents(next, sessionEventsState.getEventsToPersist());
                        } else {
                            throw new IllegalStateException("Required value was null.".toString());
                        }
                    }
                    AppEventDiskStore.saveEventsToDisk$facebook_core_release(readAndClearStore);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, AppEventStore.class);
                }
            }
        }
    }
}
