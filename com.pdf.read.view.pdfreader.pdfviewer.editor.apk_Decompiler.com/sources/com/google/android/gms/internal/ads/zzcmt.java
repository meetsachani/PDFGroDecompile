package com.google.android.gms.internal.ads;

public final class zzcmt implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;

    private zzcmt(zzhha zzhha, zzhha zzhha2) {
        this.zza = zzhha;
        this.zzb = zzhha2;
    }

    public static zzcmt zza(zzhha zzhha, zzhha zzhha2) {
        return new zzcmt(zzhha, zzhha2);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcms(((zzcrr) this.zza).zzc(), ((zzcic) this.zzb).zzb());
    }
}
