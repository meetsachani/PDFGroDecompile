package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzcqs {
    private final zzcyv zza;
    @Nullable
    private final zzdbb zzb;

    public zzcqs(zzcyv zzcyv, @Nullable zzdbb zzdbb) {
        this.zza = zzcyv;
        this.zzb = zzdbb;
    }

    public final zzcyv zza() {
        return this.zza;
    }

    @Nullable
    public final zzdbb zzb() {
        return this.zzb;
    }

    public final zzddv zzc() {
        zzdbb zzdbb = this.zzb;
        return zzdbb != null ? new zzddv(zzdbb, zzcaf.zzg) : new zzddv(new zzcqr(this), zzcaf.zzg);
    }
}
