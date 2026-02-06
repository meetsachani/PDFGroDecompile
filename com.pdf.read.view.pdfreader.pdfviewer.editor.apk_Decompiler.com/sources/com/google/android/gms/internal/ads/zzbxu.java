package com.google.android.gms.internal.ads;

import java.util.Objects;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

final class zzbxu implements zzgdj {
    final /* synthetic */ C5537OooOoOO zza;

    public zzbxu(zzbxv zzbxv, C5537OooOoOO oooOoOO) {
        this.zza = oooOoOO;
        Objects.requireNonNull(zzbxv);
    }

    public final void zza(Throwable th) {
        zzbxv.zzc.remove(this.zza);
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        Void voidR = (Void) obj;
        zzbxv.zzc.remove(this.zza);
    }
}
