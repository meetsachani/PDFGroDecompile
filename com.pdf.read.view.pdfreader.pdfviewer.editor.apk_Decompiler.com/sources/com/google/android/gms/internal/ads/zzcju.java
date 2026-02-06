package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zza;

public final class zzcju implements zzhgr {
    private final zzcjt zza;

    private zzcju(zzcjt zzcjt) {
        this.zza = zzcjt;
    }

    public static zza zzc(zzcjt zzcjt) {
        return new zza(new zzccy(), new zzcbt());
    }

    public static zzcju zzd(zzcjt zzcjt) {
        return new zzcju(zzcjt);
    }

    public final zza zza() {
        return zzc(this.zza);
    }

    public final /* synthetic */ Object zzb() {
        return zzc(this.zza);
    }
}
