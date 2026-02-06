package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

public final class zzeve implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;
    private final zzhha zzd;
    private final zzhha zze;

    private zzeve(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4, zzhha zzhha5, zzhha zzhha6, zzhha zzhha7) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
        this.zzc = zzhha5;
        this.zzd = zzhha6;
        this.zze = zzhha7;
    }

    public static zzeve zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4, zzhha zzhha5, zzhha zzhha6, zzhha zzhha7) {
        return new zzeve(zzhha, zzhha2, zzhha3, zzhha4, zzhha5, zzhha6, zzhha7);
    }

    public static zzevc zzc(zzbzj zzbzj, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i, boolean z, boolean z2) {
        return new zzevc(zzbzj, context, scheduledExecutorService, executor, i, z, z2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzevc(zzckz.zza(), ((zzchl) this.zza).zza(), (ScheduledExecutorService) this.zzb.zzb(), zzffu.zzc(), ((zzewk) this.zzc).zzb().intValue(), ((zzewl) this.zzd).zzb().booleanValue(), ((zzewm) this.zze).zzb().booleanValue());
    }
}
