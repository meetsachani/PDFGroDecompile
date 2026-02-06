package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

public final class zzctp implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzctp(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzctp zza(zzhha zzhha, zzhha zzhha2) {
        return new zzctp(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzddv((zzdam) this.zza.zzb(), (Executor) this.zzb.zzb());
    }
}
