package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import oOOO0O0O.o000ooo0.OooOOO0;

final class zzgeo extends zzgdd implements RunnableFuture {
    private volatile zzgdv zza;

    public zzgeo(zzgct zzgct) {
        this.zza = new zzgem(this, zzgct);
    }

    public static zzgeo zze(Runnable runnable, Object obj) {
        return new zzgeo(Executors.callable(runnable, obj));
    }

    public final void run() {
        zzgdv zzgdv = this.zza;
        if (zzgdv != null) {
            zzgdv.run();
        }
        this.zza = null;
    }

    public final String zza() {
        zzgdv zzgdv = this.zza;
        return zzgdv != null ? OooOOO0.OooO00o("task=[", zzgdv.toString(), d9.i.e) : super.zza();
    }

    public final void zzb() {
        zzgdv zzgdv;
        if (zzo() && (zzgdv = this.zza) != null) {
            zzgdv.zzh();
        }
        this.zza = null;
    }

    public zzgeo(Callable callable) {
        this.zza = new zzgen(this, callable);
    }
}
