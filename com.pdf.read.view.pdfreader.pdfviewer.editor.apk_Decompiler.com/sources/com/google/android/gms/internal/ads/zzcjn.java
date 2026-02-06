package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzcjn implements zzdor {
    private final zzcio zza;
    private zzezv zzb;
    private zzeyy zzc;
    private zzdbw zzd;
    private zzcvh zze;

    public /* synthetic */ zzcjn(zzcio zzcio, zzcjs zzcjs) {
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

    public final /* bridge */ /* synthetic */ zzdor zzc(zzdbw zzdbw) {
        this.zzd = zzdbw;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzdor zzd(zzcvh zzcvh) {
        this.zze = zzcvh;
        return this;
    }

    /* renamed from: zze */
    public final zzdos zzh() {
        zzhgz.zzc(this.zzd, zzdbw.class);
        zzhgz.zzc(this.zze, zzcvh.class);
        return new zzcjo(this.zza, new zzcsg(), new zzfeb(), new zzcuh(), new zzdsy(), this.zzd, this.zze, zzehm.zza(), (zzfcn) null, this.zzb, this.zzc);
    }
}
