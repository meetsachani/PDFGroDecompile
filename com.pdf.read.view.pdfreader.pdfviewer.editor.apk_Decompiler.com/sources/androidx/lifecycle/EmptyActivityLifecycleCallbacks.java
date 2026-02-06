package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class EmptyActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityDestroyed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityPaused(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityResumed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityStopped(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }
}
