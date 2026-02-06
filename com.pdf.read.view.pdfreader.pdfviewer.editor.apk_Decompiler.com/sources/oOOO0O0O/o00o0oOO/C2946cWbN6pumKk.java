package oOOO0O0O.o00o0oOo;

import androidx.work.impl.utils.futures.HISPj7KHQ7;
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
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o00o0oOo.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C2946cWbN6pumKk implements C5537OooOoOO {
    private static final Object NULL = new Object();
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    private static final Logger log;
    public static final boolean o0000OOo = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", PdfBoolean.FALSE));
    public static final C8368OooOo0o o0000Oo0;
    public volatile C2945Wja3o2vx62 o0000OO;
    public volatile Object o0000OO0;
    public volatile C2944R7N8DF4OVS o0000OOO;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: oOOO0O0O.o00o0oOo.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: oOOO0O0O.o00o0oOo.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: oOOO0O0O.o00o0oOo.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.Class<oOOO0O0O.o00o0oOo.R7N8DF4OVS> r0 = oOOO0O0O.o00o0oOo.C2944R7N8DF4OVS.class
            java.lang.String r1 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r2 = "false"
            java.lang.String r1 = java.lang.System.getProperty(r1, r2)
            boolean r1 = java.lang.Boolean.parseBoolean(r1)
            o0000OOo = r1
            java.lang.Class<oOOO0O0O.o00o0oOo.cWbN6pumKk> r1 = oOOO0O0O.o00o0oOo.C2946cWbN6pumKk.class
            java.lang.String r2 = r1.getName()
            java.util.logging.Logger r2 = java.util.logging.Logger.getLogger(r2)
            log = r2
            oOOO0O0O.o00o0oOo.eyd3OXAZgV r2 = new oOOO0O0O.o00o0oOo.eyd3OXAZgV     // Catch:{ all -> 0x0048 }
            java.lang.Class<java.lang.Thread> r3 = java.lang.Thread.class
            java.lang.String r4 = "HISPj7KHQ7"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r3, r4)     // Catch:{ all -> 0x0048 }
            java.lang.String r3 = "Wja3o2vx62"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r0, r3)     // Catch:{ all -> 0x0048 }
            java.lang.String r3 = "o0000OOO"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch:{ all -> 0x0048 }
            java.lang.Class<oOOO0O0O.o00o0oOo.Wja3o2vx62> r0 = oOOO0O0O.o00o0oOo.C2945Wja3o2vx62.class
            java.lang.String r3 = "o0000OO"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch:{ all -> 0x0048 }
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r3 = "o0000OO0"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r0, r3)     // Catch:{ all -> 0x0048 }
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0048 }
            r0 = 0
            goto L_0x004e
        L_0x0048:
            r0 = move-exception
            oOOO0O0O.o00o0oOo.BsUTWEAMAI r2 = new oOOO0O0O.o00o0oOo.BsUTWEAMAI
            r2.<init>()
        L_0x004e:
            o0000Oo0 = r2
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0oOo.C2946cWbN6pumKk.<clinit>():void");
    }

    public static Object BsUTWEAMAI(Object obj) {
        if (obj instanceof C2943HISPj7KHQ7) {
            Throwable th = ((C2943HISPj7KHQ7) obj).Wja3o2vx62;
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

    public static void DxDJysLV5r(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            Logger logger = log;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, e);
        }
    }

    public static Object R7N8DF4OVS(C5537OooOoOO oooOoOO) {
        if (oooOoOO instanceof C2946cWbN6pumKk) {
            Object obj = ((C2946cWbN6pumKk) oooOoOO).o0000OO0;
            if (!(obj instanceof C2943HISPj7KHQ7)) {
                return obj;
            }
            C2943HISPj7KHQ7 hISPj7KHQ7 = (C2943HISPj7KHQ7) obj;
            return hISPj7KHQ7.HISPj7KHQ7 ? hISPj7KHQ7.Wja3o2vx62 != null ? new C2943HISPj7KHQ7(false, (CancellationException) hISPj7KHQ7.Wja3o2vx62) : C2943HISPj7KHQ7.DxDJysLV5r : obj;
        }
        boolean isCancelled = oooOoOO.isCancelled();
        if ((!o0000OOo) && isCancelled) {
            return C2943HISPj7KHQ7.DxDJysLV5r;
        }
        try {
            Object cWbN6pumKk = cWbN6pumKk(oooOoOO);
            return cWbN6pumKk == null ? NULL : cWbN6pumKk;
        } catch (ExecutionException e) {
            return new HISPj7KHQ7(e.getCause());
        } catch (CancellationException e2) {
            if (isCancelled) {
                return new C2943HISPj7KHQ7(false, e2);
            }
            return new HISPj7KHQ7(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + oooOoOO, e2));
        } catch (Throwable th) {
            return new HISPj7KHQ7(th);
        }
    }

    public static Object cWbN6pumKk(Future future) {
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

    public static void eyd3OXAZgV(C2946cWbN6pumKk cwbn6pumkk) {
        C2945Wja3o2vx62 wja3o2vx62;
        C2945Wja3o2vx62 wja3o2vx622;
        C2945Wja3o2vx62 wja3o2vx623 = null;
        while (true) {
            C2944R7N8DF4OVS r7n8df4ovs = cwbn6pumkk.o0000OOO;
            if (o0000Oo0.OooOOO0(cwbn6pumkk, r7n8df4ovs, C2944R7N8DF4OVS.eyd3OXAZgV)) {
                while (r7n8df4ovs != null) {
                    Thread thread = r7n8df4ovs.HISPj7KHQ7;
                    if (thread != null) {
                        r7n8df4ovs.HISPj7KHQ7 = null;
                        LockSupport.unpark(thread);
                    }
                    r7n8df4ovs = r7n8df4ovs.Wja3o2vx62;
                }
                do {
                    wja3o2vx62 = cwbn6pumkk.o0000OO;
                } while (!o0000Oo0.OooOO0O(cwbn6pumkk, wja3o2vx62, C2945Wja3o2vx62.DxDJysLV5r));
                while (true) {
                    wja3o2vx622 = wja3o2vx623;
                    wja3o2vx623 = wja3o2vx62;
                    if (wja3o2vx623 == null) {
                        break;
                    }
                    wja3o2vx62 = wja3o2vx623.eyd3OXAZgV;
                    wja3o2vx623.eyd3OXAZgV = wja3o2vx622;
                }
                while (wja3o2vx622 != null) {
                    wja3o2vx623 = wja3o2vx622.eyd3OXAZgV;
                    Runnable runnable = wja3o2vx622.HISPj7KHQ7;
                    if (runnable instanceof C2942DxDJysLV5r) {
                        C2942DxDJysLV5r dxDJysLV5r = (C2942DxDJysLV5r) runnable;
                        cwbn6pumkk = dxDJysLV5r.o0000OO0;
                        if (cwbn6pumkk.o0000OO0 == dxDJysLV5r) {
                            if (o0000Oo0.OooOO0o(cwbn6pumkk, dxDJysLV5r, R7N8DF4OVS(dxDJysLV5r.o0000OO))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        DxDJysLV5r(runnable, wja3o2vx622.Wja3o2vx62);
                    }
                    wja3o2vx622 = wja3o2vx623;
                }
                return;
            }
        }
    }

    public boolean OooO00o(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!o0000Oo0.OooOO0o(this, (Object) null, obj)) {
            return false;
        }
        eyd3OXAZgV(this);
        return true;
    }

    public final void OyIbF7L6XB(C2944R7N8DF4OVS r7n8df4ovs) {
        r7n8df4ovs.HISPj7KHQ7 = null;
        while (true) {
            C2944R7N8DF4OVS r7n8df4ovs2 = this.o0000OOO;
            if (r7n8df4ovs2 != C2944R7N8DF4OVS.eyd3OXAZgV) {
                C2944R7N8DF4OVS r7n8df4ovs3 = null;
                while (r7n8df4ovs2 != null) {
                    C2944R7N8DF4OVS r7n8df4ovs4 = r7n8df4ovs2.Wja3o2vx62;
                    if (r7n8df4ovs2.HISPj7KHQ7 != null) {
                        r7n8df4ovs3 = r7n8df4ovs2;
                    } else if (r7n8df4ovs3 != null) {
                        r7n8df4ovs3.Wja3o2vx62 = r7n8df4ovs4;
                        if (r7n8df4ovs3.HISPj7KHQ7 == null) {
                        }
                    } else if (!o0000Oo0.OooOOO0(this, r7n8df4ovs2, r7n8df4ovs4)) {
                    }
                    r7n8df4ovs2 = r7n8df4ovs4;
                }
                return;
            }
            return;
        }
    }

    public final String SJowARcXwM() {
        Object obj = this.o0000OO0;
        if (obj instanceof C2942DxDJysLV5r) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            C5537OooOoOO oooOoOO = ((C2942DxDJysLV5r) obj).o0000OO;
            return C2371HISPj7KHQ7.OooO0oO(sb, oooOoOO == this ? "this future" : String.valueOf(oooOoOO), d9.i.e);
        } else if (!(this instanceof ScheduledFuture)) {
            return null;
        } else {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
    }

    public final void Wja3o2vx62(StringBuilder sb) {
        try {
            Object cWbN6pumKk = cWbN6pumKk(this);
            sb.append("SUCCESS, result=[");
            sb.append(cWbN6pumKk == this ? "this future" : String.valueOf(cWbN6pumKk));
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
        runnable.getClass();
        executor.getClass();
        C2945Wja3o2vx62 wja3o2vx62 = this.o0000OO;
        C2945Wja3o2vx62 wja3o2vx622 = C2945Wja3o2vx62.DxDJysLV5r;
        if (wja3o2vx62 != wja3o2vx622) {
            C2945Wja3o2vx62 wja3o2vx623 = new C2945Wja3o2vx62(runnable, executor);
            do {
                wja3o2vx623.eyd3OXAZgV = wja3o2vx62;
                if (!o0000Oo0.OooOO0O(this, wja3o2vx62, wja3o2vx623)) {
                    wja3o2vx62 = this.o0000OO;
                } else {
                    return;
                }
            } while (wja3o2vx62 != wja3o2vx622);
        }
        DxDJysLV5r(runnable, executor);
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.util.concurrent.Future, oOOO0O0O.o0Ooooo0.OooOoOO] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean cancel(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.o0000OO0
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L_0x0008
            r3 = r1
            goto L_0x0009
        L_0x0008:
            r3 = r2
        L_0x0009:
            boolean r4 = r0 instanceof oOOO0O0O.o00o0oOo.C2942DxDJysLV5r
            r3 = r3 | r4
            if (r3 == 0) goto L_0x005c
            boolean r3 = o0000OOo
            if (r3 == 0) goto L_0x001f
            oOOO0O0O.o00o0oOo.HISPj7KHQ7 r3 = new oOOO0O0O.o00o0oOo.HISPj7KHQ7
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r8, r4)
            goto L_0x0026
        L_0x001f:
            if (r8 == 0) goto L_0x0024
            oOOO0O0O.o00o0oOo.HISPj7KHQ7 r3 = oOOO0O0O.o00o0oOo.C2943HISPj7KHQ7.eyd3OXAZgV
            goto L_0x0026
        L_0x0024:
            oOOO0O0O.o00o0oOo.HISPj7KHQ7 r3 = oOOO0O0O.o00o0oOo.C2943HISPj7KHQ7.DxDJysLV5r
        L_0x0026:
            r4 = r7
            r5 = r2
        L_0x0028:
            oOOO0O0O.oO0oOoO0.OooOo0o r6 = o0000Oo0
            boolean r6 = r6.OooOO0o(r4, r0, r3)
            if (r6 == 0) goto L_0x0054
            eyd3OXAZgV(r4)
            boolean r4 = r0 instanceof oOOO0O0O.o00o0oOo.C2942DxDJysLV5r
            if (r4 == 0) goto L_0x005d
            oOOO0O0O.o00o0oOo.DxDJysLV5r r0 = (oOOO0O0O.o00o0oOo.C2942DxDJysLV5r) r0
            oOOO0O0O.o0Ooooo0.OooOoOO r0 = r0.o0000OO
            boolean r4 = r0 instanceof oOOO0O0O.o00o0oOo.C2946cWbN6pumKk
            if (r4 == 0) goto L_0x0050
            r4 = r0
            oOOO0O0O.o00o0oOo.cWbN6pumKk r4 = (oOOO0O0O.o00o0oOo.C2946cWbN6pumKk) r4
            java.lang.Object r0 = r4.o0000OO0
            if (r0 != 0) goto L_0x0048
            r5 = r1
            goto L_0x0049
        L_0x0048:
            r5 = r2
        L_0x0049:
            boolean r6 = r0 instanceof oOOO0O0O.o00o0oOo.C2942DxDJysLV5r
            r5 = r5 | r6
            if (r5 == 0) goto L_0x005d
            r5 = r1
            goto L_0x0028
        L_0x0050:
            r0.cancel(r8)
            goto L_0x005d
        L_0x0054:
            java.lang.Object r0 = r4.o0000OO0
            boolean r6 = r0 instanceof oOOO0O0O.o00o0oOo.C2942DxDJysLV5r
            if (r6 != 0) goto L_0x0028
            r1 = r5
            goto L_0x005d
        L_0x005c:
            r1 = r2
        L_0x005d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0oOo.C2946cWbN6pumKk.cancel(boolean):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0153  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L_0x015f
            java.lang.Object r6 = r0.o0000OO0
            r8 = 1
            if (r6 == 0) goto L_0x0017
            r9 = r8
            goto L_0x0018
        L_0x0017:
            r9 = 0
        L_0x0018:
            boolean r10 = r6 instanceof oOOO0O0O.o00o0oOo.C2942DxDJysLV5r
            r10 = r10 ^ r8
            r9 = r9 & r10
            if (r9 == 0) goto L_0x0023
            java.lang.Object r1 = BsUTWEAMAI(r6)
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
            oOOO0O0O.o00o0oOo.R7N8DF4OVS r6 = r0.o0000OOO
            oOOO0O0O.o00o0oOo.R7N8DF4OVS r15 = oOOO0O0O.o00o0oOo.C2944R7N8DF4OVS.eyd3OXAZgV
            if (r6 == r15) goto L_0x0084
            oOOO0O0O.o00o0oOo.R7N8DF4OVS r7 = new oOOO0O0O.o00o0oOo.R7N8DF4OVS
            r7.<init>()
        L_0x0041:
            oOOO0O0O.oO0oOoO0.OooOo0o r9 = o0000Oo0
            r9.OoooOO0(r7, r6)
            boolean r6 = r9.OooOOO0(r0, r6, r7)
            if (r6 == 0) goto L_0x0080
        L_0x004c:
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L_0x0077
            java.lang.Object r4 = r0.o0000OO0
            if (r4 == 0) goto L_0x005b
            r5 = r8
            goto L_0x005c
        L_0x005b:
            r5 = 0
        L_0x005c:
            boolean r6 = r4 instanceof oOOO0O0O.o00o0oOo.C2942DxDJysLV5r
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto L_0x0067
            java.lang.Object r1 = BsUTWEAMAI(r4)
            return r1
        L_0x0067:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L_0x004c
            r0.OyIbF7L6XB(r7)
        L_0x0074:
            r6 = 0
            goto L_0x008c
        L_0x0077:
            r0.OyIbF7L6XB(r7)
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L_0x0080:
            oOOO0O0O.o00o0oOo.R7N8DF4OVS r6 = r0.o0000OOO
            if (r6 != r15) goto L_0x0041
        L_0x0084:
            java.lang.Object r1 = r0.o0000OO0
            java.lang.Object r1 = BsUTWEAMAI(r1)
            return r1
        L_0x008b:
            r6 = r9
        L_0x008c:
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L_0x00b5
            java.lang.Object r4 = r0.o0000OO0
            if (r4 == 0) goto L_0x0096
            r5 = r8
            goto L_0x0097
        L_0x0096:
            r5 = 0
        L_0x0097:
            boolean r6 = r4 instanceof oOOO0O0O.o00o0oOo.C2942DxDJysLV5r
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto L_0x00a2
            java.lang.Object r1 = BsUTWEAMAI(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00o0oOo.C2946cWbN6pumKk.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final boolean isCancelled() {
        return this.o0000OO0 instanceof C2943HISPj7KHQ7;
    }

    public final boolean isDone() {
        Object obj = this.o0000OO0;
        return (!(obj instanceof C2942DxDJysLV5r)) & (obj != null);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.o0000OO0 instanceof C2943HISPj7KHQ7) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            Wja3o2vx62(sb);
        } else {
            try {
                str = SJowARcXwM();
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

    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.o0000OO0;
            if ((obj2 != null) && (!(obj2 instanceof C2942DxDJysLV5r))) {
                return BsUTWEAMAI(obj2);
            }
            C2944R7N8DF4OVS r7n8df4ovs = this.o0000OOO;
            C2944R7N8DF4OVS r7n8df4ovs2 = C2944R7N8DF4OVS.eyd3OXAZgV;
            if (r7n8df4ovs != r7n8df4ovs2) {
                C2944R7N8DF4OVS r7n8df4ovs3 = new C2944R7N8DF4OVS();
                do {
                    C8368OooOo0o oooOo0o = o0000Oo0;
                    oooOo0o.OoooOO0(r7n8df4ovs3, r7n8df4ovs);
                    if (oooOo0o.OooOOO0(this, r7n8df4ovs, r7n8df4ovs3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.o0000OO0;
                            } else {
                                OyIbF7L6XB(r7n8df4ovs3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof C2942DxDJysLV5r))));
                        return BsUTWEAMAI(obj);
                    }
                    r7n8df4ovs = this.o0000OOO;
                } while (r7n8df4ovs != r7n8df4ovs2);
            }
            return BsUTWEAMAI(this.o0000OO0);
        }
        throw new InterruptedException();
    }
}
