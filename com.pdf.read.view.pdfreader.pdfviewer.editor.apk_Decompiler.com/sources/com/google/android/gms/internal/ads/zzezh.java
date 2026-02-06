package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzezh implements zzezr {
    private final zzezr zza;
    @Nullable
    private zzcve zzb;

    public zzezh(zzezr zzezr) {
        this.zza = zzezr;
    }

    @Nullable
    /* renamed from: zza */
    public final synchronized zzcve zzd() {
        return this.zzb;
    }

    public final synchronized C5537OooOoOO zzb(zzezs zzezs, zzezq zzezq, @Nullable zzcve zzcve) {
        zzbvq zzbvq;
        this.zzb = zzcve;
        if (zzcve == null || (zzbvq = zzezs.zza) == null) {
            return ((zzezg) this.zza).zzb(zzezs, zzezq, zzcve);
        }
        zzcse zzb2 = zzcve.zzb();
        return zzb2.zzh(zzb2.zzj(zzgdn.zzh(zzbvq)));
    }

    public final /* bridge */ /* synthetic */ C5537OooOoOO zzc(zzezs zzezs, zzezq zzezq, @Nullable Object obj) {
        return zzb(zzezs, zzezq, (zzcve) null);
    }
}
