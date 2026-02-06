package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzeqt implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzeqt(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzeqt zza(zzhha zzhha, zzhha zzhha2) {
        return new zzeqt(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(((zzeua) this.zza).zzb(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmy)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
