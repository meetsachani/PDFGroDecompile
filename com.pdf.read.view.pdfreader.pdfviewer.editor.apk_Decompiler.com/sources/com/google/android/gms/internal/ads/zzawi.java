package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

final class zzawi implements zzawl {
    final /* synthetic */ Activity zza;

    public zzawi(zzawm zzawm, Activity activity) {
        this.zza = activity;
    }

    public final void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStopped(this.zza);
    }
}
