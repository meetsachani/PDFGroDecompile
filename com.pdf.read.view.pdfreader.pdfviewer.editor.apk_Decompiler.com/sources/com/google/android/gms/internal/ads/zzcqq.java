package com.google.android.gms.internal.ads;

public final class zzcqq implements zzhgr {
    private final zzhha zza;
    private final zzhha zzb;
    private final zzhha zzc;
    private final zzhha zzd;

    private zzcqq(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        this.zza = zzhha;
        this.zzb = zzhha2;
        this.zzc = zzhha3;
        this.zzd = zzhha4;
    }

    public static zzcqq zza(zzhha zzhha, zzhha zzhha2, zzhha zzhha3, zzhha zzhha4) {
        return new zzcqq(zzhha, zzhha2, zzhha3, zzhha4);
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzcqp(((zzcrr) this.zza).zzc(), (zzcwq) this.zzb.zzb(), (zzcxv) this.zzc.zzb(), (zzcym) this.zzd.zzb());
    }
}
