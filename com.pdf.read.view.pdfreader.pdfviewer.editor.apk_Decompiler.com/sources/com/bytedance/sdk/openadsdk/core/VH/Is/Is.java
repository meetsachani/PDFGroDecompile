package com.bytedance.sdk.openadsdk.core.VH.Is;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

public class Is implements Application.ActivityLifecycleCallbacks {
    private static volatile Is Is;
    private final vDE vDE;

    private Is(Application application) {
        this.vDE = vDE.Is(application);
    }

    public static Is Is(Application application) {
        if (Is == null) {
            synchronized (Is.class) {
                try {
                    if (Is == null) {
                        Is = new Is(application);
                        application.registerActivityLifecycleCallbacks(Is);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public void onActivityDestroyed(Activity activity) {
    }

    public void onActivityPaused(Activity activity) {
    }

    public void onActivityPostResumed(Activity activity) {
    }

    public void onActivityResumed(Activity activity) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
        vDE vde = this.vDE;
        if (vde != null) {
            vde.Is(activity);
        }
    }

    public void onActivityStopped(Activity activity) {
        vDE vde = this.vDE;
        if (vde != null) {
            vde.vDE(activity);
        }
    }

    public String Is(String str, long j, int i) {
        vDE vde = this.vDE;
        if (vde != null) {
            return vde.Is(str, j, i);
        }
        return "null";
    }
}
