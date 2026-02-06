package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;

public final class zzgef {
    public static zzgdy zza(ExecutorService executorService) {
        if (executorService instanceof zzgdy) {
            return (zzgdy) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new zzgee((ScheduledExecutorService) executorService) : new zzgeb(executorService);
    }

    public static zzgdz zzb(ScheduledExecutorService scheduledExecutorService) {
        return new zzgee(scheduledExecutorService);
    }

    public static Executor zzc() {
        return zzgdb.INSTANCE;
    }

    public static Executor zzd(Executor executor, zzgcb zzgcb) {
        executor.getClass();
        return executor == zzgdb.INSTANCE ? executor : new zzgea(executor, zzgcb);
    }

    public static /* synthetic */ void zze(Executor executor, zzgcb zzgcb, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (RejectedExecutionException e) {
            zzgcb.zzd(e);
        }
    }
}
