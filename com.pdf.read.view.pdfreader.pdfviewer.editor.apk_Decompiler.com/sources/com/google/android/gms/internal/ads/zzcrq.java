package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzcrq {
    private final zzfcn zza;
    private final zzfca zzb;
    private final String zzc;

    public zzcrq(zzfcn zzfcn, zzfca zzfca, @Nullable String str) {
        this.zza = zzfcn;
        this.zzb = zzfca;
        this.zzc = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public final zzfca zza() {
        return this.zzb;
    }

    public final zzfcd zzb() {
        return this.zza.zzb.zzb;
    }

    public final zzfcn zzc() {
        return this.zza;
    }

    public final String zzd() {
        return this.zzc;
    }
}
