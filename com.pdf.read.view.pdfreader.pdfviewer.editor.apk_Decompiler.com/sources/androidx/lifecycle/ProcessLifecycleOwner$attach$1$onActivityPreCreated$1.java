package androidx.lifecycle;

import android.app.Activity;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ProcessLifecycleOwner$attach$1$onActivityPreCreated$1 extends EmptyActivityLifecycleCallbacks {
    final /* synthetic */ ProcessLifecycleOwner this$0;

    public ProcessLifecycleOwner$attach$1$onActivityPreCreated$1(ProcessLifecycleOwner processLifecycleOwner) {
        this.this$0 = processLifecycleOwner;
    }

    public void onActivityPostResumed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.this$0.activityResumed$lifecycle_process_release();
    }

    public void onActivityPostStarted(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.this$0.activityStarted$lifecycle_process_release();
    }
}
