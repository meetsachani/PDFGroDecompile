package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzcil implements zzdha {
    private final zzcio zza;
    private zzezv zzb;
    private zzeyy zzc;
    private zzdbw zzd;
    private zzcvh zze;
    private zzdgw zzf;
    private zzcop zzg;

    public /* synthetic */ zzcil(zzcio zzcio, zzcjs zzcjs) {
        this.zza = zzcio;
    }

    public final /* synthetic */ zzcvd zza(@Nullable zzeyy zzeyy) {
        this.zzc = zzeyy;
        return this;
    }

    public final /* synthetic */ zzcvd zzb(@Nullable zzezv zzezv) {
        this.zzb = zzezv;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdha zzc(zzcop zzcop) {
        this.zzg = zzcop;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdha zzd(zzdgw zzdgw) {
        this.zzf = zzdgw;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdha zze(zzdbw zzdbw) {
        this.zzd = zzdbw;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdha zzf(zzcvh zzcvh) {
        this.zze = zzcvh;
        return this;
    }

    /* renamed from: zzg */
    public final zzdhb zzh() {
        zzhgz.zzc(this.zzd, zzdbw.class);
        zzhgz.zzc(this.zze, zzcvh.class);
        zzhgz.zzc(this.zzf, zzdgw.class);
        zzhgz.zzc(this.zzg, zzcop.class);
        return new zzcim(this.zza, this.zzg, this.zzf, new zzcsg(), new zzfeb(), new zzcuh(), new zzdsy(), this.zzd, this.zze, zzehm.zza(), (zzfcn) null, this.zzb, this.zzc);
    }
}
