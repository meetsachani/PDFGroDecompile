package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzevi implements zzeuc {
    private final Executor zza;
    private final String zzb;

    public zzevi(zzbzj zzbzj, Executor executor, String str, @Nullable PackageInfo packageInfo, int i) {
        this.zza = executor;
        this.zzb = str;
    }

    public final int zza() {
        return 41;
    }

    public final C5537OooOoOO zzb() {
        C5537OooOoOO zzh = zzgdn.zzh(this.zzb);
        zzevg zzevg = new zzevg();
        Executor executor = this.zza;
        return zzgdn.zzf(zzgdn.zzm(zzh, zzevg, executor), Throwable.class, new zzevh(this), executor);
    }
}
