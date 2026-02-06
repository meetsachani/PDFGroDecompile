package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00oO0o.C3038OoooO;

class zzgeb extends zzgch {
    private final ExecutorService zza;

    public zzgeb(ExecutorService executorService) {
        executorService.getClass();
        this.zza = executorService;
    }

    public final boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.zza.awaitTermination(j, timeUnit);
    }

    public final void execute(Runnable runnable) {
        this.zza.execute(runnable);
    }

    public final boolean isShutdown() {
        return this.zza.isShutdown();
    }

    public final boolean isTerminated() {
        return this.zza.isTerminated();
    }

    public final void shutdown() {
        this.zza.shutdown();
    }

    public final List shutdownNow() {
        return this.zza.shutdownNow();
    }

    public final String toString() {
        return C3038OoooO.OooO0o(super.toString(), d9.i.d, String.valueOf(this.zza), d9.i.e);
    }
}
