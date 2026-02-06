package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzblz implements Runnable {
    final /* synthetic */ zzbmc zza;

    public zzblz(zzbmc zzbmc) {
        Objects.requireNonNull(zzbmc);
        this.zza = zzbmc;
    }

    public final void run() {
        zzbmc.zzc(this.zza);
    }
}
