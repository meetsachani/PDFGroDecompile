package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;

public final class zzep implements zzdj {
    public final long zza() {
        return System.currentTimeMillis();
    }

    public final long zzb() {
        return SystemClock.elapsedRealtime();
    }

    public final long zzc() {
        return System.nanoTime();
    }

    public final zzdt zzd(Looper looper, @Nullable Handler.Callback callback) {
        return new zzes(new Handler(looper, callback));
    }
}
