package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

abstract class zzgcn extends zzgcs {
    private static final zzgdw zza = new zzgdw(zzgcn.class);
    private zzfyl zzb;
    private final boolean zzc;
    private final boolean zzd;

    public zzgcn(zzfyl zzfyl, boolean z, boolean z2) {
        super(zzfyl.size());
        this.zzb = zzfyl;
        this.zzc = z;
        this.zzd = z2;
    }

    private final void zzD(int i, Future future) {
        try {
            zzx(i, zzgeq.zza(future));
        } catch (ExecutionException e) {
            zzF(e.getCause());
        } catch (Throwable th) {
            zzF(th);
        }
    }

    /* access modifiers changed from: private */
    public final void zzE(zzfyl zzfyl) {
        int zzB = zzB();
        int i = 0;
        zzfvp.zzm(zzB >= 0, "Less than 0 remaining futures");
        if (zzB == 0) {
            if (zzfyl != null) {
                zzgaw zze = zzfyl.iterator();
                while (zze.hasNext()) {
                    Future future = (Future) zze.next();
                    if (!future.isCancelled()) {
                        zzD(i, future);
                    }
                    i++;
                }
            }
            this.seenExceptionsField = null;
            zzy();
            zzA(2);
        }
    }

    private final void zzF(Throwable th) {
        th.getClass();
        if (this.zzc && !zzd(th) && zzI(zzC(), th)) {
            zzG(th);
        } else if (th instanceof Error) {
            zzG(th);
        }
    }

    private static void zzG(Throwable th) {
        zza.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
    }

    /* access modifiers changed from: private */
    public final void zzH(int i, C5537OooOoOO oooOoOO) {
        try {
            if (oooOoOO.isCancelled()) {
                this.zzb = null;
                cancel(false);
            } else {
                zzD(i, oooOoOO);
            }
        } finally {
            zzE((zzfyl) null);
        }
    }

    private static boolean zzI(Set set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    public void zzA(int i) {
        this.zzb = null;
    }

    public final String zza() {
        zzfyl zzfyl = this.zzb;
        return zzfyl != null ? "futures=".concat(zzfyl.toString()) : super.zza();
    }

    public final void zzb() {
        zzfyl zzfyl = this.zzb;
        boolean z = true;
        zzA(1);
        boolean isCancelled = isCancelled();
        if (zzfyl == null) {
            z = false;
        }
        if (z && isCancelled) {
            boolean zzo = zzo();
            zzgaw zze = zzfyl.iterator();
            while (zze.hasNext()) {
                ((Future) zze.next()).cancel(zzo);
            }
        }
    }

    public final void zzw(Set set) {
        set.getClass();
        if (!isCancelled()) {
            Throwable zzi = zzi();
            Objects.requireNonNull(zzi);
            zzI(set, zzi);
        }
    }

    public abstract void zzx(int i, Object obj);

    public abstract void zzy();

    public final void zzz() {
        Objects.requireNonNull(this.zzb);
        if (this.zzb.isEmpty()) {
            zzy();
        } else if (this.zzc) {
            zzgaw zze = this.zzb.iterator();
            int i = 0;
            while (zze.hasNext()) {
                C5537OooOoOO oooOoOO = (C5537OooOoOO) zze.next();
                int i2 = i + 1;
                if (oooOoOO.isDone()) {
                    zzH(i, oooOoOO);
                } else {
                    oooOoOO.addListener(new zzgcl(this, i, oooOoOO), zzgdb.INSTANCE);
                }
                i = i2;
            }
        } else {
            zzfyl zzfyl = this.zzb;
            zzfyl zzfyl2 = true != this.zzd ? null : zzfyl;
            zzgcm zzgcm = new zzgcm(this, zzfyl2);
            zzgaw zze2 = zzfyl.iterator();
            while (zze2.hasNext()) {
                C5537OooOoOO oooOoOO2 = (C5537OooOoOO) zze2.next();
                if (oooOoOO2.isDone()) {
                    zzE(zzfyl2);
                } else {
                    oooOoOO2.addListener(zzgcm, zzgdb.INSTANCE);
                }
            }
        }
    }
}
