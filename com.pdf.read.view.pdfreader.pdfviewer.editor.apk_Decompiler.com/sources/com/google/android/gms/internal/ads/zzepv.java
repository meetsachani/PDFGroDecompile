package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzepv implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzepv(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzepv zza(zzhha zzhha, zzhha zzhha2) {
        return new zzepv(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(((zzemj) this.zza).zzb(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmN)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
