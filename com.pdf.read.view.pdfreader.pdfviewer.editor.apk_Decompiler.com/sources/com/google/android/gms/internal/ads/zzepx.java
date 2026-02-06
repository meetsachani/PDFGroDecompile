package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzepx implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzepx(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzepx zza(zzhha zzhha, zzhha zzhha2) {
        return new zzepx(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(((zzend) this.zza).zzb(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmO)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
