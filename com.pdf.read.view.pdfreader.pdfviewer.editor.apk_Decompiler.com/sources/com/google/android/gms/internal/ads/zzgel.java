package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

final class zzgel extends zzgdd {
    /* access modifiers changed from: private */
    public C5537OooOoOO zza;
    /* access modifiers changed from: private */
    public ScheduledFuture zzb;

    private zzgel(C5537OooOoOO oooOoOO) {
        oooOoOO.getClass();
        this.zza = oooOoOO;
    }

    public static C5537OooOoOO zzf(C5537OooOoOO oooOoOO, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        zzgel zzgel = new zzgel(oooOoOO);
        zzgei zzgei = new zzgei(zzgel);
        zzgel.zzb = scheduledExecutorService.schedule(zzgei, j, timeUnit);
        oooOoOO.addListener(zzgei, zzgdb.INSTANCE);
        return zzgel;
    }

    public final String zza() {
        C5537OooOoOO oooOoOO = this.zza;
        ScheduledFuture scheduledFuture = this.zzb;
        if (oooOoOO == null) {
            return null;
        }
        String OooO00o = OooOOO0.OooO00o("inputFuture=[", oooOoOO.toString(), d9.i.e);
        if (scheduledFuture == null) {
            return OooO00o;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return OooO00o;
        }
        return OooO00o + ", remaining delay=[" + delay + " ms]";
    }

    public final void zzb() {
        zzl(this.zza);
        ScheduledFuture scheduledFuture = this.zzb;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.zza = null;
        this.zzb = null;
    }
}
