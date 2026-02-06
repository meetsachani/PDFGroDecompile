package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;

final class zzgen extends zzgdv {
    final /* synthetic */ zzgeo zza;
    private final Callable zzb;

    public zzgen(zzgeo zzgeo, Callable callable) {
        Objects.requireNonNull(zzgeo);
        this.zza = zzgeo;
        callable.getClass();
        this.zzb = callable;
    }

    public final Object zza() throws Exception {
        return this.zzb.call();
    }

    public final String zzb() {
        return this.zzb.toString();
    }

    public final void zzd(Throwable th) {
        this.zza.zzd(th);
    }

    public final void zze(Object obj) {
        this.zza.zzc(obj);
    }

    public final boolean zzg() {
        return this.zza.isDone();
    }
}
