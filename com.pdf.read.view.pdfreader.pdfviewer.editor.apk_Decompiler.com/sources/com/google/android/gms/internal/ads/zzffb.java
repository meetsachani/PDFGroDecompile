package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzffb implements zzgdj {
    final /* synthetic */ zzffe zza;
    final /* synthetic */ zzfff zzb;

    public zzffb(zzfff zzfff, zzffe zzffe) {
        this.zza = zzffe;
        Objects.requireNonNull(zzfff);
        this.zzb = zzfff;
    }

    public final void zza(Throwable th) {
        zzfff zzfff = this.zzb;
        synchronized (zzfff) {
            zzfff.zze = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Void voidR = (Void) obj;
        zzfff zzfff = this.zzb;
        synchronized (zzfff) {
            try {
                zzfff.zze = null;
                zzfff.zzd.addFirst(this.zza);
                if (zzfff.zzf == 1) {
                    zzfff.zzh();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
