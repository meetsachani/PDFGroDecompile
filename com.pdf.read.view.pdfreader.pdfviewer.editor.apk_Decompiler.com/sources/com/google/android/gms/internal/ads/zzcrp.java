package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzcrp {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final C5537OooOoOO zzc;
    /* access modifiers changed from: private */
    public volatile boolean zzd = true;

    public zzcrp(Executor executor, ScheduledExecutorService scheduledExecutorService, C5537OooOoOO oooOoOO) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = oooOoOO;
    }

    public static /* synthetic */ C5537OooOoOO zza(zzcrp zzcrp, zzgdj zzgdj, C5537OooOoOO oooOoOO, zzcra zzcra) {
        if (zzcra != null) {
            zzgdj.zzb(zzcra);
        }
        return zzgdn.zzo(oooOoOO, ((Long) zzbfr.zza.zze()).longValue(), TimeUnit.MILLISECONDS, zzcrp.zzb);
    }

    public static /* bridge */ /* synthetic */ void zzc(zzcrp zzcrp, List list, zzgdj zzgdj) {
        if (list == null || list.isEmpty()) {
            zzcrp.zza.execute(new zzcrk(zzgdj));
            return;
        }
        C5537OooOoOO zzh = zzgdn.zzh((Object) null);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzcrl zzcrl = new zzcrl(zzgdj);
            Executor executor = zzcrp.zza;
            zzh = zzgdn.zzn(zzgdn.zzf(zzh, Throwable.class, zzcrl, executor), new zzcrm(zzcrp, zzgdj, (C5537OooOoOO) it2.next()), executor);
        }
        zzgdn.zzr(zzh, new zzcro(zzcrp, zzgdj), zzcrp.zza);
    }

    public final void zze(zzgdj zzgdj) {
        zzgdn.zzr(this.zzc, new zzcrn(this, zzgdj), this.zza);
    }

    public final boolean zzf() {
        return this.zzd;
    }
}
