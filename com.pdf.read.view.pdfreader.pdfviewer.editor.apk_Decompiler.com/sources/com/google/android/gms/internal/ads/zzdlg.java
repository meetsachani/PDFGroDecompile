package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

public final class zzdlg implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzdlg(zzdky zzdky, zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzdlg zza(zzdky zzdky, zzhha zzhha, zzhha zzhha2) {
        return new zzdlg(zzdky, zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzddv(((zzdoj) this.zza).zzb(), (Executor) this.zzb.zzb());
    }
}
