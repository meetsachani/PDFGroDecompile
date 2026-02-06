package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.zzu;

public final class zzeco implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;
    private final zzhha zzd;

    private zzeco(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
        this.zzd = zzhha4;
    }

    public static zzeco zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzeco(zzhha, zzhha2, zzhha3, zzhha4);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzecl(((zzchl) this.zza).zza(), (zzeca) this.zzb.zzb(), (zzu) this.zzc.zzb(), (zzdsj) this.zzd.zzb());
    }
}
