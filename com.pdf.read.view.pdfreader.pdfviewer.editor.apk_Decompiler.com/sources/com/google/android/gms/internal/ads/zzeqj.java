package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzeqj implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzeqj(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzeqj zza(zzhha zzhha, zzhha zzhha2) {
        return new zzeqj(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(((zzerm) this.zza).zzb(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmT)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
