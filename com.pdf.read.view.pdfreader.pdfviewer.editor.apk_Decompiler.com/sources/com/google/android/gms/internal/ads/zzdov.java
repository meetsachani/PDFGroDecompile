package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbcj;

public final class zzdov implements zzhgr {
    private final zzhha zza;

    private zzdov(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzdov zza(zzhha zzhha) {
        return new zzdov(zzhha);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbcj.zza.C0095zza zza2 = ((zzcvp) this.zza).zzc().zzo.zza == 3 ? zzbcj.zza.C0095zza.REWARDED_INTERSTITIAL : zzbcj.zza.C0095zza.REWARD_BASED_VIDEO_AD;
        zzhgz.zzb(zza2);
        return zza2;
    }
}
