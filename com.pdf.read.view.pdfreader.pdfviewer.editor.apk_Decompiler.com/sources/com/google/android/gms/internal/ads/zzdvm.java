package com.google.android.gms.internal.ads;

public final class zzdvm implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzdvm(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzdvm zza(zzhha zzhha, zzhha zzhha2) {
        return new zzdvm(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdvt(((zzchl) this.zza).zza(), ((zzchz) this.zzb).zza());
    }
}
