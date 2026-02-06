package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

public final class zzcql implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzcql(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzcql zzc(zzhha zzhha, zzhha zzhha2) {
        return new zzcql(zzhha, zzhha2);
    }

    /* renamed from: zza */
    public final zzcqk zzb() {
        return new zzcqk(((zzcpq) this.zza).zza(), (Executor) this.zzb.zzb());
    }
}
