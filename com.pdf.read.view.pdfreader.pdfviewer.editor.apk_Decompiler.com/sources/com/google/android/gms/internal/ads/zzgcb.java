package com.google.android.gms.internal.ads;

import com.ironsource.d9;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public abstract class zzgcb<V> extends zzgcc<V> {

    final class zza {
        static final zza zza;
        static final zza zzb;
        final boolean zzc;
        final Throwable zzd;

        static {
            if (zzgcc.zzg) {
                zzb = null;
                zza = null;
                return;
            }
            zzb = new zza(false, (Throwable) null);
            zza = new zza(true, (Throwable) null);
        }

        public zza(boolean z, Throwable th) {
            this.zzc = z;
            this.zzd = th;
        }
    }

    final class zzb<V> implements Runnable {
        final zzgcb<V> zza;
        final C5537OooOoOO zzb;

        public zzb(zzgcb zzgcb, C5537OooOoOO oooOoOO) {
            this.zza = zzgcb;
            this.zzb = oooOoOO;
        }

        public final void run() {
            if (this.zza.valueField == this) {
                if (zzgcc.zzv(this.zza, this, zzgcb.zze(this.zzb))) {
                    zzgcb.zzx(this.zza, false);
                }
            }
        }
    }

    final class zzc {
        static final zzc zza = new zzc(new Throwable("Failure occurred while trying to finish a future.") {
            public final Throwable fillInStackTrace() {
                return this;
            }
        });
        static final zzc zzb = new zzc(new Throwable("Failure.exception is unexpectedly null.") {
            public final Throwable fillInStackTrace() {
                return this;
            }
        });
        final Throwable zzc;

        public zzc(Throwable th) {
            th.getClass();
            this.zzc = th;
        }
    }

    final class zzd {
        static final zzd zza = new zzd();
        zzd next;
        final Runnable zzb;
        final Executor zzc;

        public zzd() {
            this.zzb = null;
            this.zzc = null;
        }

        public zzd(Runnable runnable, Executor executor) {
            this.zzb = runnable;
            this.zzc = executor;
        }
    }

    interface zze<V> extends C5537OooOoOO {
        /* synthetic */ void addListener(Runnable runnable, Executor executor);
    }

    abstract class zzf<V> extends zzgcb<V> implements zze<V> {
    }

    /* access modifiers changed from: private */
    public static Object zze(C5537OooOoOO oooOoOO) {
        Throwable zzi;
        if (oooOoOO instanceof zze) {
            Object obj = ((zzgcb) oooOoOO).valueField;
            if (obj instanceof zza) {
                zza zza2 = (zza) obj;
                if (zza2.zzc) {
                    Throwable th = zza2.zzd;
                    obj = th != null ? new zza(false, th) : zza.zzb;
                }
            }
            Objects.requireNonNull(obj);
            return obj;
        } else if ((oooOoOO instanceof zzger) && (zzi = ((zzger) oooOoOO).zzi()) != null) {
            return new zzc(zzi);
        } else {
            boolean isCancelled = oooOoOO.isCancelled();
            if ((!zzgcc.zzg) && isCancelled) {
                zza zza3 = zza.zzb;
                Objects.requireNonNull(zza3);
                return zza3;
            }
            try {
                Object zzf2 = zzf(oooOoOO);
                return isCancelled ? new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(oooOoOO)))) : zzf2 == null ? zzgcc.zze : zzf2;
            } catch (ExecutionException e) {
                return isCancelled ? new zza(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(oooOoOO)), e)) : new zzc(e.getCause());
            } catch (CancellationException e2) {
                return !isCancelled ? new zzc(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(oooOoOO)), e2)) : new zza(false, e2);
            } catch (Exception e3) {
                e = e3;
                return new zzc(e);
            } catch (Error e4) {
                e = e4;
                return new zzc(e);
            }
        }
    }

    private static Object zzf(Future future) throws ExecutionException {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static Object zzh(Object obj) throws ExecutionException {
        if (obj instanceof zza) {
            Throwable th = ((zza) obj).zzd;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        } else if (obj instanceof zzc) {
            Throwable th2 = ((zzc) obj).zzc;
            if (th2 == null) {
                zzgcc.zzf.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                throw new ExecutionException(zzc.zzb.zzc);
            }
            throw new ExecutionException(th2);
        } else if (obj == zzgcc.zze) {
            return null;
        } else {
            return obj;
        }
    }

    public static boolean zzm(Object obj) {
        return !(obj instanceof zzb);
    }

    private final void zzw(StringBuilder sb) {
        try {
            Object zzf2 = zzf(this);
            sb.append("SUCCESS, result=[");
            if (zzf2 == null) {
                sb.append("null");
            } else if (zzf2 == this) {
                sb.append("this future");
            } else {
                sb.append(zzf2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(zzf2)));
            }
            sb.append(d9.i.e);
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append(d9.i.e);
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    /* access modifiers changed from: private */
    public static void zzx(zzgcb<V> zzgcb, boolean z) {
        zzd zzd2 = null;
        while (true) {
            zzgcb.zzt();
            if (z) {
                zzgcb.zzk();
            }
            zzgcb.zzb();
            zzd zzd3 = zzd2;
            zzd zzp = zzgcb.zzp(zzd.zza);
            zzd zzd4 = zzd3;
            while (zzp != null) {
                zzd zzd5 = zzp.next;
                zzp.next = zzd4;
                zzd4 = zzp;
                zzp = zzd5;
            }
            while (zzd4 != null) {
                Runnable runnable = zzd4.zzb;
                zzd2 = zzd4.next;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof zzb) {
                    zzb zzb2 = (zzb) runnable2;
                    zzgcb = zzb2.zza;
                    if (zzgcb.valueField == zzb2 && zzgcc.zzv(zzgcb, zzb2, zze(zzb2.zzb))) {
                        z = false;
                    }
                } else {
                    Executor executor = zzd4.zzc;
                    Objects.requireNonNull(executor);
                    zzy(runnable2, executor);
                }
                zzd4 = zzd2;
            }
            return;
        }
    }

    private static void zzy(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            zzgcc.zzf.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", OooOOO0.OooO0O0("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), e);
        }
    }

    public void addListener(Runnable runnable, Executor executor) {
        zzd zzd2;
        zzfvp.zzc(runnable, "Runnable was null.");
        zzfvp.zzc(executor, "Executor was null.");
        if (isDone() || (zzd2 = this.listenersField) == zzd.zza) {
            zzy(runnable, executor);
        }
        zzd zzd3 = new zzd(runnable, executor);
        do {
            zzd3.next = zzd2;
            if (!zzu(zzd2, zzd3)) {
                zzd2 = this.listenersField;
            } else {
                return;
            }
        } while (zzd2 != zzd.zza);
        zzy(runnable, executor);
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.util.concurrent.Future, oOOO0O0O.o0Ooooo0.OooOoOO] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean cancel(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.valueField
            boolean r1 = r0 instanceof com.google.android.gms.internal.ads.zzgcb.zzb
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x000a
            r4 = r3
            goto L_0x000b
        L_0x000a:
            r4 = r2
        L_0x000b:
            r1 = r1 | r4
            if (r1 == 0) goto L_0x0060
            boolean r1 = com.google.android.gms.internal.ads.zzgcc.zzg
            if (r1 == 0) goto L_0x001f
            com.google.android.gms.internal.ads.zzgcb$zza r1 = new com.google.android.gms.internal.ads.zzgcb$zza
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r1.<init>(r8, r4)
            goto L_0x0029
        L_0x001f:
            if (r8 == 0) goto L_0x0024
            com.google.android.gms.internal.ads.zzgcb$zza r1 = com.google.android.gms.internal.ads.zzgcb.zza.zza
            goto L_0x0026
        L_0x0024:
            com.google.android.gms.internal.ads.zzgcb$zza r1 = com.google.android.gms.internal.ads.zzgcb.zza.zzb
        L_0x0026:
            java.util.Objects.requireNonNull(r1)
        L_0x0029:
            r4 = r7
            r5 = r2
        L_0x002b:
            boolean r6 = com.google.android.gms.internal.ads.zzgcc.zzv(r4, r0, r1)
            if (r6 == 0) goto L_0x0057
            zzx(r4, r8)
            boolean r4 = r0 instanceof com.google.android.gms.internal.ads.zzgcb.zzb
            if (r4 == 0) goto L_0x0051
            com.google.android.gms.internal.ads.zzgcb$zzb r0 = (com.google.android.gms.internal.ads.zzgcb.zzb) r0
            oOOO0O0O.o0Ooooo0.OooOoOO r0 = r0.zzb
            boolean r4 = r0 instanceof com.google.android.gms.internal.ads.zzgcb.zze
            if (r4 == 0) goto L_0x0053
            r4 = r0
            com.google.android.gms.internal.ads.zzgcb r4 = (com.google.android.gms.internal.ads.zzgcb) r4
            java.lang.Object r0 = r4.valueField
            if (r0 != 0) goto L_0x0049
            r5 = r3
            goto L_0x004a
        L_0x0049:
            r5 = r2
        L_0x004a:
            boolean r6 = r0 instanceof com.google.android.gms.internal.ads.zzgcb.zzb
            r5 = r5 | r6
            if (r5 == 0) goto L_0x0051
            r5 = r3
            goto L_0x002b
        L_0x0051:
            r2 = r3
            goto L_0x0060
        L_0x0053:
            r0.cancel(r8)
            goto L_0x0051
        L_0x0057:
            java.lang.Object r0 = r4.valueField
            boolean r6 = zzm(r0)
            if (r6 == 0) goto L_0x002b
            r2 = r5
        L_0x0060:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgcb.cancel(boolean):boolean");
    }

    public Object get() throws InterruptedException, ExecutionException {
        return zzq();
    }

    public boolean isCancelled() {
        return this.valueField instanceof zza;
    }

    public boolean isDone() {
        Object obj = this.valueField;
        return (obj != null) & zzm(obj);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            zzw(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.valueField;
            if (obj instanceof zzb) {
                sb.append(", setFuture=[");
                C5537OooOoOO oooOoOO = ((zzb) obj).zzb;
                if (oooOoOO == this) {
                    try {
                        sb.append("this future");
                    } catch (Throwable th) {
                        zzgeg.zzb(th);
                        sb.append("Exception thrown from implementation: ");
                        sb.append(th.getClass());
                    }
                } else {
                    sb.append(oooOoOO);
                }
                sb.append(d9.i.e);
            } else {
                try {
                    str = zzfwg.zza(zza());
                } catch (Throwable th2) {
                    zzgeg.zzb(th2);
                    str = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (str != null) {
                    C0810OooO0o.OooOOoo(sb, ", info=[", str, d9.i.e);
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                zzw(sb);
            }
        }
        sb.append(d9.i.e);
        return sb.toString();
    }

    public String zza() {
        if (this instanceof ScheduledFuture) {
            return C0810OooO0o.OooO0oO("remaining delay=[", " ms]", ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS));
        }
        return null;
    }

    public void zzb() {
    }

    public boolean zzc(Object obj) {
        if (obj == null) {
            obj = zzgcc.zze;
        }
        if (!zzgcc.zzv(this, (Object) null, obj)) {
            return false;
        }
        zzx(this, false);
        return true;
    }

    public boolean zzd(Throwable th) {
        th.getClass();
        if (!zzgcc.zzv(this, (Object) null, new zzc(th))) {
            return false;
        }
        zzx(this, false);
        return true;
    }

    public final Throwable zzi() {
        if (!(this instanceof zze)) {
            return null;
        }
        Object obj = this.valueField;
        if (obj instanceof zzc) {
            return ((zzc) obj).zzc;
        }
        return null;
    }

    public void zzk() {
    }

    public final void zzl(Future future) {
        if ((future != null) && isCancelled()) {
            future.cancel(zzo());
        }
    }

    public final boolean zzn(C5537OooOoOO oooOoOO) {
        zzc zzc2;
        oooOoOO.getClass();
        Object obj = this.valueField;
        if (obj == null) {
            if (!oooOoOO.isDone()) {
                zzb zzb2 = new zzb(this, oooOoOO);
                if (zzgcc.zzv(this, (Object) null, zzb2)) {
                    try {
                        oooOoOO.addListener(zzb2, zzgdb.INSTANCE);
                    } catch (Throwable th) {
                        try {
                            zzc2 = new zzc(th);
                        } catch (Error | Exception unused) {
                            zzc2 = zzc.zza;
                        }
                        zzgcc.zzv(this, zzb2, zzc2);
                    }
                    return true;
                }
                obj = this.valueField;
            } else if (!zzgcc.zzv(this, (Object) null, zze(oooOoOO))) {
                return false;
            } else {
                zzx(this, false);
                return true;
            }
        }
        if (obj instanceof zza) {
            oooOoOO.cancel(((zza) obj).zzc);
        }
        return false;
    }

    public final boolean zzo() {
        Object obj = this.valueField;
        return (obj instanceof zza) && ((zza) obj).zzc;
    }

    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException, ExecutionException {
        return zzr(j, timeUnit);
    }
}
