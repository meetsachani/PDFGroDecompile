package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zze;
import java.util.Objects;

final class zzbny implements zzcam {
    final /* synthetic */ zzboh zza;
    final /* synthetic */ zzfhj zzb;
    final /* synthetic */ zzboi zzc;

    public zzbny(zzboi zzboi, zzboh zzboh, zzfhj zzfhj) {
        this.zza = zzboh;
        this.zzb = zzfhj;
        Objects.requireNonNull(zzboi);
        this.zzc = zzboi;
    }

    public final void zza() {
        zze.zza("loadNewJavascriptEngine (failure): Trying to acquire lock");
        zzboi zzboi = this.zzc;
        synchronized (zzboi.zza) {
            try {
                zze.zza("loadNewJavascriptEngine (failure): Lock acquired");
                zzboi.zzi = 1;
                zze.zza("Failed loading new engine. Marking new engine destroyable.");
                this.zza.zzb();
                if (((Boolean) zzbex.zzd.zze()).booleanValue() && zzboi.zze != null) {
                    zzfhx zze = zzboi.zze;
                    zzfhj zzfhj = this.zzb;
                    zzfhj.zzc("Failed loading new engine");
                    zzfhj.zzg(false);
                    zze.zzc(zzfhj.zzm());
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        zze.zza("loadNewJavascriptEngine (failure): Lock released");
    }
}
