package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.ScheduledExecutorService;

public final class zzcpt implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzcpt(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzcpt zza(zzhha zzhha, zzhha zzhha2) {
        return new zzcpt(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzeso(((zzerq) this.zza).zzb(), (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmR)).intValue(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
