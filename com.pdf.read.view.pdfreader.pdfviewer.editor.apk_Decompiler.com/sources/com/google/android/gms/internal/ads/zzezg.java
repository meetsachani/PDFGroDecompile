package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzezg implements zzezr {
    @Nullable
    private zzcve zza;

    @Nullable
    /* renamed from: zza */
    public final synchronized zzcve zzd() {
        return this.zza;
    }

    public final synchronized C5537OooOoOO zzb(zzezs zzezs, zzezq zzezq, @Nullable zzcve zzcve) {
        zzcse zzb;
        if (zzcve != null) {
            try {
                this.zza = zzcve;
            } catch (Throwable th) {
                throw th;
            }
        } else {
            this.zza = (zzcve) zzezq.zza(zzezs.zzb).zzh();
        }
        zzb = this.zza.zzb();
        return zzb.zzh(zzb.zzi());
    }

    public final /* bridge */ /* synthetic */ C5537OooOoOO zzc(zzezs zzezs, zzezq zzezq, @Nullable Object obj) {
        return zzb(zzezs, zzezq, (zzcve) null);
    }
}
