package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzaqj {
    @Nullable
    public final Object zza;
    @Nullable
    public final zzapm zzb;
    @Nullable
    public final zzaqm zzc;
    public boolean zzd;

    private zzaqj(zzaqm zzaqm) {
        this.zzd = false;
        this.zza = null;
        this.zzb = null;
        this.zzc = zzaqm;
    }

    public static zzaqj zza(zzaqm zzaqm) {
        return new zzaqj(zzaqm);
    }

    public static zzaqj zzb(@Nullable Object obj, @Nullable zzapm zzapm) {
        return new zzaqj(obj, zzapm);
    }

    public final boolean zzc() {
        return this.zzc == null;
    }

    private zzaqj(@Nullable Object obj, @Nullable zzapm zzapm) {
        this.zzd = false;
        this.zza = obj;
        this.zzb = zzapm;
        this.zzc = null;
    }
}
