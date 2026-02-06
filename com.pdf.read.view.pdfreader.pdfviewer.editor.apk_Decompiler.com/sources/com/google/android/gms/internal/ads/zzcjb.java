package com.google.android.gms.internal.ads;

final class zzcjb implements zzdtl {
    private final zzcio zza;
    private final zzcje zzb;
    private Long zzc;
    private String zzd;

    public /* synthetic */ zzcjb(zzcio zzcio, zzcje zzcje, zzcjs zzcjs) {
        this.zza = zzcio;
        this.zzb = zzcje;
    }

    public final /* bridge */ /* synthetic */ zzdtl zza(String str) {
        str.getClass();
        this.zzd = str;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdtl zzb(long j) {
        this.zzc = Long.valueOf(j);
        return this;
    }

    public final zzdtm zzc() {
        zzhgz.zzc(this.zzc, Long.class);
        zzhgz.zzc(this.zzd, String.class);
        return new zzcjc(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
