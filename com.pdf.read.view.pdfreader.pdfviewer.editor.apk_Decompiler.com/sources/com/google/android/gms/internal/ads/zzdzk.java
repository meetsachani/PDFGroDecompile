package com.google.android.gms.internal.ads;

public final class zzdzk implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzdzk(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        this.zza = zzhha2;
        this.zzb = zzhha3;
    }

    public static zzdzk zzc(zzhha zzhha, zzhha zzhha2, zzhha zzhha3) {
        return new zzdzk(zzhha, zzhha2, zzhha3);
    }

    /* renamed from: zza */
    public final zzdzj zzb() {
        return new zzdzj(zzffu.zzc(), ((zzdyp) this.zza).zzb(), zzhgq.zza(this.zzb));
    }
}
