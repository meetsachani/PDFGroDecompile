package oOOO0O0O.o000O00O;

import androidx.concurrent.futures.DirectExecutor;
import androidx.concurrent.futures.HISPj7KHQ7;
import com.ironsource.d9;
import com.itextpdf.text.pdf.PdfBoolean;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;

public abstract class SJowARcXwM implements C5537OooOoOO {
    static final HISPj7KHQ7 ATOMIC_HELPER;
    static final boolean GENERATE_CANCELLATION_CAUSES = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", PdfBoolean.FALSE));
    private static final Object NULL = new Object();
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    private static final Logger log;
    volatile eyd3OXAZgV listeners;
    volatile Object value;
    volatile cWbN6pumKk waiters;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: oOOO0O0O.o000O00O.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: oOOO0O0O.o000O00O.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: oOOO0O0O.o000O00O.DxDJysLV5r} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.Class<oOOO0O0O.o000O00O.cWbN6pumKk> r0 = oOOO0O0O.o000O00O.cWbN6pumKk.class
            java.lang.String r1 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r2 = "false"
            java.lang.String r1 = java.lang.System.getProperty(r1, r2)
            boolean r1 = java.lang.Boolean.parseBoolean(r1)
            GENERATE_CANCELLATION_CAUSES = r1
            java.lang.Class<oOOO0O0O.o000O00O.SJowARcXwM> r1 = oOOO0O0O.o000O00O.SJowARcXwM.class
            java.lang.String r2 = r1.getName()
            java.util.logging.Logger r2 = java.util.logging.Logger.getLogger(r2)
            log = r2
            oOOO0O0O.o000O00O.DxDJysLV5r r2 = new oOOO0O0O.o000O00O.DxDJysLV5r     // Catch:{ all -> 0x0048 }
            java.lang.Class<java.lang.Thread> r3 = java.lang.Thread.class
            java.lang.String r4 = "HISPj7KHQ7"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r3, r4)     // Catch:{ all -> 0x0048 }
            java.lang.String r3 = "Wja3o2vx62"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r0, r3)     // Catch:{ all -> 0x0048 }
            java.lang.String r3 = "waiters"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch:{ all -> 0x0048 }
            java.lang.Class<oOOO0O0O.o000O00O.eyd3OXAZgV> r0 = oOOO0O0O.o000O00O.eyd3OXAZgV.class
            java.lang.String r3 = "listeners"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch:{ all -> 0x0048 }
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r3 = "value"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch:{ all -> 0x0048 }
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0048 }
            r0 = 0
            goto L_0x004e
        L_0x0048:
            r0 = move-exception
            oOOO0O0O.o000O00O.R7N8DF4OVS r2 = new oOOO0O0O.o000O00O.R7N8DF4OVS
            r2.<init>()
        L_0x004e:
            ATOMIC_HELPER = r2
            if (r0 == 0) goto L_0x005b
            java.util.logging.Logger r1 = log
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r3 = "SafeAtomicHelper is broken!"
            r1.log(r2, r3, r0)
        L_0x005b:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            NULL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O00O.SJowARcXwM.<clinit>():void");
    }

    public static Object DxDJysLV5r(Object obj) {
        if (obj instanceof Wja3o2vx62) {
            Throwable th = ((Wja3o2vx62) obj).Wja3o2vx62;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        } else if (obj instanceof HISPj7KHQ7) {
            throw new ExecutionException(((HISPj7KHQ7) obj).HISPj7KHQ7);
        } else if (obj == NULL) {
            return null;
        } else {
            return obj;
        }
    }

    public static <T> T checkNotNull(T t) {
        t.getClass();
        return t;
    }

    public static void complete(SJowARcXwM sJowARcXwM) {
        eyd3OXAZgV eyd3oxazgv;
        eyd3OXAZgV eyd3oxazgv2;
        eyd3OXAZgV eyd3oxazgv3 = null;
        while (true) {
            cWbN6pumKk cwbn6pumkk = sJowARcXwM.waiters;
            if (ATOMIC_HELPER.eyd3OXAZgV(sJowARcXwM, cwbn6pumkk, cWbN6pumKk.eyd3OXAZgV)) {
                while (cwbn6pumkk != null) {
                    Thread thread = cwbn6pumkk.HISPj7KHQ7;
                    if (thread != null) {
                        cwbn6pumkk.HISPj7KHQ7 = null;
                        LockSupport.unpark(thread);
                    }
                    cwbn6pumkk = cwbn6pumkk.Wja3o2vx62;
                }
                sJowARcXwM.afterDone();
                do {
                    eyd3oxazgv = sJowARcXwM.listeners;
                } while (!ATOMIC_HELPER.HISPj7KHQ7(sJowARcXwM, eyd3oxazgv, eyd3OXAZgV.DxDJysLV5r));
                while (true) {
                    eyd3oxazgv2 = eyd3oxazgv3;
                    eyd3oxazgv3 = eyd3oxazgv;
                    if (eyd3oxazgv3 == null) {
                        break;
                    }
                    eyd3oxazgv = eyd3oxazgv3.eyd3OXAZgV;
                    eyd3oxazgv3.eyd3OXAZgV = eyd3oxazgv2;
                }
                while (eyd3oxazgv2 != null) {
                    eyd3oxazgv3 = eyd3oxazgv2.eyd3OXAZgV;
                    Runnable runnable = eyd3oxazgv2.HISPj7KHQ7;
                    if (runnable instanceof BsUTWEAMAI) {
                        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) runnable;
                        sJowARcXwM = bsUTWEAMAI.o0000OO0;
                        if (sJowARcXwM.value == bsUTWEAMAI) {
                            if (ATOMIC_HELPER.Wja3o2vx62(sJowARcXwM, bsUTWEAMAI, getFutureValue(bsUTWEAMAI.o0000OO))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        eyd3OXAZgV(runnable, eyd3oxazgv2.Wja3o2vx62);
                    }
                    eyd3oxazgv2 = eyd3oxazgv3;
                }
                return;
            }
        }
    }

    public static void eyd3OXAZgV(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = log;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, e);
        }
    }

    public static Object getFutureValue(C5537OooOoOO oooOoOO) {
        if (oooOoOO instanceof SJowARcXwM) {
            Object obj = ((SJowARcXwM) oooOoOO).value;
            if (!(obj instanceof Wja3o2vx62)) {
                return obj;
            }
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
            return wja3o2vx62.HISPj7KHQ7 ? wja3o2vx62.Wja3o2vx62 != null ? new Wja3o2vx62(false, (CancellationException) wja3o2vx62.Wja3o2vx62) : Wja3o2vx62.DxDJysLV5r : obj;
        }
        boolean isCancelled = oooOoOO.isCancelled();
        if ((!GENERATE_CANCELLATION_CAUSES) && isCancelled) {
            return Wja3o2vx62.DxDJysLV5r;
        }
        try {
            Object uninterruptibly = getUninterruptibly(oooOoOO);
            return uninterruptibly == null ? NULL : uninterruptibly;
        } catch (ExecutionException e) {
            return new HISPj7KHQ7(e.getCause());
        } catch (CancellationException e2) {
            if (isCancelled) {
                return new Wja3o2vx62(false, e2);
            }
            return new HISPj7KHQ7(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + oooOoOO, e2));
        } catch (Throwable th) {
            return new HISPj7KHQ7(th);
        }
    }

    public static <V> V getUninterruptibly(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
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
        return v;
    }

    public final void BsUTWEAMAI(cWbN6pumKk cwbn6pumkk) {
        cwbn6pumkk.HISPj7KHQ7 = null;
        while (true) {
            cWbN6pumKk cwbn6pumkk2 = this.waiters;
            if (cwbn6pumkk2 != cWbN6pumKk.eyd3OXAZgV) {
                cWbN6pumKk cwbn6pumkk3 = null;
                while (cwbn6pumkk2 != null) {
                    cWbN6pumKk cwbn6pumkk4 = cwbn6pumkk2.Wja3o2vx62;
                    if (cwbn6pumkk2.HISPj7KHQ7 != null) {
                        cwbn6pumkk3 = cwbn6pumkk2;
                    } else if (cwbn6pumkk3 != null) {
                        cwbn6pumkk3.Wja3o2vx62 = cwbn6pumkk4;
                        if (cwbn6pumkk3.HISPj7KHQ7 == null) {
                        }
                    } else if (!ATOMIC_HELPER.eyd3OXAZgV(this, cwbn6pumkk2, cwbn6pumkk4)) {
                    }
                    cwbn6pumkk2 = cwbn6pumkk4;
                }
                return;
            }
            return;
        }
    }

    public final void Wja3o2vx62(StringBuilder sb) {
        try {
            Object uninterruptibly = getUninterruptibly(this);
            sb.append("SUCCESS, result=[");
            sb.append(uninterruptibly == this ? "this future" : String.valueOf(uninterruptibly));
            sb.append(d9.i.e);
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append(d9.i.e);
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public final void addListener(Runnable runnable, Executor executor) {
        checkNotNull(runnable);
        checkNotNull(executor);
        eyd3OXAZgV eyd3oxazgv = this.listeners;
        eyd3OXAZgV eyd3oxazgv2 = eyd3OXAZgV.DxDJysLV5r;
        if (eyd3oxazgv != eyd3oxazgv2) {
            eyd3OXAZgV eyd3oxazgv3 = new eyd3OXAZgV(runnable, executor);
            do {
                eyd3oxazgv3.eyd3OXAZgV = eyd3oxazgv;
                if (!ATOMIC_HELPER.HISPj7KHQ7(this, eyd3oxazgv, eyd3oxazgv3)) {
                    eyd3oxazgv = this.listeners;
                } else {
                    return;
                }
            } while (eyd3oxazgv != eyd3oxazgv2);
        }
        eyd3OXAZgV(runnable, executor);
    }

    public void afterDone() {
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.util.concurrent.Future, oOOO0O0O.o0Ooooo0.OooOoOO] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean cancel(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.value
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0008
            r3 = r1
            goto L_0x0009
        L_0x0008:
            r3 = r2
        L_0x0009:
            boolean r4 = r0 instanceof oOOO0O0O.o000O00O.BsUTWEAMAI
            r3 = r3 | r4
            if (r3 == 0) goto L_0x0061
            boolean r3 = GENERATE_CANCELLATION_CAUSES
            if (r3 == 0) goto L_0x001f
            oOOO0O0O.o000O00O.Wja3o2vx62 r3 = new oOOO0O0O.o000O00O.Wja3o2vx62
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r8, r4)
            goto L_0x0026
        L_0x001f:
            if (r8 == 0) goto L_0x0024
            oOOO0O0O.o000O00O.Wja3o2vx62 r3 = oOOO0O0O.o000O00O.Wja3o2vx62.eyd3OXAZgV
            goto L_0x0026
        L_0x0024:
            oOOO0O0O.o000O00O.Wja3o2vx62 r3 = oOOO0O0O.o000O00O.Wja3o2vx62.DxDJysLV5r
        L_0x0026:
            r4 = r7
            r5 = r2
        L_0x0028:
            oOOO0O0O.o000O00O.HISPj7KHQ7 r6 = ATOMIC_HELPER
            boolean r6 = r6.Wja3o2vx62(r4, r0, r3)
            if (r6 == 0) goto L_0x0059
            if (r8 == 0) goto L_0x0035
            r4.interruptTask()
        L_0x0035:
            complete(r4)
            boolean r4 = r0 instanceof oOOO0O0O.o000O00O.BsUTWEAMAI
            if (r4 == 0) goto L_0x0062
            oOOO0O0O.o000O00O.BsUTWEAMAI r0 = (oOOO0O0O.o000O00O.BsUTWEAMAI) r0
            oOOO0O0O.o0Ooooo0.OooOoOO r0 = r0.o0000OO
            boolean r4 = r0 instanceof oOOO0O0O.o000O00O.SJowARcXwM
            if (r4 == 0) goto L_0x0055
            r4 = r0
            oOOO0O0O.o000O00O.SJowARcXwM r4 = (oOOO0O0O.o000O00O.SJowARcXwM) r4
            java.lang.Object r0 = r4.value
            if (r0 != 0) goto L_0x004d
            r5 = r1
            goto L_0x004e
        L_0x004d:
            r5 = r2
        L_0x004e:
            boolean r6 = r0 instanceof oOOO0O0O.o000O00O.BsUTWEAMAI
            r5 = r5 | r6
            if (r5 == 0) goto L_0x0062
            r5 = r1
            goto L_0x0028
        L_0x0055:
            r0.cancel(r8)
            goto L_0x0062
        L_0x0059:
            java.lang.Object r0 = r4.value
            boolean r6 = r0 instanceof oOOO0O0O.o000O00O.BsUTWEAMAI
            if (r6 != 0) goto L_0x0028
            r1 = r5
            goto L_0x0062
        L_0x0061:
            r1 = r2
        L_0x0062:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O00O.SJowARcXwM.cancel(boolean):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0153  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) throws java.lang.InterruptedException, java.util.concurrent.TimeoutException, java.util.concurrent.ExecutionException {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L_0x015f
            java.lang.Object r6 = r0.value
            r8 = 1
            if (r6 == 0) goto L_0x0017
            r9 = r8
            goto L_0x0018
        L_0x0017:
            r9 = 0
        L_0x0018:
            boolean r10 = r6 instanceof oOOO0O0O.o000O00O.BsUTWEAMAI
            r10 = r10 ^ r8
            r9 = r9 & r10
            if (r9 == 0) goto L_0x0023
            java.lang.Object r1 = DxDJysLV5r(r6)
            return r1
        L_0x0023:
            r9 = 0
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 <= 0) goto L_0x002f
            long r11 = java.lang.System.nanoTime()
            long r11 = r11 + r4
            goto L_0x0030
        L_0x002f:
            r11 = r9
        L_0x0030:
            r13 = 1000(0x3e8, double:4.94E-321)
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 < 0) goto L_0x008b
            oOOO0O0O.o000O00O.cWbN6pumKk r6 = r0.waiters
            oOOO0O0O.o000O00O.cWbN6pumKk r15 = oOOO0O0O.o000O00O.cWbN6pumKk.eyd3OXAZgV
            if (r6 == r15) goto L_0x0084
            oOOO0O0O.o000O00O.cWbN6pumKk r7 = new oOOO0O0O.o000O00O.cWbN6pumKk
            r7.<init>()
        L_0x0041:
            oOOO0O0O.o000O00O.HISPj7KHQ7 r9 = ATOMIC_HELPER
            r9.DxDJysLV5r(r7, r6)
            boolean r6 = r9.eyd3OXAZgV(r0, r6, r7)
            if (r6 == 0) goto L_0x0080
        L_0x004c:
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L_0x0077
            java.lang.Object r4 = r0.value
            if (r4 == 0) goto L_0x005b
            r5 = r8
            goto L_0x005c
        L_0x005b:
            r5 = 0
        L_0x005c:
            boolean r6 = r4 instanceof oOOO0O0O.o000O00O.BsUTWEAMAI
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto L_0x0067
            java.lang.Object r1 = DxDJysLV5r(r4)
            return r1
        L_0x0067:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L_0x004c
            r0.BsUTWEAMAI(r7)
        L_0x0074:
            r6 = 0
            goto L_0x008c
        L_0x0077:
            r0.BsUTWEAMAI(r7)
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L_0x0080:
            oOOO0O0O.o000O00O.cWbN6pumKk r6 = r0.waiters
            if (r6 != r15) goto L_0x0041
        L_0x0084:
            java.lang.Object r1 = r0.value
            java.lang.Object r1 = DxDJysLV5r(r1)
            return r1
        L_0x008b:
            r6 = r9
        L_0x008c:
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L_0x00b5
            java.lang.Object r4 = r0.value
            if (r4 == 0) goto L_0x0096
            r5 = r8
            goto L_0x0097
        L_0x0096:
            r5 = 0
        L_0x0097:
            boolean r6 = r4 instanceof oOOO0O0O.o000O00O.BsUTWEAMAI
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto L_0x00a2
            java.lang.Object r1 = DxDJysLV5r(r4)
            return r1
        L_0x00a2:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L_0x00af
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto L_0x0074
        L_0x00af:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L_0x00b5:
            java.lang.String r6 = r19.toString()
            java.lang.String r7 = r22.toString()
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r9)
            java.lang.String r10 = "Waited "
            java.lang.String r11 = " "
            java.lang.StringBuilder r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r10, r11, r1)
            java.lang.String r2 = r22.toString()
            java.lang.String r2 = r2.toLowerCase(r9)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            long r9 = r4 + r13
            r17 = 0
            int r2 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r2 >= 0) goto L_0x0141
            java.lang.String r2 = " (plus "
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r2)
            long r4 = -r4
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r9 = r3.convert(r4, r2)
            long r2 = r3.toNanos(r9)
            long r4 = r4 - r2
            int r2 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r2 == 0) goto L_0x0100
            int r3 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r3 <= 0) goto L_0x00fd
            goto L_0x0100
        L_0x00fd:
            r16 = 0
            goto L_0x0102
        L_0x0100:
            r16 = r8
        L_0x0102:
            if (r2 <= 0) goto L_0x0125
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r9)
            r2.append(r11)
            r2.append(r7)
            java.lang.String r1 = r2.toString()
            if (r16 == 0) goto L_0x0121
            java.lang.String r2 = ","
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r2)
        L_0x0121:
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r11)
        L_0x0125:
            if (r16 == 0) goto L_0x013b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = " nanoseconds "
            r2.append(r1)
            java.lang.String r1 = r2.toString()
        L_0x013b:
            java.lang.String r2 = "delay)"
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r2)
        L_0x0141:
            boolean r2 = r19.isDone()
            if (r2 == 0) goto L_0x0153
            java.util.concurrent.TimeoutException r2 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = " but future completed as timeout expired"
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r3)
            r2.<init>(r1)
            throw r2
        L_0x0153:
            java.util.concurrent.TimeoutException r2 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = " for "
            java.lang.String r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r1, r3, r6)
            r2.<init>(r1)
            throw r2
        L_0x015f:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000O00O.SJowARcXwM.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public void interruptTask() {
    }

    public final boolean isCancelled() {
        return this.value instanceof Wja3o2vx62;
    }

    public final boolean isDone() {
        Object obj = this.value;
        return (!(obj instanceof BsUTWEAMAI)) & (obj != null);
    }

    public final void maybePropagateCancellationTo(Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(wasInterrupted());
        }
    }

    public String pendingToString() {
        Object obj = this.value;
        if (obj instanceof BsUTWEAMAI) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            C5537OooOoOO oooOoOO = ((BsUTWEAMAI) obj).o0000OO;
            return C2371HISPj7KHQ7.OooO0oO(sb, oooOoOO == this ? "this future" : String.valueOf(oooOoOO), d9.i.e);
        } else if (!(this instanceof ScheduledFuture)) {
            return null;
        } else {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
    }

    public boolean set(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.Wja3o2vx62(this, (Object) null, obj)) {
            return false;
        }
        complete(this);
        return true;
    }

    public boolean setException(Throwable th) {
        if (!ATOMIC_HELPER.Wja3o2vx62(this, (Object) null, new HISPj7KHQ7((Throwable) checkNotNull(th)))) {
            return false;
        }
        complete(this);
        return true;
    }

    public boolean setFuture(C5537OooOoOO oooOoOO) {
        BsUTWEAMAI bsUTWEAMAI;
        HISPj7KHQ7 hISPj7KHQ7;
        checkNotNull(oooOoOO);
        Object obj = this.value;
        if (obj == null) {
            if (oooOoOO.isDone()) {
                if (!ATOMIC_HELPER.Wja3o2vx62(this, (Object) null, getFutureValue(oooOoOO))) {
                    return false;
                }
                complete(this);
                return true;
            }
            bsUTWEAMAI = new BsUTWEAMAI(this, oooOoOO);
            if (ATOMIC_HELPER.Wja3o2vx62(this, (Object) null, bsUTWEAMAI)) {
                try {
                    oooOoOO.addListener(bsUTWEAMAI, DirectExecutor.INSTANCE);
                } catch (Throwable unused) {
                    hISPj7KHQ7 = HISPj7KHQ7.Wja3o2vx62;
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof Wja3o2vx62) {
            oooOoOO.cancel(((Wja3o2vx62) obj).HISPj7KHQ7);
        }
        return false;
        ATOMIC_HELPER.Wja3o2vx62(this, bsUTWEAMAI, hISPj7KHQ7);
        return true;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            Wja3o2vx62(sb);
        } else {
            try {
                str = pendingToString();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                C0810OooO0o.OooOOoo(sb, "PENDING, info=[", str, d9.i.e);
            } else if (isDone()) {
                Wja3o2vx62(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append(d9.i.e);
        return sb.toString();
    }

    public final boolean wasInterrupted() {
        Object obj = this.value;
        return (obj instanceof Wja3o2vx62) && ((Wja3o2vx62) obj).HISPj7KHQ7;
    }

    public final Object get() throws InterruptedException, ExecutionException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) && (!(obj2 instanceof BsUTWEAMAI))) {
                return DxDJysLV5r(obj2);
            }
            cWbN6pumKk cwbn6pumkk = this.waiters;
            cWbN6pumKk cwbn6pumkk2 = cWbN6pumKk.eyd3OXAZgV;
            if (cwbn6pumkk != cwbn6pumkk2) {
                cWbN6pumKk cwbn6pumkk3 = new cWbN6pumKk();
                do {
                    HISPj7KHQ7 hISPj7KHQ7 = ATOMIC_HELPER;
                    hISPj7KHQ7.DxDJysLV5r(cwbn6pumkk3, cwbn6pumkk);
                    if (hISPj7KHQ7.eyd3OXAZgV(this, cwbn6pumkk, cwbn6pumkk3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                BsUTWEAMAI(cwbn6pumkk3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof BsUTWEAMAI))));
                        return DxDJysLV5r(obj);
                    }
                    cwbn6pumkk = this.waiters;
                } while (cwbn6pumkk != cwbn6pumkk2);
            }
            return DxDJysLV5r(this.value);
        }
        throw new InterruptedException();
    }
}
