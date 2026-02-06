package com.google.android.gms.internal.ads;

public final class zzcpv implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzcpv(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzcpv zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzcpv(zzhha, zzhha2, zzhha3);
    }

    /* renamed from: zza */
    public final zzcpu zzb() {
        return new zzcpu(((zzcpq) this.zza).zza(), (zzdsj) this.zzb.zzb(), ((zzcrr) this.zzc).zzc());
    }
}
