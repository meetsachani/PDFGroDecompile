package com.google.android.gms.internal.ads;

public final class zzdne implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzdne(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzdne zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzdne(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdnd(((zzcrs) this.zza).zzc(), (zzdio) this.zzb.zzb(), ((zzdjm) this.zzc).zza());
    }
}
