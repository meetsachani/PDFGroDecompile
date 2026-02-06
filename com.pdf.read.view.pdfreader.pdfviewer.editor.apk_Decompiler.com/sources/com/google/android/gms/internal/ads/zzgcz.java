package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

abstract class zzgcz extends zzgdv {
    private final Executor zza;
    final /* synthetic */ zzgda zzb;

    public zzgcz(zzgda zzgda, Executor executor) {
        Objects.requireNonNull(zzgda);
        this.zzb = zzgda;
        executor.getClass();
        this.zza = executor;
    }

    public abstract void zzc(Object obj);

    public final void zzd(Throwable th) {
        zzgda zzgda = this.zzb;
        zzgda.zza = null;
        if (th instanceof ExecutionException) {
            zzgda.zzd(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            zzgda.cancel(false);
        } else {
            zzgda.zzd(th);
        }
    }

    public final void zze(Object obj) {
        this.zzb.zza = null;
        zzc(obj);
    }

    public final void zzf() {
        try {
            this.zza.execute(this);
        } catch (RejectedExecutionException e) {
            this.zzb.zzd(e);
        }
    }

    public final boolean zzg() {
        return this.zzb.isDone();
    }
}
