package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzeqg implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzeqg(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzeqg zza(zzhha zzhha, zzhha zzhha2) {
        return new zzeqg(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(((zzera) this.zza).zzb(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmH)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
