package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zze;
import java.util.Objects;

final class zzexf implements zzgdj {
    final /* synthetic */ zzeln zza;
    final /* synthetic */ zzfhu zzb;
    final /* synthetic */ zzfhj zzc;
    final /* synthetic */ zzexg zzd;
    final /* synthetic */ zzexi zze;

    public zzexf(zzexi zzexi, zzeln zzeln, zzfhu zzfhu, zzfhj zzfhj, zzexg zzexg) {
        this.zza = zzeln;
        this.zzb = zzfhu;
        this.zzc = zzfhj;
        this.zzd = zzexg;
        Objects.requireNonNull(zzexi);
        this.zze = zzexi;
    }

    public final void zza(Throwable th) {
        zzfhu zzfhu;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzga)).booleanValue()) {
            zze.zzb("App open ad failed to load", th);
        }
        zzexi zzexi = this.zze;
        zzcoc zzcoc = (zzcoc) zzexi.zze.zzd();
        com.google.android.gms.ads.internal.client.zze zzb2 = zzcoc == null ? zzfdx.zzb(th, (zzedr) null) : zzcoc.zzb().zza(th);
        synchronized (zzexi) {
            try {
                zzexi.zzj = null;
                if (zzcoc != null) {
                    zzcoc.zzc().zzdD(zzb2);
                    if (((Boolean) zzbd.zzc().zzb(zzbde.zziB)).booleanValue()) {
                        zzexi.zzc.execute(new zzexe(this, zzb2));
                    }
                } else {
                    zzexi.zzd.zzdD(zzb2);
                    ((zzcoc) zzexi.zzm(this.zzd).zzh()).zzb().zzc().zzh();
                }
                zzfdt.zzb(zzb2.zza, th, "AppOpenAdLoader.onFailure");
                this.zza.zza();
                if (!((Boolean) zzbex.zzc.zze()).booleanValue() || (zzfhu = this.zzb) == null) {
                    zzfhx zzh = zzexi.zzh;
                    zzfhj zzfhj = this.zzc;
                    zzfhj.zza(zzb2);
                    zzfhj.zzh(th);
                    zzfhj.zzg(false);
                    zzh.zzc(zzfhj.zzm());
                } else {
                    zzfhu.zzc(zzb2);
                    zzfhj zzfhj2 = this.zzc;
                    zzfhj2.zzh(th);
                    zzfhj2.zzg(false);
                    zzfhu.zza(zzfhj2);
                    zzfhu.zzh();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfhu zzfhu;
        zzcra zzcra = (zzcra) obj;
        zzexi zzexi = this.zze;
        synchronized (zzexi) {
            try {
                zzexi.zzj = null;
                if (((Boolean) zzbd.zzc().zzb(zzbde.zziB)).booleanValue()) {
                    zzcra.zzo().zzb(zzexi.zzd);
                }
                this.zza.zzb(zzcra);
                if (!((Boolean) zzbex.zzc.zze()).booleanValue() || (zzfhu = this.zzb) == null) {
                    zzfhx zzh = zzexi.zzh;
                    zzfhj zzfhj = this.zzc;
                    zzfhj.zzb(zzcra.zzq().zzb);
                    zzfhj.zzd(zzcra.zzm().zzg());
                    zzfhj.zzg(true);
                    zzh.zzc(zzfhj.zzm());
                } else {
                    zzfhu.zzg(zzcra.zzq().zzb);
                    zzfhu.zze(zzcra.zzm().zzg());
                    zzfhj zzfhj2 = this.zzc;
                    zzfhj2.zzg(true);
                    zzfhu.zza(zzfhj2);
                    zzfhu.zzh();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
