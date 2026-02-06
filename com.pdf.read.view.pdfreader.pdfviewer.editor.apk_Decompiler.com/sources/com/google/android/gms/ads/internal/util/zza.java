package com.google.android.gms.ads.internal.util;

import java.util.Objects;

final class zza implements Runnable {
    final /* synthetic */ zzb zza;

    public zza(zzb zzb) {
        Objects.requireNonNull(zzb);
        this.zza = zzb;
    }

    public final void run() {
        zzb zzb = this.zza;
        zzb.zzb = Thread.currentThread();
        zzb.zza();
    }
}
