package com.google.android.gms.internal.ads;

import java.util.Set;

public final class zzdtd implements zzhgr {
    private final zzhha zza;

    private zzdtd(zzdsy zzdsy, zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
    }

    public static zzdtd zza(zzdsy zzdsy, zzhha zzhha, zzhha zzhha2) {
        return new zzdtd(zzdsy, zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set zze = zzdsy.zze((zzdti) this.zza.zzb(), zzffu.zzc());
        zzhgz.zzb(zze);
        return zze;
    }
}
