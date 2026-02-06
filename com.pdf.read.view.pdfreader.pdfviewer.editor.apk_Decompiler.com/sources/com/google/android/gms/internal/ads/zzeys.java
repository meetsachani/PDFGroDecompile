package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzeys implements zzezr {
    private zzcve zza;
    private final Executor zzb = zzgef.zzc();

    public final zzcve zza() {
        return this.zza;
    }

    public final C5537OooOoOO zzb(zzezs zzezs, zzezq zzezq, @Nullable zzcve zzcve) {
        zzcvd zza2 = zzezq.zza(zzezs.zzb);
        zza2.zzb(new zzezv(true));
        zzcve zzcve2 = (zzcve) zza2.zzh();
        this.zza = zzcve2;
        zzcse zzb2 = zzcve2.zzb();
        zzfes zzfes = new zzfes();
        zzgde zzw = zzgde.zzw(zzb2.zzi());
        zzeyq zzeyq = new zzeyq(this, zzfes, zzb2);
        Executor executor = this.zzb;
        return (zzgde) zzgdn.zzm((zzgde) zzgdn.zzn(zzw, zzeyq, executor), new zzeyr(zzfes), executor);
    }

    public final /* bridge */ /* synthetic */ C5537OooOoOO zzc(zzezs zzezs, zzezq zzezq, @Nullable Object obj) {
        return zzb(zzezs, zzezq, (zzcve) null);
    }

    public final /* synthetic */ Object zzd() {
        return this.zza;
    }
}
