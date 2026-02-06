package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzeqr implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzeqr(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzeqr zza(zzhha zzhha, zzhha zzhha2) {
        return new zzeqr(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(((zzeto) this.zza).zzb(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmA)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
