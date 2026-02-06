package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzeli implements zzeln {
    final /* synthetic */ zzelj zza;

    public zzeli(zzelj zzelj) {
        Objects.requireNonNull(zzelj);
        this.zza = zzelj;
    }

    public final void zza() {
        synchronized (this.zza) {
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcra zzcra = (zzcra) obj;
        zzelj zzelj = this.zza;
        synchronized (zzelj) {
            zzelj.zzc = zzcra.zzm();
            zzcra.zzk();
        }
    }
}
