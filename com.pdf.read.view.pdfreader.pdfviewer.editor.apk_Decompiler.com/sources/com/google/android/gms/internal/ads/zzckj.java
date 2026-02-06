package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzbo;

public final class zzckj implements zzhgr {
    private final zzhha zza;

    private zzckj(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzckj zza(zzhha zzhha) {
        return new zzckj(zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzbo(((zzchl) this.zza).zza());
    }
}
