package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzfgp implements zzgdj {
    final /* synthetic */ zzfgg zza;
    final /* synthetic */ zzfgq zzb;

    public zzfgp(zzfgq zzfgq, zzfgg zzfgg) {
        this.zza = zzfgg;
        Objects.requireNonNull(zzfgq);
        this.zzb = zzfgq;
    }

    public final void zza(Throwable th) {
        this.zzb.zza.zzd.zzb(this.zza, th);
    }

    public final void zzb(Object obj) {
        this.zzb.zza.zzd.zzd(this.zza);
    }
}
