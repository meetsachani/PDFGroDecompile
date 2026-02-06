package com.google.android.gms.internal.ads;

import android.content.Context;

public final class zzdfm implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;
    private final zzhha zzd;

    private zzdfm(zzdff zzdff, zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
        this.zzd = zzhha4;
    }

    public static zzdfm zza(zzdff zzdff, zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzdfm(zzdff, zzhha, zzhha2, zzhha3, zzhha4);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzddv(new zzdfd((Context) this.zza.zzb(), ((zzchz) this.zzb).zza(), ((zzcrr) this.zzc).zzc(), ((zzcvp) this.zzd).zzc()), zzcaf.zzg);
    }
}
