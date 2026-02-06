package com.google.android.gms.internal.ads;

public final class zzemc implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzemc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
        this.zzc = zzhha4;
    }

    public static zzemc zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzemc(zzhha, zzhha2, zzhha3, zzhha4);
    }

    /* renamed from: zza */
    public final zzema zzb() {
        return new zzema(zzffu.zzc(), ((zzchl) this.zza).zza(), ((zzcvp) this.zzb).zzc(), ((zzcoq) this.zzc).zza());
    }
}
