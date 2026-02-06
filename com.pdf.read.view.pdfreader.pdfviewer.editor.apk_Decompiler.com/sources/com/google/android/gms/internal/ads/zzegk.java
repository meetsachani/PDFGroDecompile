package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzegk implements zzgdj {
    final /* synthetic */ zzfca zza;
    final /* synthetic */ zzegl zzb;

    public zzegk(zzegl zzegl, zzfca zzfca) {
        this.zza = zzfca;
        Objects.requireNonNull(zzegl);
        this.zzb = zzegl;
    }

    public final void zza(Throwable th) {
        zzegl zzegl = this.zzb;
        synchronized (zzegl) {
            try {
                zzegm zza2 = zzegl.zzh;
                zzfca zzfca = this.zza;
                zza2.zzb(th, zzfca);
                zzfca zza3 = zzegl.zzh.zza();
                if (zzfca.zzav) {
                    while (zza3 != null) {
                        zzegl.zze(zza3);
                        zza3 = zzegl.zzh.zza();
                    }
                } else if (zza3 != null) {
                    zzegl.zze(zza3);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzegl zzegl = this.zzb;
        zzehc zzehc = (zzehc) obj;
        synchronized (zzegl) {
            try {
                zzegl.zzh.zzc(zzehc, this.zza);
                zzfca zza2 = zzegl.zzh.zza();
                if (zza2 != null) {
                    zzegl.zze(zza2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
