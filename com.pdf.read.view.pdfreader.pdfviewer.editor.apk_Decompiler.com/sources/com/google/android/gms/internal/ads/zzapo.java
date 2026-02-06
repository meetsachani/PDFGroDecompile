package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzapo implements Runnable {
    final /* synthetic */ zzaqd zza;
    final /* synthetic */ zzapp zzb;

    public zzapo(zzapp zzapp, zzaqd zzaqd) {
        this.zza = zzaqd;
        Objects.requireNonNull(zzapp);
        this.zzb = zzapp;
    }

    public final void run() {
        try {
            this.zzb.zzc.put(this.zza);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
