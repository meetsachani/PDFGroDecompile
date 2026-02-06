package com.google.android.gms.internal.ads;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.gms.internal.ads.zzgcb;
import com.ironsource.d9;
import com.itextpdf.text.pdf.PdfBoolean;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import sun.misc.Unsafe;

abstract class zzgcc<V> extends zzger implements C5537OooOoOO {
    private static final zza zzbi;
    static final Object zze = new Object();
    static final zzgdw zzf = new zzgdw(zzgcb.class);
    static final boolean zzg;
    volatile zzgcb.zzd listenersField;
    volatile Object valueField;
    volatile zze waitersField;

    abstract class zza {
        public /* synthetic */ zza(zzgcg zzgcg) {
        }

        public abstract zzgcb.zzd zza(zzgcc zzgcc, zzgcb.zzd zzd);

        public abstract zze zzb(zzgcc zzgcc, zze zze);

        public abstract void zzc(zze zze, zze zze2);

        public abstract void zzd(zze zze, Thread thread);

        public abstract boolean zze(zzgcc zzgcc, zzgcb.zzd zzd, zzgcb.zzd zzd2);

        public abstract boolean zzf(zzgcc zzgcc, Object obj, Object obj2);

        public abstract boolean zzg(zzgcc zzgcc, zze zze, zze zze2);
    }

    final class zzb extends zza {
        private static final AtomicReferenceFieldUpdater<zze, Thread> zza;
        private static final AtomicReferenceFieldUpdater<zze, zze> zzb;
        private static final AtomicReferenceFieldUpdater<? super zzgcc<?>, zze> zzc;
        private static final AtomicReferenceFieldUpdater<? super zzgcc<?>, zzgcb.zzd> zzd;
        private static final AtomicReferenceFieldUpdater<? super zzgcc<?>, Object> zze;

        static {
            Class<zze> cls = zze.class;
            zza = AtomicReferenceFieldUpdater.newUpdater(cls, Thread.class, "thread");
            zzb = AtomicReferenceFieldUpdater.newUpdater(cls, cls, "next");
            Class<zzgcc> cls2 = zzgcc.class;
            zzc = AtomicReferenceFieldUpdater.newUpdater(cls2, cls, "waitersField");
            zzd = AtomicReferenceFieldUpdater.newUpdater(cls2, zzgcb.zzd.class, "listenersField");
            zze = AtomicReferenceFieldUpdater.newUpdater(cls2, Object.class, "valueField");
        }

        private zzb() {
            throw null;
        }

        public final zzgcb.zzd zza(zzgcc zzgcc, zzgcb.zzd zzd2) {
            return zzd.getAndSet(zzgcc, zzd2);
        }

        public final zze zzb(zzgcc zzgcc, zze zze2) {
            return zzc.getAndSet(zzgcc, zze2);
        }

        public final void zzc(zze zze2, zze zze3) {
            zzb.lazySet(zze2, zze3);
        }

        public final void zzd(zze zze2, Thread thread) {
            zza.lazySet(zze2, thread);
        }

        public final boolean zze(zzgcc zzgcc, zzgcb.zzd zzd2, zzgcb.zzd zzd3) {
            return zzgcd.zza(zzd, zzgcc, zzd2, zzd3);
        }

        public final boolean zzf(zzgcc zzgcc, Object obj, Object obj2) {
            return zzgcd.zza(zze, zzgcc, obj, obj2);
        }

        public final boolean zzg(zzgcc zzgcc, zze zze2, zze zze3) {
            return zzgcd.zza(zzc, zzgcc, zze2, zze3);
        }

        public /* synthetic */ zzb(zzgcg zzgcg) {
            super((zzgcg) null);
        }
    }

    final class zzc extends zza {
        private zzc() {
            throw null;
        }

        public final zzgcb.zzd zza(zzgcc zzgcc, zzgcb.zzd zzd) {
            zzgcb.zzd zzd2;
            synchronized (zzgcc) {
                try {
                    zzd2 = zzgcc.listenersField;
                    if (zzd2 != zzd) {
                        zzgcc.listenersField = zzd;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zzd2;
        }

        public final zze zzb(zzgcc zzgcc, zze zze) {
            zze zze2;
            synchronized (zzgcc) {
                try {
                    zze2 = zzgcc.waitersField;
                    if (zze2 != zze) {
                        zzgcc.waitersField = zze;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return zze2;
        }

        public final void zzc(zze zze, zze zze2) {
            zze.next = zze2;
        }

        public final void zzd(zze zze, Thread thread) {
            zze.thread = thread;
        }

        public final boolean zze(zzgcc zzgcc, zzgcb.zzd zzd, zzgcb.zzd zzd2) {
            synchronized (zzgcc) {
                try {
                    if (zzgcc.listenersField != zzd) {
                        return false;
                    }
                    zzgcc.listenersField = zzd2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean zzf(zzgcc zzgcc, Object obj, Object obj2) {
            synchronized (zzgcc) {
                try {
                    if (zzgcc.valueField != obj) {
                        return false;
                    }
                    zzgcc.valueField = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final boolean zzg(zzgcc zzgcc, zze zze, zze zze2) {
            synchronized (zzgcc) {
                try {
                    if (zzgcc.waitersField != zze) {
                        return false;
                    }
                    zzgcc.waitersField = zze2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ zzc(zzgcg zzgcg) {
            super((zzgcg) null);
        }
    }

    final class zzd extends zza {
        static final Unsafe zza;
        static final long zzb;
        static final long zzc;
        static final long zzd;
        static final long zze;
        static final long zzf;
        public static final /* synthetic */ int zzg = 0;

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x005a, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0066, code lost:
            throw new java.lang.RuntimeException("Could not initialize intrinsics", r0.getCause());
         */
        /* JADX WARNING: Code restructure failed: missing block: B:4:?, code lost:
            r1 = (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new com.google.android.gms.internal.ads.zzgcf());
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0007 */
        static {
            /*
                java.lang.Class<com.google.android.gms.internal.ads.zzgcc$zze> r0 = com.google.android.gms.internal.ads.zzgcc.zze.class
                sun.misc.Unsafe r1 = sun.misc.Unsafe.getUnsafe()     // Catch:{ SecurityException -> 0x0007 }
                goto L_0x0012
            L_0x0007:
                com.google.android.gms.internal.ads.zzgcf r1 = new com.google.android.gms.internal.ads.zzgcf     // Catch:{ PrivilegedActionException -> 0x005a }
                r1.<init>()     // Catch:{ PrivilegedActionException -> 0x005a }
                java.lang.Object r1 = java.security.AccessController.doPrivileged(r1)     // Catch:{ PrivilegedActionException -> 0x005a }
                sun.misc.Unsafe r1 = (sun.misc.Unsafe) r1     // Catch:{ PrivilegedActionException -> 0x005a }
            L_0x0012:
                java.lang.Class<com.google.android.gms.internal.ads.zzgcc> r2 = com.google.android.gms.internal.ads.zzgcc.class
                java.lang.String r3 = "waitersField"
                java.lang.reflect.Field r3 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r3 = r1.objectFieldOffset(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zzc = r3     // Catch:{ NoSuchFieldException -> 0x0053 }
                java.lang.String r3 = "listenersField"
                java.lang.reflect.Field r3 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r3 = r1.objectFieldOffset(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zzb = r3     // Catch:{ NoSuchFieldException -> 0x0053 }
                java.lang.String r3 = "valueField"
                java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r2 = r1.objectFieldOffset(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zzd = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
                java.lang.String r2 = "thread"
                java.lang.reflect.Field r2 = r0.getDeclaredField(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r2 = r1.objectFieldOffset(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zze = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
                java.lang.String r2 = "next"
                java.lang.reflect.Field r0 = r0.getDeclaredField(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
                long r2 = r1.objectFieldOffset(r0)     // Catch:{ NoSuchFieldException -> 0x0053 }
                zzf = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
                zza = r1     // Catch:{ NoSuchFieldException -> 0x0053 }
                return
            L_0x0053:
                r0 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                r1.<init>(r0)
                throw r1
            L_0x005a:
                r0 = move-exception
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                java.lang.String r2 = "Could not initialize intrinsics"
                java.lang.Throwable r0 = r0.getCause()
                r1.<init>(r2, r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgcc.zzd.<clinit>():void");
        }

        private zzd() {
            throw null;
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public final com.google.android.gms.internal.ads.zzgcb.zzd zza(com.google.android.gms.internal.ads.zzgcc r3, com.google.android.gms.internal.ads.zzgcb.zzd r4) {
            /*
                r2 = this;
            L_0x0000:
                com.google.android.gms.internal.ads.zzgcb$zzd r0 = r3.listenersField
                if (r4 != r0) goto L_0x0005
                goto L_0x000b
            L_0x0005:
                boolean r1 = r2.zze(r3, r0, r4)
                if (r1 == 0) goto L_0x0000
            L_0x000b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgcc.zzd.zza(com.google.android.gms.internal.ads.zzgcc, com.google.android.gms.internal.ads.zzgcb$zzd):com.google.android.gms.internal.ads.zzgcb$zzd");
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public final com.google.android.gms.internal.ads.zzgcc.zze zzb(com.google.android.gms.internal.ads.zzgcc r3, com.google.android.gms.internal.ads.zzgcc.zze r4) {
            /*
                r2 = this;
            L_0x0000:
                com.google.android.gms.internal.ads.zzgcc$zze r0 = r3.waitersField
                if (r4 != r0) goto L_0x0005
                goto L_0x000b
            L_0x0005:
                boolean r1 = r2.zzg(r3, r0, r4)
                if (r1 == 0) goto L_0x0000
            L_0x000b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgcc.zzd.zzb(com.google.android.gms.internal.ads.zzgcc, com.google.android.gms.internal.ads.zzgcc$zze):com.google.android.gms.internal.ads.zzgcc$zze");
        }

        public final void zzc(zze zze2, zze zze3) {
            zza.putObject(zze2, zzf, zze3);
        }

        public final void zzd(zze zze2, Thread thread) {
            zza.putObject(zze2, zze, thread);
        }

        public final boolean zze(zzgcc zzgcc, zzgcb.zzd zzd2, zzgcb.zzd zzd3) {
            return zzgce.zza(zza, zzgcc, zzb, zzd2, zzd3);
        }

        public final boolean zzf(zzgcc zzgcc, Object obj, Object obj2) {
            return zzgce.zza(zza, zzgcc, zzd, obj, obj2);
        }

        public final boolean zzg(zzgcc zzgcc, zze zze2, zze zze3) {
            return zzgce.zza(zza, zzgcc, zzc, zze2, zze3);
        }

        public /* synthetic */ zzd(zzgcg zzgcg) {
            super((zzgcg) null);
        }
    }

    final class zze {
        static final zze zza = new zze(false);
        volatile zze next;
        volatile Thread thread;

        public zze(boolean z) {
        }

        public zze() {
            zzgcc.zzbi.zzd(this, Thread.currentThread());
        }
    }

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        zzb zzb2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", PdfBoolean.FALSE));
        } catch (SecurityException unused) {
            z = false;
        }
        zzg = z;
        String property = System.getProperty("java.runtime.name", "");
        if (property == null || property.contains(d9.d)) {
            try {
                zzb2 = new zzd((zzgcg) null);
            } catch (Error | Exception e) {
                try {
                    th = e;
                    th2 = null;
                    zzb2 = new zzb((zzgcg) null);
                } catch (Error | Exception e2) {
                    th = e;
                    th2 = e2;
                    zzb2 = new zzc((zzgcg) null);
                }
            }
        } else {
            try {
                zzb2 = new zzb((zzgcg) null);
            } catch (NoClassDefFoundError unused2) {
                zzb2 = new zzc((zzgcg) null);
            }
        }
        th2 = null;
        th = null;
        zzbi = zzb2;
        if (th2 != null) {
            zzgdw zzgdw = zzf;
            Logger zza2 = zzgdw.zza();
            Level level = Level.SEVERE;
            zza2.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th);
            zzgdw.zza().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th2);
        }
    }

    private final void zza(zze zze2) {
        zze2.thread = null;
        while (true) {
            zze zze3 = this.waitersField;
            if (zze3 != zze.zza) {
                zze zze4 = null;
                while (zze3 != null) {
                    zze zze5 = zze3.next;
                    if (zze3.thread != null) {
                        zze4 = zze3;
                    } else if (zze4 != null) {
                        zze4.next = zze5;
                        if (zze4.thread == null) {
                        }
                    } else if (!zzbi.zzg(this, zze3, zze5)) {
                    }
                    zze3 = zze5;
                }
                return;
            }
            return;
        }
    }

    public static boolean zzv(zzgcc zzgcc, Object obj, Object obj2) {
        return zzbi.zzf(zzgcc, obj, obj2);
    }

    public abstract /* synthetic */ void addListener(Runnable runnable, Executor executor);

    public final zzgcb.zzd zzp(zzgcb.zzd zzd2) {
        return zzbi.zza(this, zzd2);
    }

    public final Object zzq() throws InterruptedException, ExecutionException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.valueField;
            if ((obj2 != null) && zzgcb.zzm(obj2)) {
                return zzgcb.zzh(obj2);
            }
            zze zze2 = this.waitersField;
            if (zze2 != zze.zza) {
                zze zze3 = new zze();
                do {
                    zza zza2 = zzbi;
                    zza2.zzc(zze3, zze2);
                    if (zza2.zzg(this, zze2, zze3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.valueField;
                            } else {
                                zza(zze3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & zzgcb.zzm(obj)));
                        return zzgcb.zzh(obj);
                    }
                    zze2 = this.waitersField;
                } while (zze2 != zze.zza);
            }
            Object obj3 = this.valueField;
            Objects.requireNonNull(obj3);
            return zzgcb.zzh(obj3);
        }
        throw new InterruptedException();
    }

    public final Object zzr(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException, ExecutionException {
        long j2 = j;
        TimeUnit timeUnit2 = timeUnit;
        long nanos = timeUnit2.toNanos(j2);
        if (!Thread.interrupted()) {
            Object obj = this.valueField;
            boolean z = true;
            if ((obj != null) && zzgcb.zzm(obj)) {
                return zzgcb.zzh(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0;
            if (nanos >= 1000) {
                zze zze2 = this.waitersField;
                if (zze2 != zze.zza) {
                    zze zze3 = new zze();
                    do {
                        zza zza2 = zzbi;
                        zza2.zzc(zze3, zze2);
                        if (zza2.zzg(this, zze2, zze3)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.valueField;
                                    if ((obj2 != null) && zzgcb.zzm(obj2)) {
                                        return zzgcb.zzh(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    zza(zze3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            zza(zze3);
                        } else {
                            zze2 = this.waitersField;
                        }
                    } while (zze2 != zze.zza);
                }
                Object obj3 = this.valueField;
                Objects.requireNonNull(obj3);
                return zzgcb.zzh(obj3);
            }
            while (nanos > 0) {
                Object obj4 = this.valueField;
                if ((obj4 != null) && zzgcb.zzm(obj4)) {
                    return zzgcb.zzh(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String obj5 = toString();
            String obj6 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj6.toLowerCase(locale);
            String str = "Waited " + j2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String concat = str.concat(" (plus ");
                long j3 = -nanos;
                long convert = timeUnit2.convert(j3, TimeUnit.NANOSECONDS);
                long nanos2 = j3 - timeUnit2.toNanos(convert);
                int i = (convert > 0 ? 1 : (convert == 0 ? 0 : -1));
                if (i != 0 && nanos2 <= 1000) {
                    z = false;
                }
                if (i > 0) {
                    String str2 = concat + convert + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + lowerCase;
                    if (z) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
                if (z) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(C0810OooO0o.OooO0oo(str, " for ", obj5));
        }
        throw new InterruptedException();
    }

    public final void zzt() {
        for (zze zzb2 = zzbi.zzb(this, zze.zza); zzb2 != null; zzb2 = zzb2.next) {
            Thread thread = zzb2.thread;
            if (thread != null) {
                zzb2.thread = null;
                LockSupport.unpark(thread);
            }
        }
    }

    public final boolean zzu(zzgcb.zzd zzd2, zzgcb.zzd zzd3) {
        return zzbi.zze(this, zzd2, zzd3);
    }
}
