package com.google.android.gms.internal.ads;

public final class zzdow implements zzhgr {
    private final zzhha zza;

    private zzdow(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzdow zza(zzhha zzhha) {
        return new zzdow(zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return ((zzcvp) this.zza).zzc().zzo.zza == 3 ? "rewarded_interstitial" : "rewarded";
    }
}
