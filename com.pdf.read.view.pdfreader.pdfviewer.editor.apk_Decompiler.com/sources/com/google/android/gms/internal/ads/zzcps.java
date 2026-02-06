package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzcps implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzcps(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzcps zza(zzhha zzhha, zzhha zzhha2) {
        return new zzcps(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(((zzeoj) this.zza).zzb(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmV)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
