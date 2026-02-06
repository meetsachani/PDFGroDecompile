package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;

final class zzawk implements zzawl {
    final /* synthetic */ Activity zza;

    public zzawk(zzawm zzawm, Activity activity) {
        this.zza = activity;
    }

    public final void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityDestroyed(this.zza);
    }
}
