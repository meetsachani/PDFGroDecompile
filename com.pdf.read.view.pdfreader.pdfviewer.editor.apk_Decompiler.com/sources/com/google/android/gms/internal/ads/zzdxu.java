package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

public final class zzdxu implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;
    private final zzhha zzd;
    private final zzhha zze;
    private final zzhha zzf;

    private zzdxu(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4, zzhha zzhha5, zzhha zzhha6, zzhha zzhha7) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
        this.zzd = zzhha5;
        this.zze = zzhha6;
        this.zzf = zzhha7;
    }

    public static zzdxu zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4, zzhha zzhha5, zzhha zzhha6, zzhha zzhha7) {
        return new zzdxu(zzhha, zzhha2, zzhha3, zzhha4, zzhha5, zzhha6, zzhha7);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdxt(((zzchl) this.zza).zza(), ((zzcvp) this.zzb).zzc(), ((zzdwv) this.zzc).zzb(), zzffu.zzc(), (ScheduledExecutorService) this.zzd.zzb(), (zzeaw) this.zze.zzb(), (zzfhu) this.zzf.zzb());
    }
}
