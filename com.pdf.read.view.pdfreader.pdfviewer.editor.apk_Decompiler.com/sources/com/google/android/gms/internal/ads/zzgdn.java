package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public final class zzgdn extends zzgdp {
    public static zzgdl zza(Iterable iterable) {
        return new zzgdl(false, zzfyq.zzk(iterable), (zzgdm) null);
    }

    public static zzgdl zzb(Iterable iterable) {
        return new zzgdl(true, zzfyq.zzk(iterable), (zzgdm) null);
    }

    @SafeVarargs
    public static zzgdl zzc(C5537OooOoOO... oooOoOOArr) {
        return new zzgdl(true, zzfyq.zzm(oooOoOOArr), (zzgdm) null);
    }

    public static C5537OooOoOO zzd(Iterable iterable) {
        return new zzgcv(zzfyq.zzk(iterable), true);
    }

    public static C5537OooOoOO zze(C5537OooOoOO oooOoOO, Class cls, zzfve zzfve, Executor executor) {
        int i = zzgca.zzd;
        zzgbz zzgbz = new zzgbz(oooOoOO, cls, zzfve);
        oooOoOO.addListener(zzgbz, zzgef.zzd(executor, zzgbz));
        return zzgbz;
    }

    public static C5537OooOoOO zzf(C5537OooOoOO oooOoOO, Class cls, zzgcu zzgcu, Executor executor) {
        int i = zzgca.zzd;
        zzgby zzgby = new zzgby(oooOoOO, cls, zzgcu);
        oooOoOO.addListener(zzgby, zzgef.zzd(executor, zzgby));
        return zzgby;
    }

    public static C5537OooOoOO zzg(Throwable th) {
        th.getClass();
        return new zzgdq(th);
    }

    public static C5537OooOoOO zzh(Object obj) {
        return obj == null ? zzgdr.zza : new zzgdr(obj);
    }

    public static C5537OooOoOO zzi() {
        return zzgdr.zza;
    }

    public static C5537OooOoOO zzj(Callable callable, Executor executor) {
        zzgeo zzgeo = new zzgeo(callable);
        executor.execute(zzgeo);
        return zzgeo;
    }

    public static C5537OooOoOO zzk(zzgct zzgct, Executor executor) {
        zzgeo zzgeo = new zzgeo(zzgct);
        executor.execute(zzgeo);
        return zzgeo;
    }

    @SafeVarargs
    public static C5537OooOoOO zzl(C5537OooOoOO... oooOoOOArr) {
        return new zzgcv(zzfyq.zzm(oooOoOOArr), false);
    }

    public static C5537OooOoOO zzm(C5537OooOoOO oooOoOO, zzfve zzfve, Executor executor) {
        int i = zzgck.zzc;
        zzgcj zzgcj = new zzgcj(oooOoOO, zzfve);
        oooOoOO.addListener(zzgcj, zzgef.zzd(executor, zzgcj));
        return zzgcj;
    }

    public static C5537OooOoOO zzn(C5537OooOoOO oooOoOO, zzgcu zzgcu, Executor executor) {
        int i = zzgck.zzc;
        zzgci zzgci = new zzgci(oooOoOO, zzgcu);
        oooOoOO.addListener(zzgci, zzgef.zzd(executor, zzgci));
        return zzgci;
    }

    public static C5537OooOoOO zzo(C5537OooOoOO oooOoOO, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return oooOoOO.isDone() ? oooOoOO : zzgel.zzf(oooOoOO, j, timeUnit, scheduledExecutorService);
    }

    public static Object zzp(Future future) throws ExecutionException {
        if (future.isDone()) {
            return zzgeq.zza(future);
        }
        throw new IllegalStateException(zzfwg.zzb("Future was expected to be done: %s", future));
    }

    public static Object zzq(Future future) {
        try {
            return zzgeq.zza(future);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error) {
                throw new zzgdc((Error) e.getCause());
            }
            throw new zzgep(e.getCause());
        }
    }

    public static void zzr(C5537OooOoOO oooOoOO, zzgdj zzgdj, Executor executor) {
        zzgdj.getClass();
        oooOoOO.addListener(new zzgdk(oooOoOO, zzgdj), executor);
    }
}
