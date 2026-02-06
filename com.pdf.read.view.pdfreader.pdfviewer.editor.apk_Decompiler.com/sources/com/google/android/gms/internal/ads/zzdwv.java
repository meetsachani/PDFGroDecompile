package com.google.android.gms.internal.ads;

public final class zzdwv implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzdwv(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha3;
        this.zzb = zzhha4;
    }

    public static zzdwv zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzdwv(zzhha, zzhha2, zzhha3, zzhha4);
    }

    /* renamed from: zza */
    public final zzdwu zzb() {
        return new zzdwu(zzfga.zzc(), zzffu.zzc(), ((zzdxi) this.zza).zzb(), zzhgq.zza(this.zzb));
    }
}
