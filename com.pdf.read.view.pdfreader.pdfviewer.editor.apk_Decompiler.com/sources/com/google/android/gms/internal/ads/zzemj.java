package com.google.android.gms.internal.ads;

public final class zzemj implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzemj(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
        this.zzc = zzhha4;
    }

    public static zzemj zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzemj(zzhha, zzhha2, zzhha3, zzhha4);
    }

    /* renamed from: zza */
    public final zzemh zzb() {
        return new zzemh(zzffu.zzc(), ((zzcvp) this.zza).zzc(), (zzfdl) this.zzb.zzb(), ((Integer) this.zzc.zzb()).intValue());
    }
}
