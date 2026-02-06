package com.google.android.gms.internal.ads;

abstract class zzagf {
    protected final zzafb zza;

    public zzagf(zzafb zzafb) {
        this.zza = zzafb;
    }

    public abstract boolean zza(zzen zzen) throws zzaz;

    public abstract boolean zzb(zzen zzen, long j) throws zzaz;

    public final boolean zzf(zzen zzen, long j) throws zzaz {
        return zza(zzen) && zzb(zzen, j);
    }
}
