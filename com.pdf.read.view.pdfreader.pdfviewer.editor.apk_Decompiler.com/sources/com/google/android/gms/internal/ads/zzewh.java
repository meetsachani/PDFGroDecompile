package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

public final class zzewh implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzewh(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
    }

    public static zzewh zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzewh(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzewf(zzckx.zza(), (ScheduledExecutorService) this.zza.zzb(), ((zzchl) this.zzb).zza());
    }
}
