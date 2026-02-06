package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzemo implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzemo(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha3;
    }

    public static zzemo zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzemo(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzemm((C5537OooOoOO) this.zza.zzb(), zzffu.zzc(), (ScheduledExecutorService) this.zzb.zzb());
    }
}
