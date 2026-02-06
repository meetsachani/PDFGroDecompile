package com.google.android.gms.internal.ads;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public abstract class zzgch extends AbstractExecutorService implements AutoCloseable, zzgdy {
    public /* synthetic */ void close() {
        if (this != ForkJoinPool.commonPool() && !isTerminated()) {
            shutdown();
            boolean z = false;
            boolean z2 = false;
            while (!z) {
                try {
                    z = awaitTermination(1, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z2) {
                        shutdownNow();
                    }
                    z2 = true;
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return zzgeo.zze(runnable, obj);
    }

    public final /* synthetic */ Future submit(Runnable runnable) {
        return (C5537OooOoOO) super.submit(runnable);
    }

    public final C5537OooOoOO zza(Runnable runnable) {
        return (C5537OooOoOO) super.submit(runnable);
    }

    public final C5537OooOoOO zzb(Callable callable) {
        return (C5537OooOoOO) super.submit(callable);
    }

    public final RunnableFuture newTaskFor(Callable callable) {
        return new zzgeo(callable);
    }

    public final /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return (C5537OooOoOO) super.submit(runnable, obj);
    }

    public final /* synthetic */ Future submit(Callable callable) {
        return (C5537OooOoOO) super.submit(callable);
    }
}
