package com.google.android.gms.internal.ads;

public final class zzdyr implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzdyr(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzdyr zzc(zzhha zzhha, zzhha zzhha2) {
        return new zzdyr(zzhha, zzhha2);
    }

    /* renamed from: zza */
    public final zzdyq zzb() {
        return new zzdyq(((zzchl) this.zza).zza(), (zzbyo) this.zzb.zzb());
    }
}
