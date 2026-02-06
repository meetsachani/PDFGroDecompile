package com.google.android.gms.internal.ads;

public final class zzesy implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzesy(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha;
        this.zzb = zzhha3;
        this.zzc = zzhha4;
    }

    public static zzesy zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzesy(zzhha, zzhha2, zzhha3, zzhha4);
    }

    /* renamed from: zza */
    public final zzesw zzb() {
        return new zzesw(((zzchl) this.zza).zza(), zzffu.zzc(), ((zzcvp) this.zzb).zzc(), ((zzchz) this.zzc).zza());
    }
}
