package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.zze;
import java.util.Objects;
import java.util.concurrent.Executor;

final class zzfbk implements zzgdj {
    final /* synthetic */ zzeln zza;
    final /* synthetic */ zzfhu zzb;
    final /* synthetic */ zzfhj zzc;
    final /* synthetic */ zzfbl zzd;
    final /* synthetic */ zzfbn zze;

    public zzfbk(zzfbn zzfbn, zzeln zzeln, zzfhu zzfhu, zzfhj zzfhj, zzfbl zzfbl) {
        this.zza = zzeln;
        this.zzb = zzfhu;
        this.zzc = zzfhj;
        this.zzd = zzfbl;
        Objects.requireNonNull(zzfbn);
        this.zze = zzfbn;
    }

    public final void zza(Throwable th) {
        zzfhu zzfhu;
        if (((Boolean) zzbd.zzc().zzb(zzbde.zzga)).booleanValue()) {
            zze.zzb("Rewarded ad failed to load", th);
        }
        zzfbn zzfbn = this.zze;
        zzdos zzdos = (zzdos) zzfbn.zze.zzd();
        com.google.android.gms.ads.internal.client.zze zzb2 = zzdos == null ? zzfdx.zzb(th, (zzedr) null) : zzdos.zzb().zza(th);
        synchronized (zzfbn) {
            if (zzdos != null) {
                try {
                    zzdos.zza().zzdD(zzb2);
                    zzfbn.zzb.execute(new zzfbi(this, zzb2));
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                zzfbn.zzd.zzdD(zzb2);
                zzfbn.zzk(this.zzd).zze().zzb().zzc().zzh();
            }
            zzfdt.zzb(zzb2.zza, th, "RewardedAdLoader.onFailure");
            this.zza.zza();
            if (!((Boolean) zzbex.zzc.zze()).booleanValue() || (zzfhu = this.zzb) == null) {
                zzfhx zzg = zzfbn.zzg;
                zzfhj zzfhj = this.zzc;
                zzfhj.zza(zzb2);
                zzfhj.zzh(th);
                zzfhj.zzg(false);
                zzg.zzc(zzfhj.zzm());
            } else {
                zzfhu.zzc(zzb2);
                zzfhj zzfhj2 = this.zzc;
                zzfhj2.zzh(th);
                zzfhj2.zzg(false);
                zzfhu.zza(zzfhj2);
                zzfhu.zzh();
            }
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfhu zzfhu;
        zzfbn zzfbn = this.zze;
        zzdon zzdon = (zzdon) obj;
        synchronized (zzfbn) {
            try {
                zzdon.zzo().zzd(zzfbn.zzd);
                this.zza.zzb(zzdon);
                Executor zzh = zzfbn.zzb;
                zzfbd zzf = zzfbn.zzd;
                Objects.requireNonNull(zzf);
                zzh.execute(new zzfbj(zzf));
                zzfbn.zzd.onAdMetadataChanged();
                if (!((Boolean) zzbex.zzc.zze()).booleanValue() || (zzfhu = this.zzb) == null) {
                    zzfhx zzg = zzfbn.zzg;
                    zzfhj zzfhj = this.zzc;
                    zzfhj.zzb(zzdon.zzq().zzb);
                    zzfhj.zzd(zzdon.zzm().zzg());
                    zzfhj.zzg(true);
                    zzg.zzc(zzfhj.zzm());
                } else {
                    zzfhu.zzg(zzdon.zzq().zzb);
                    zzfhu.zze(zzdon.zzm().zzg());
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
