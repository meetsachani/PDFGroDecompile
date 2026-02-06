package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

final class zzgem extends zzgdv {
    final /* synthetic */ zzgeo zza;
    private final zzgct zzb;

    public zzgem(zzgeo zzgeo, zzgct zzgct) {
        Objects.requireNonNull(zzgeo);
        this.zza = zzgeo;
        this.zzb = zzgct;
    }

    public final /* bridge */ /* synthetic */ Object zza() throws Exception {
        zzgct zzgct = this.zzb;
        C5537OooOoOO zza2 = zzgct.zza();
        zzfvp.zzd(zza2, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgct);
        return zza2;
    }

    public final String zzb() {
        return this.zzb.toString();
    }

    public final void zzd(Throwable th) {
        this.zza.zzd(th);
    }

    public final /* synthetic */ void zze(Object obj) {
        this.zza.zzn((C5537OooOoOO) obj);
    }

    public final boolean zzg() {
        return this.zza.isDone();
    }
}
