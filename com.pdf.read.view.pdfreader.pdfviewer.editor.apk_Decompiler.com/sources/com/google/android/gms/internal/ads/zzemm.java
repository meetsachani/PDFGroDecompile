package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzbd;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzemm implements zzeuc {
    private final C5537OooOoOO zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    public zzemm(C5537OooOoOO oooOoOO, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = oooOoOO;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    public final int zza() {
        return 6;
    }

    public final C5537OooOoOO zzb() {
        zzemk zzemk = new zzemk();
        C5537OooOoOO oooOoOO = this.zza;
        Executor executor = this.zzb;
        C5537OooOoOO zzn = zzgdn.zzn(oooOoOO, zzemk, executor);
        zzbcv zzbcv = zzbde.zzmS;
        if (((Integer) zzbd.zzc().zzb(zzbcv)).intValue() > 0) {
            zzn = zzgdn.zzo(zzn, (long) ((Integer) zzbd.zzc().zzb(zzbcv)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzgdn.zzf(zzn, Throwable.class, new zzeml(), executor);
    }
}
