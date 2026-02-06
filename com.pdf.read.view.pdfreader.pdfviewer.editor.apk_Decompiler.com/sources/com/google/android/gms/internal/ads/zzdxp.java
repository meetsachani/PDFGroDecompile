package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

public final class zzdxp implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzdxp(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4, zzhha zzhha5) {
        this.zza = zzhha;
        this.zzb = zzhha4;
        this.zzc = zzhha5;
    }

    public static zzdxp zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4, zzhha zzhha5) {
        return new zzdxp(zzhha, zzhha2, zzhha3, zzhha4, zzhha5);
    }

    /* renamed from: zza */
    public final zzdxo zzb() {
        return new zzdxo((ScheduledExecutorService) this.zza.zzb(), zzffu.zzc(), zzfga.zzc(), ((zzdyl) this.zzb).zzb(), zzhgq.zza(this.zzc));
    }
}
