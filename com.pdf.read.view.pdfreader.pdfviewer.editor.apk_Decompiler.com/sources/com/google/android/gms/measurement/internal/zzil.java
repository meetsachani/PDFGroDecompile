package com.google.android.gms.measurement.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class zzil extends zzjr {
    /* access modifiers changed from: private */
    public static final AtomicLong zza = new AtomicLong(Long.MIN_VALUE);
    /* access modifiers changed from: private */
    @Nullable
    public zzik zzb;
    /* access modifiers changed from: private */
    @Nullable
    public zzik zzc;
    private final PriorityBlockingQueue zzd = new PriorityBlockingQueue();
    private final BlockingQueue zze = new LinkedBlockingQueue();
    private final Thread.UncaughtExceptionHandler zzf = new zzii(this, "Thread death: Uncaught exception on worker thread");
    private final Thread.UncaughtExceptionHandler zzg = new zzii(this, "Thread death: Uncaught exception on network thread");
    /* access modifiers changed from: private */
    public final Object zzh = new Object();
    /* access modifiers changed from: private */
    public final Semaphore zzi = new Semaphore(2);
    /* access modifiers changed from: private */
    public volatile boolean zzj;

    public zzil(zzio zzio) {
        super(zzio);
    }

    private final void zzz(zzij zzij) {
        synchronized (this.zzh) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.zzd;
                priorityBlockingQueue.add(zzij);
                zzik zzik = this.zzb;
                if (zzik == null) {
                    zzik zzik2 = new zzik(this, "Measurement Worker", priorityBlockingQueue);
                    this.zzb = zzik2;
                    zzik2.setUncaughtExceptionHandler(this.zzf);
                    this.zzb.start();
                } else {
                    zzik.zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzaY() {
        if (Thread.currentThread() != this.zzc) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final boolean zzc() {
        return false;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:13|14|15|16) */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0016, code lost:
        r2.zzu.zzaW().zzk().zza("Timed out waiting for ".concat(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0029, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r4 = r2.zzu.zzaW().zzk();
        r4.zza("Interrupted waiting for " + r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0046, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0010, code lost:
        r3 = r3.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        if (r3 != null) goto L_0x0029;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x002c */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object zze(java.util.concurrent.atomic.AtomicReference r3, long r4, java.lang.String r6, java.lang.Runnable r7) {
        /*
            r2 = this;
            java.lang.String r0 = "Interrupted waiting for "
            monitor-enter(r3)
            com.google.android.gms.measurement.internal.zzio r1 = r2.zzu     // Catch:{ all -> 0x002a }
            com.google.android.gms.measurement.internal.zzil r1 = r1.zzaX()     // Catch:{ all -> 0x002a }
            r1.zzq(r7)     // Catch:{ all -> 0x002a }
            r3.wait(r4)     // Catch:{ InterruptedException -> 0x002c }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            java.lang.Object r3 = r3.get()
            if (r3 != 0) goto L_0x0029
            com.google.android.gms.measurement.internal.zzio r4 = r2.zzu
            com.google.android.gms.measurement.internal.zzhe r4 = r4.zzaW()
            com.google.android.gms.measurement.internal.zzhc r4 = r4.zzk()
            java.lang.String r5 = "Timed out waiting for "
            java.lang.String r5 = r5.concat(r6)
            r4.zza(r5)
        L_0x0029:
            return r3
        L_0x002a:
            r4 = move-exception
            goto L_0x0048
        L_0x002c:
            com.google.android.gms.measurement.internal.zzio r4 = r2.zzu     // Catch:{ all -> 0x002a }
            com.google.android.gms.measurement.internal.zzhe r4 = r4.zzaW()     // Catch:{ all -> 0x002a }
            com.google.android.gms.measurement.internal.zzhc r4 = r4.zzk()     // Catch:{ all -> 0x002a }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x002a }
            r5.<init>(r0)     // Catch:{ all -> 0x002a }
            r5.append(r6)     // Catch:{ all -> 0x002a }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x002a }
            r4.zza(r5)     // Catch:{ all -> 0x002a }
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            r3 = 0
            return r3
        L_0x0048:
            monitor-exit(r3)     // Catch:{ all -> 0x002a }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzil.zze(java.util.concurrent.atomic.AtomicReference, long, java.lang.String, java.lang.Runnable):java.lang.Object");
    }

    public final Future zzf(Callable callable) throws IllegalStateException {
        zzv();
        Preconditions.checkNotNull(callable);
        zzij zzij = new zzij(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.zzb) {
            if (!this.zzd.isEmpty()) {
                C5436HISPj7KHQ7.OooOOo0(this.zzu, "Callable skipped the worker queue.");
            }
            zzij.run();
        } else {
            zzz(zzij);
        }
        return zzij;
    }

    public final void zzg() {
        if (Thread.currentThread() != this.zzb) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final Future zzh(Callable callable) throws IllegalStateException {
        zzv();
        Preconditions.checkNotNull(callable);
        zzij zzij = new zzij(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.zzb) {
            zzij.run();
        } else {
            zzz(zzij);
        }
        return zzij;
    }

    public final void zzn() {
        if (Thread.currentThread() == this.zzb) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    public final void zzp(Runnable runnable) throws IllegalStateException {
        zzv();
        Preconditions.checkNotNull(runnable);
        zzij zzij = new zzij(this, runnable, false, "Task exception on network thread");
        synchronized (this.zzh) {
            try {
                BlockingQueue blockingQueue = this.zze;
                blockingQueue.add(zzij);
                zzik zzik = this.zzc;
                if (zzik == null) {
                    zzik zzik2 = new zzik(this, "Measurement Network", blockingQueue);
                    this.zzc = zzik2;
                    zzik2.setUncaughtExceptionHandler(this.zzg);
                    this.zzc.start();
                } else {
                    zzik.zza();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzq(Runnable runnable) throws IllegalStateException {
        zzv();
        Preconditions.checkNotNull(runnable);
        zzz(new zzij(this, runnable, false, "Task exception on worker thread"));
    }

    public final void zzr(Runnable runnable) throws IllegalStateException {
        zzv();
        Preconditions.checkNotNull(runnable);
        zzz(new zzij(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean zzt() {
        return Thread.currentThread() == this.zzc;
    }

    public final boolean zzu() {
        return Thread.currentThread() == this.zzb;
    }
}
