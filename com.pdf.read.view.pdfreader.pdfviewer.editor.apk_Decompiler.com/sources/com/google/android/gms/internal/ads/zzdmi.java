package com.google.android.gms.internal.ads;

public final class zzdmi implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzdmi(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
    }

    public static zzdmi zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzdmi(zzhha, zzhha2, zzhha3);
    }

    /* renamed from: zza */
    public final zzdmh zzb() {
        return new zzdmh(zzffu.zzc(), ((zzdmd) this.zza).zzb(), (zzdsd) this.zzb.zzb());
    }
}
