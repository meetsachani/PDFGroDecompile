package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

public final class zzfhc implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzfhc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
    }

    public static zzfhc zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzfhc(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzfha(zzffu.zzc(), (ScheduledExecutorService) this.zza.zzb(), ((zzfhd) this.zzb).zzb());
    }
}
