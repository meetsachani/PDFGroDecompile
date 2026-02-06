package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.internal.ads.zzbcj;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzeyx implements zzezr {
    private final zzezr zza;
    private final zzezr zzb;
    private final zzfff zzc;
    private final String zzd;
    private zzcve zze;
    private final Executor zzf;

    public zzeyx(zzezr zzezr, zzezr zzezr2, zzfff zzfff, String str, Executor executor) {
        this.zza = zzezr;
        this.zzb = zzezr2;
        this.zzc = zzfff;
        this.zzd = str;
        this.zzf = executor;
    }

    public static /* synthetic */ C5537OooOoOO zzb(zzeyx zzeyx, zzezs zzezs, zzeyw zzeyw, zzezq zzezq, zzcve zzcve, zzezc zzezc) {
        if (zzezc != null) {
            zzeyw zzeyw2 = new zzeyw(zzeyw.zza, zzeyw.zzb, zzeyw.zzc, zzeyw.zzd, zzeyw.zze, zzeyw.zzf, zzezc.zza);
            zzfes zzfes = zzezc.zzc;
            if (zzfes != null) {
                zzeyx.zze = null;
                zzeyx.zzc.zzf(zzeyw2);
                return zzeyx.zzg(zzfes, zzezs);
            }
            zzfff zzfff = zzeyx.zzc;
            C5537OooOoOO zza2 = zzfff.zza(zzeyw2);
            if (zza2 != null) {
                zzeyx.zze = null;
                return zzgdn.zzn(zza2, new zzeyt(zzeyx), zzeyx.zzf);
            }
            zzfff.zzf(zzeyw2);
            zzezs = new zzezs(zzezs.zzb, zzezc.zzb);
        }
        C5537OooOoOO zzb2 = ((zzezh) zzeyx.zza).zzb(zzezs, zzezq, zzcve);
        zzeyx.zze = zzcve;
        return zzb2;
    }

    public static /* synthetic */ C5537OooOoOO zze(zzeyx zzeyx, zzffc zzffc) {
        zzfes zzfes;
        zzffe zzffe;
        if (zzffc == null || (zzfes = zzffc.zza) == null || (zzffe = zzffc.zzb) == null) {
            throw new zzdwm(1, "Empty prefetch");
        }
        zzbcj.zzb.zzc zzd2 = zzbcj.zzb.zzd();
        zzbcj.zzb.zza.C0098zza zza2 = zzbcj.zzb.zza.zza();
        zza2.zzf(zzbcj.zzb.zzd.IN_MEMORY);
        zza2.zzh(zzbcj.zzb.zze.zzi());
        zzd2.zzd(zza2);
        zzfes.zza.zzb().zzc().zzm((zzbcj.zzb) zzd2.zzbr());
        return zzeyx.zzg(zzfes, ((zzeyw) zzffe).zzb);
    }

    private final C5537OooOoOO zzg(zzfes zzfes, zzezs zzezs) {
        zzcve zzcve = zzfes.zza;
        this.zze = zzcve;
        if (zzfes.zzc != null) {
            if (zzcve.zze() != null) {
                zzfes.zzc.zzp().zzl(zzfes.zza.zze());
            }
            return zzgdn.zzh(zzfes.zzc);
        }
        zzcve.zzb().zzk(zzfes.zzb);
        return ((zzezh) this.zza).zzb(zzezs, (zzezq) null, zzfes.zza);
    }

    /* renamed from: zza */
    public final synchronized zzcve zzd() {
        return this.zze;
    }

    public final /* bridge */ /* synthetic */ C5537OooOoOO zzc(zzezs zzezs, zzezq zzezq, Object obj) {
        return zzf(zzezs, zzezq, (zzcve) null);
    }

    public final synchronized C5537OooOoOO zzf(zzezs zzezs, zzezq zzezq, zzcve zzcve) {
        zzezs zzezs2 = zzezs;
        zzezq zzezq2 = zzezq;
        synchronized (this) {
            zzcvd zza2 = zzezq2.zza(zzezs2.zzb);
            zza2.zza(new zzeyy(this.zzd));
            zzcve zzcve2 = (zzcve) zza2.zzh();
            zzcve2.zzf();
            zzcve2.zzf();
            zzm zzm = zzcve2.zzf().zzd;
            if (zzm.zzs == null) {
                if (zzm.zzx == null) {
                    zzfcw zzf2 = zzcve2.zzf();
                    zzm zzm2 = zzf2.zzd;
                    String str = zzf2.zzf;
                    zzx zzx = zzf2.zzj;
                    Executor executor = this.zzf;
                    Executor executor2 = executor;
                    zzgde zzgde = (zzgde) zzgdn.zzn(zzgde.zzw(((zzezd) this.zzb).zzb(zzezs2, zzezq2, zzcve2)), new zzeyu(this, zzezs, new zzeyw(zzezq, zzezs, zzm2, str, executor, zzx, (zzfet) null), zzezq, zzcve2), executor2);
                    return zzgde;
                }
            }
            this.zze = zzcve2;
            C5537OooOoOO zzb2 = ((zzezh) this.zza).zzb(zzezs2, zzezq2, zzcve2);
            return zzb2;
        }
    }
}
