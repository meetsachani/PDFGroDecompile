package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

public final class zzepz implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;
    private final zzhha zzd;

    private zzepz(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
        this.zzd = zzhha4;
    }

    public static zzepz zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzepz(zzhha, zzhha2, zzhha3, zzhha4);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        zzenn zza2 = ((zzenp) this.zza).zzb();
        zzeou zzeou = (zzeou) this.zzb.zzb();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zzd.zzb();
        if (((List) this.zzc.zzb()).contains("10")) {
            return new zzeso(zzeou, (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmC)).intValue(), scheduledExecutorService);
        }
        return new zzeso(zza2, (long) ((Integer) zzbd.zzc().zzb(zzbde.zzmC)).intValue(), scheduledExecutorService);
    }
}
