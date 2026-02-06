package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import java.util.Objects;

final class zzazm implements zzazp {
    final /* synthetic */ Activity zza;

    public zzazm(zzazq zzazq, Activity activity) {
        this.zza = activity;
        Objects.requireNonNull(zzazq);
    }

    public final void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        activityLifecycleCallbacks.onActivityStopped(this.zza);
    }
}
