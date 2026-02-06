package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Q9 implements Application.ActivityLifecycleCallbacks {
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityDestroyed(Activity activity) {
        WeakReference a;
        C8255OooO0o0.OooOOO0(activity, "activity");
        synchronized (R9.c) {
            try {
                if (!(R9.f4418b == null || (a = R9.a(R9.a, activity)) == null)) {
                    activity.getApplication().unregisterActivityLifecycleCallbacks(this);
                    R9.d.remove(a);
                    if (R9.d.isEmpty()) {
                        C8255OooO0o0.OooOO0o(R9.d(), "access$getTAG$p(...)");
                        Objects.toString(R9.f4418b);
                        Picasso c = R9.f4418b;
                        if (c != null) {
                            c.shutdown();
                        }
                        R9.f4418b = null;
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void onActivityPaused(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityResumed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
    }

    public final void onActivityStarted(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityStopped(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }
}
