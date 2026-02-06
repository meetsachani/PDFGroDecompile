package com.google.android.gms.internal.ads;

public final class zzcyj implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzcyj(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
    }

    public static zzcyj zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzcyj(zzhha, zzhha2, zzhha3);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcyi(((zzhhd) this.zza).zzb(), ((zzcrr) this.zzb).zzc(), ((zzcru) this.zzc).zzc());
    }
}
