package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

public final class zzcsx implements zzhgr {
    private final zzhha zza;

    private zzcsx(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
    }

    public static zzcsx zza(zzhha zzhha, zzhha zzhha2) {
        return new zzcsx(zzhha, zzhha2);
    }

    public static zzddv zzc(zzcnc zzcnc, Executor executor) {
        return new zzddv(zzcnc, executor);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzc((zzcnc) this.zza.zzb(), zzffu.zzc());
    }
}
