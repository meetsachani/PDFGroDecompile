package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

public final class zzevo implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzevo(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4, zzhha zzhha5) {
        this.zza = zzhha;
        this.zzb = zzhha3;
        this.zzc = zzhha4;
    }

    public static zzevo zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4, zzhha zzhha5) {
        return new zzevo(zzhha, zzhha2, zzhha3, zzhha4, zzhha5);
    }

    public static zzevm zzc(String str, zzbbf zzbbf, zzbzs zzbzs, ScheduledExecutorService scheduledExecutorService, zzgdy zzgdy) {
        return new zzevm(str, zzbbf, zzbzs, scheduledExecutorService, zzgdy);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzevm(((zzewj) this.zza).zzc(), zzckr.zza(), (zzbzs) this.zzb.zzb(), (ScheduledExecutorService) this.zzc.zzb(), zzffu.zzc());
    }
}
