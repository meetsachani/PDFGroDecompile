package com.google.android.gms.internal.ads;

import java.util.Objects;

final class zzelf implements zzeln {
    final /* synthetic */ zzelg zza;

    public zzelf(zzelg zzelg) {
        Objects.requireNonNull(zzelg);
        this.zza = zzelg;
    }

    public final void zza() {
        zzelg zzelg = this.zza;
        synchronized (zzelg) {
            zzelg.zzj = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzelg zzelg = this.zza;
        zzdfb zzdfb = (zzdfb) obj;
        synchronized (zzelg) {
            zzelg.zzj = zzdfb;
            zzelg.zzj.zzk();
        }
    }
}
