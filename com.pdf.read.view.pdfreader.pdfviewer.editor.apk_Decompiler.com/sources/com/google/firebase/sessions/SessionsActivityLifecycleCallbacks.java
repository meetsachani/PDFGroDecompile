package com.google.firebase.sessions;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SessionsActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    @NotNull
    public static final SessionsActivityLifecycleCallbacks INSTANCE = new SessionsActivityLifecycleCallbacks();
    private static boolean hasPendingForeground;
    @Nullable
    private static SessionLifecycleClient lifecycleClient;

    private SessionsActivityLifecycleCallbacks() {
    }

    public static /* synthetic */ void getHasPendingForeground$com_google_firebase_firebase_sessions$annotations() {
    }

    public final boolean getHasPendingForeground$com_google_firebase_firebase_sessions() {
        return hasPendingForeground;
    }

    @Nullable
    public final SessionLifecycleClient getLifecycleClient() {
        return lifecycleClient;
    }

    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityDestroyed(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityPaused(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        SessionLifecycleClient sessionLifecycleClient = lifecycleClient;
        if (sessionLifecycleClient != null) {
            sessionLifecycleClient.backgrounded();
        }
    }

    public void onActivityResumed(@NotNull Activity activity) {
        Unit unit;
        C8255OooO0o0.OooOOO0(activity, "activity");
        SessionLifecycleClient sessionLifecycleClient = lifecycleClient;
        if (sessionLifecycleClient != null) {
            sessionLifecycleClient.foregrounded();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            hasPendingForeground = true;
        }
    }

    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
    }

    public void onActivityStarted(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityStopped(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void setHasPendingForeground$com_google_firebase_firebase_sessions(boolean z) {
        hasPendingForeground = z;
    }

    public final void setLifecycleClient(@Nullable SessionLifecycleClient sessionLifecycleClient) {
        lifecycleClient = sessionLifecycleClient;
        if (sessionLifecycleClient != null && hasPendingForeground) {
            hasPendingForeground = false;
            sessionLifecycleClient.foregrounded();
        }
    }
}
