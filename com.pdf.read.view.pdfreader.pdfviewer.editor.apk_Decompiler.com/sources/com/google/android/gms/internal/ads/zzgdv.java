package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;

abstract class zzgdv extends AtomicReference implements Runnable {
    private static final Runnable zza = new zzgdt((zzgdu) null);
    private static final Runnable zzb = new zzgdt((zzgdu) null);

    private final void zzc(Thread thread) {
        Runnable runnable = (Runnable) get();
        zzgds zzgds = null;
        boolean z = false;
        int i = 0;
        while (true) {
            if (!(runnable instanceof zzgds)) {
                if (runnable != zzb) {
                    break;
                }
            } else {
                zzgds = (zzgds) runnable;
            }
            i++;
            if (i > 1000) {
                Runnable runnable2 = zzb;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z = Thread.interrupted() || z;
                    LockSupport.park(zzgds);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet((Object) null, currentThread)) {
            boolean z = !zzg();
            if (z) {
                try {
                    obj = zza();
                } catch (Throwable th) {
                    if (!compareAndSet(currentThread, zza)) {
                        zzc(currentThread);
                    }
                    zze((Object) null);
                    throw th;
                }
            }
            if (!compareAndSet(currentThread, zza)) {
                zzc(currentThread);
            }
            if (z) {
                zze(obj);
            }
        }
    }

    public final String toString() {
        Runnable runnable = (Runnable) get();
        return C0810OooO0o.OooO0oo(runnable == zza ? "running=[DONE]" : runnable instanceof zzgds ? "running=[INTERRUPTED]" : runnable instanceof Thread ? OooOOO0.OooO00o("running=[RUNNING ON ", ((Thread) runnable).getName(), d9.i.e) : "running=[NOT STARTED YET]", ", ", zzb());
    }

    public abstract Object zza() throws Exception;

    public abstract String zzb();

    public abstract void zzd(Throwable th);

    public abstract void zze(Object obj);

    public abstract boolean zzg();

    public final void zzh() {
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            zzgds zzgds = new zzgds(this, (zzgdu) null);
            zzgds.setExclusiveOwnerThread(Thread.currentThread());
            if (compareAndSet(runnable, zzgds)) {
                try {
                    Thread thread = (Thread) runnable;
                    thread.interrupt();
                    if (((Runnable) getAndSet(zza)) == zzb) {
                        LockSupport.unpark(thread);
                    }
                } catch (Throwable th) {
                    if (((Runnable) getAndSet(zza)) == zzb) {
                        LockSupport.unpark((Thread) runnable);
                    }
                    throw th;
                }
            }
        }
    }
}
