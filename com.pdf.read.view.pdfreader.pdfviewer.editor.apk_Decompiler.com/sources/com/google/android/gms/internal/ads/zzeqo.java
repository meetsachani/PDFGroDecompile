package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzeqo implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzeqo(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzeqo zza(zzhha zzhha, zzhha zzhha2) {
        return new zzeqo(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(((zzesm) this.zza).zzb(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmD)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
