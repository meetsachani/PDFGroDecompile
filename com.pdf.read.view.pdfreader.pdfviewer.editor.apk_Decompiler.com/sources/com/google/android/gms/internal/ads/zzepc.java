package com.google.android.gms.internal.ads;

public final class zzepc implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;

    private zzepc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
        this.zzc = zzhha4;
    }

    public static zzepc zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzepc(zzhha, zzhha2, zzhha3, zzhha4);
    }

    /* renamed from: zza */
    public final zzepa zzb() {
        return new zzepa(zzffu.zzc(), (zzdqe) this.zza.zzb(), ((zzcvp) this.zzb).zzc(), (String) this.zzc.zzb());
    }
}
