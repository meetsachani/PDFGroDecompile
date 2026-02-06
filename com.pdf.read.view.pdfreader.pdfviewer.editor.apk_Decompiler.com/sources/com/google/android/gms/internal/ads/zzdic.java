package com.google.android.gms.internal.ads;

public final class zzdic implements zzhgr {
    private final zzhha zza;

    private zzdic(zzhha zzhha) {
        this.zza = zzhha;
    }

    public static zzdic zzc(zzhha zzhha) {
        return new zzdic(zzhha);
    }

    /* renamed from: zza */
    public final zzdib zzb() {
        return new zzdib(((zzdjm) this.zza).zza());
    }
}
