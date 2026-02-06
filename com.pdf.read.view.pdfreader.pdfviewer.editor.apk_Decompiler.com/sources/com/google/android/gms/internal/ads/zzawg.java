package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

final class zzawg implements zzawl {
    final /* synthetic */ Activity zza;

    public zzawg(zzawm zzawm, Activity activity) {
        this.zza = activity;
    }

    public final void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityResumed(this.zza);
    }
}
