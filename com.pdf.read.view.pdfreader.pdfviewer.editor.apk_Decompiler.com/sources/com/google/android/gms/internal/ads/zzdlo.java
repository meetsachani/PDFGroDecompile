package com.google.android.gms.internal.ads;

public final class zzdlo implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzdlo(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
        this.zzc = zzhha4;
    }

    public static zzdlo zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzdlo(zzhha, zzhha2, zzhha3, zzhha4);
    }

    /* renamed from: zza */
    public final zzdln zzb() {
        return new zzdln(zzffu.zzc(), ((zzdmd) this.zza).zzb(), ((zzdmi) this.zzb).zzb(), (zzdsd) this.zzc.zzb());
    }
}
