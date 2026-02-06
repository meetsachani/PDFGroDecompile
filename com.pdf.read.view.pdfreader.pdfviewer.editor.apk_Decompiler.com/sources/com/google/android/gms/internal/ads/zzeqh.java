package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzeqh implements zzhgr {
    private final zzhha zza;

    private zzeqh(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha2;
    }

    public static zzeqh zza(zzhha zzhha, zzhha zzhha2) {
        return new zzeqh(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(zzere.zzc(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmG)).intValue(), (ScheduledExecutorService) this.zza.zzb());
    }
}
