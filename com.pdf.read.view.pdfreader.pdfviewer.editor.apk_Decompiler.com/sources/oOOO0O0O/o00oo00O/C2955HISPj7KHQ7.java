package oOOO0O0O.o00oO00O;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Deque;
import java.util.Locale;

/* renamed from: oOOO0O0O.o00oO00O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2955HISPj7KHQ7 implements Application.ActivityLifecycleCallbacks {
    public final SimpleDateFormat o0000OO = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    public int o0000OO0 = 0;

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getClass() != C2956Wja3o2vx62.config.getErrorActivityClass()) {
            C2956Wja3o2vx62.lastActivityCreated = new WeakReference(activity);
            C2956Wja3o2vx62.lastActivityCreatedTimestamp = new Date().getTime();
        }
        if (C2956Wja3o2vx62.config.isTrackActivities()) {
            Deque Wja3o2vx62 = C2956Wja3o2vx62.activityLog;
            Wja3o2vx62.add(this.o0000OO.format(new Date()) + ": " + activity.getClass().getSimpleName() + " created\n");
        }
    }

    public final void onActivityDestroyed(Activity activity) {
        if (C2956Wja3o2vx62.config.isTrackActivities()) {
            Deque Wja3o2vx62 = C2956Wja3o2vx62.activityLog;
            Wja3o2vx62.add(this.o0000OO.format(new Date()) + ": " + activity.getClass().getSimpleName() + " destroyed\n");
        }
    }

    public final void onActivityPaused(Activity activity) {
        if (C2956Wja3o2vx62.config.isTrackActivities()) {
            Deque Wja3o2vx62 = C2956Wja3o2vx62.activityLog;
            Wja3o2vx62.add(this.o0000OO.format(new Date()) + ": " + activity.getClass().getSimpleName() + " paused\n");
        }
    }

    public final void onActivityResumed(Activity activity) {
        if (C2956Wja3o2vx62.config.isTrackActivities()) {
            Deque Wja3o2vx62 = C2956Wja3o2vx62.activityLog;
            Wja3o2vx62.add(this.o0000OO.format(new Date()) + ": " + activity.getClass().getSimpleName() + " resumed\n");
        }
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public final void onActivityStarted(Activity activity) {
        boolean z = true;
        int i = this.o0000OO0 + 1;
        this.o0000OO0 = i;
        if (i != 0) {
            z = false;
        }
        C2956Wja3o2vx62.isInBackground = z;
    }

    public final void onActivityStopped(Activity activity) {
        boolean z = true;
        int i = this.o0000OO0 - 1;
        this.o0000OO0 = i;
        if (i != 0) {
            z = false;
        }
        C2956Wja3o2vx62.isInBackground = z;
    }
}
