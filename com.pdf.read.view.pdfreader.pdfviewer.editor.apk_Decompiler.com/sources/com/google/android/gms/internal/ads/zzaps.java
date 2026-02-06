package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;

final class zzaps implements Executor {
    final /* synthetic */ Handler zza;

    public zzaps(zzapu zzapu, Handler handler) {
        this.zza = handler;
        Objects.requireNonNull(zzapu);
    }

    public final void execute(Runnable runnable) {
        this.zza.post(runnable);
    }
}
