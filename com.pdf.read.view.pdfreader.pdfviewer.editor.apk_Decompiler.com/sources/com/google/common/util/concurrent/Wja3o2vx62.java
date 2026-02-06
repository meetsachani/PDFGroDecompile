package com.google.common.util.concurrent;

import com.ironsource.d9;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0Ooooo.C5515HISPj7KHQ7;
import oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI;
import oOOO0O0O.o0Ooooo0.C5518HISPj7KHQ7;
import oOOO0O0O.o0Ooooo0.C5520OooO0O0;
import oOOO0O0O.o0Ooooo0.C5535OooOoO;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.o0Ooooo0.C5547Wja3o2vx62;
import oOOO0O0O.o0Ooooo0.C5548cWbN6pumKk;
import oOOO0O0O.o0Ooooo0.C5549eyd3OXAZgV;

public abstract class Wja3o2vx62 extends C5515HISPj7KHQ7 implements C5537OooOoOO {
    /* access modifiers changed from: private */
    public static final C5518HISPj7KHQ7 ATOMIC_HELPER;
    private static final Object NULL = new Object();
    private static final long SPIN_THRESHOLD_NANOS = 1000;
    public static final C5535OooOoO o0000OO;
    public static final boolean o0000OO0;
    /* access modifiers changed from: private */
    public volatile C5549eyd3OXAZgV listeners;
    /* access modifiers changed from: private */
    public volatile Object value;
    /* access modifiers changed from: private */
    public volatile C5520OooO0O0 waiters;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: oOOO0O0O.o0Ooooo0.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: oOOO0O0O.o0Ooooo0.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: oOOO0O0O.o0Ooooo0.DxDJysLV5r} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v11, resolved type: oOOO0O0O.o0Ooooo0.DxDJysLV5r} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.Class<oOOO0O0O.o0Ooooo0.OooO0O0> r0 = oOOO0O0O.o0Ooooo0.C5520OooO0O0.class
            java.lang.String r1 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r2 = "false"
            java.lang.String r1 = java.lang.System.getProperty(r1, r2)     // Catch:{ SecurityException -> 0x000f }
            boolean r1 = java.lang.Boolean.parseBoolean(r1)     // Catch:{ SecurityException -> 0x000f }
            goto L_0x0010
        L_0x000f:
            r1 = 0
        L_0x0010:
            o0000OO0 = r1
            oOOO0O0O.o0Ooooo0.OooOoO r1 = new oOOO0O0O.o0Ooooo0.OooOoO
            java.lang.Class<com.google.common.util.concurrent.Wja3o2vx62> r2 = com.google.common.util.concurrent.Wja3o2vx62.class
            r1.<init>(r2)
            o0000OO = r1
            r1 = 0
            oOOO0O0O.o0Ooooo0.OooO00o r3 = new oOOO0O0O.o0Ooooo0.OooO00o     // Catch:{ Exception -> 0x0026, Error -> 0x0024 }
            r3.<init>()     // Catch:{ Exception -> 0x0026, Error -> 0x0024 }
            r0 = r3
            r3 = r1
            goto L_0x005d
        L_0x0024:
            r3 = move-exception
            goto L_0x0027
        L_0x0026:
            r3 = move-exception
        L_0x0027:
            oOOO0O0O.o0Ooooo0.DxDJysLV5r r10 = new oOOO0O0O.o0Ooooo0.DxDJysLV5r     // Catch:{ Exception -> 0x0056, Error -> 0x0053 }
            java.lang.Class<java.lang.Thread> r4 = java.lang.Thread.class
            java.lang.String r5 = "HISPj7KHQ7"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r4, r5)     // Catch:{ Exception -> 0x0056, Error -> 0x0053 }
            java.lang.String r4 = "Wja3o2vx62"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r0, r0, r4)     // Catch:{ Exception -> 0x0056, Error -> 0x0053 }
            java.lang.String r4 = "waiters"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r4)     // Catch:{ Exception -> 0x0056, Error -> 0x0053 }
            java.lang.Class<oOOO0O0O.o0Ooooo0.eyd3OXAZgV> r0 = oOOO0O0O.o0Ooooo0.C5549eyd3OXAZgV.class
            java.lang.String r4 = "listeners"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r4)     // Catch:{ Exception -> 0x0056, Error -> 0x0053 }
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r4 = "value"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r4)     // Catch:{ Exception -> 0x0056, Error -> 0x0053 }
            r4 = r10
            r4.<init>(r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x0056, Error -> 0x0053 }
            r0 = r10
            goto L_0x005d
        L_0x0053:
            r0 = move-exception
        L_0x0054:
            r1 = r0
            goto L_0x0058
        L_0x0056:
            r0 = move-exception
            goto L_0x0054
        L_0x0058:
            oOOO0O0O.o0Ooooo0.R7N8DF4OVS r0 = new oOOO0O0O.o0Ooooo0.R7N8DF4OVS
            r0.<init>()
        L_0x005d:
            ATOMIC_HELPER = r0
            if (r1 == 0) goto L_0x0077
            oOOO0O0O.o0Ooooo0.OooOoO r0 = o0000OO
            java.util.logging.Logger r2 = r0.HISPj7KHQ7()
            java.util.logging.Level r4 = java.util.logging.Level.SEVERE
            java.lang.String r5 = "UnsafeAtomicHelper is broken!"
            r2.log(r4, r5, r3)
            java.util.logging.Logger r0 = r0.HISPj7KHQ7()
            java.lang.String r2 = "SafeAtomicHelper is broken!"
            r0.log(r4, r2, r1)
        L_0x0077:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            NULL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.Wja3o2vx62.<clinit>():void");
    }

    public static void OooO0Oo(Wja3o2vx62 wja3o2vx62, boolean z) {
        C5549eyd3OXAZgV eyd3oxazgv = null;
        while (true) {
            wja3o2vx62.getClass();
            for (C5520OooO0O0 BsUTWEAMAI = ATOMIC_HELPER.BsUTWEAMAI(wja3o2vx62); BsUTWEAMAI != null; BsUTWEAMAI = BsUTWEAMAI.Wja3o2vx62) {
                Thread thread = BsUTWEAMAI.HISPj7KHQ7;
                if (thread != null) {
                    BsUTWEAMAI.HISPj7KHQ7 = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                wja3o2vx62.OooO();
                z = false;
            }
            wja3o2vx62.OooO0O0();
            C5549eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
            C5549eyd3OXAZgV DxDJysLV5r = ATOMIC_HELPER.DxDJysLV5r(wja3o2vx62);
            C5549eyd3OXAZgV eyd3oxazgv3 = eyd3oxazgv2;
            while (DxDJysLV5r != null) {
                C5549eyd3OXAZgV eyd3oxazgv4 = DxDJysLV5r.eyd3OXAZgV;
                DxDJysLV5r.eyd3OXAZgV = eyd3oxazgv3;
                eyd3oxazgv3 = DxDJysLV5r;
                DxDJysLV5r = eyd3oxazgv4;
            }
            while (true) {
                if (eyd3oxazgv3 != null) {
                    eyd3oxazgv = eyd3oxazgv3.eyd3OXAZgV;
                    Runnable runnable = eyd3oxazgv3.HISPj7KHQ7;
                    Objects.requireNonNull(runnable);
                    if (runnable instanceof C5516BsUTWEAMAI) {
                        C5516BsUTWEAMAI bsUTWEAMAI = (C5516BsUTWEAMAI) runnable;
                        wja3o2vx62 = bsUTWEAMAI.o0000OO0;
                        if (wja3o2vx62.value == bsUTWEAMAI) {
                            if (ATOMIC_HELPER.Wja3o2vx62(wja3o2vx62, bsUTWEAMAI, OooO0oO(bsUTWEAMAI.o0000OO))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        Executor executor = eyd3oxazgv3.Wja3o2vx62;
                        Objects.requireNonNull(executor);
                        OooO0o0(runnable, executor);
                    }
                    eyd3oxazgv3 = eyd3oxazgv;
                } else {
                    return;
                }
            }
        }
    }

    public static Object OooO0o(Object obj) {
        if (obj instanceof C5547Wja3o2vx62) {
            Throwable th = ((C5547Wja3o2vx62) obj).Wja3o2vx62;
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

    public static void OooO0o0(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            Logger HISPj7KHQ7 = o0000OO.HISPj7KHQ7();
            Level level = Level.SEVERE;
            HISPj7KHQ7.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, e);
        }
    }

    public static Object OooO0oO(C5537OooOoOO oooOoOO) {
        Throwable Wja3o2vx62;
        if (oooOoOO instanceof C5548cWbN6pumKk) {
            Object obj = ((Wja3o2vx62) oooOoOO).value;
            if (obj instanceof C5547Wja3o2vx62) {
                C5547Wja3o2vx62 wja3o2vx62 = (C5547Wja3o2vx62) obj;
                if (wja3o2vx62.HISPj7KHQ7) {
                    obj = wja3o2vx62.Wja3o2vx62 != null ? new C5547Wja3o2vx62(false, (RuntimeException) wja3o2vx62.Wja3o2vx62) : C5547Wja3o2vx62.DxDJysLV5r;
                }
            }
            Objects.requireNonNull(obj);
            return obj;
        } else if ((oooOoOO instanceof C5515HISPj7KHQ7) && (Wja3o2vx62 = ((C5515HISPj7KHQ7) oooOoOO).Wja3o2vx62()) != null) {
            return new HISPj7KHQ7(Wja3o2vx62);
        } else {
            boolean isCancelled = oooOoOO.isCancelled();
            if ((!o0000OO0) && isCancelled) {
                C5547Wja3o2vx62 wja3o2vx622 = C5547Wja3o2vx62.DxDJysLV5r;
                Objects.requireNonNull(wja3o2vx622);
                return wja3o2vx622;
            }
            try {
                Object OooO0oo = OooO0oo(oooOoOO);
                if (!isCancelled) {
                    return OooO0oo == null ? NULL : OooO0oo;
                }
                return new C5547Wja3o2vx62(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + oooOoOO));
            } catch (ExecutionException e) {
                if (!isCancelled) {
                    return new HISPj7KHQ7(e.getCause());
                }
                return new C5547Wja3o2vx62(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + oooOoOO, e));
            } catch (CancellationException e2) {
                if (isCancelled) {
                    return new C5547Wja3o2vx62(false, e2);
                }
                return new HISPj7KHQ7(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + oooOoOO, e2));
            } catch (Exception e3) {
                e = e3;
                return new HISPj7KHQ7(e);
            } catch (Error e4) {
                e = e4;
                return new HISPj7KHQ7(e);
            }
        }
    }

    public static Object OooO0oo(Future future) {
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

    public void OooO() {
    }

    public final void OooO00o(StringBuilder sb) {
        try {
            Object OooO0oo = OooO0oo(this);
            sb.append("SUCCESS, result=[");
            OooO0OO(OooO0oo, sb);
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

    public void OooO0O0() {
    }

    public final void OooO0OO(Object obj, StringBuilder sb) {
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    public final void OooOO0(Future future) {
        boolean z = false;
        if ((future != null) && isCancelled()) {
            Object obj = this.value;
            if ((obj instanceof C5547Wja3o2vx62) && ((C5547Wja3o2vx62) obj).HISPj7KHQ7) {
                z = true;
            }
            future.cancel(z);
        }
    }

    public String OooOO0O() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void OooOO0o(C5520OooO0O0 oooO0O0) {
        oooO0O0.HISPj7KHQ7 = null;
        while (true) {
            C5520OooO0O0 oooO0O02 = this.waiters;
            if (oooO0O02 != C5520OooO0O0.eyd3OXAZgV) {
                C5520OooO0O0 oooO0O03 = null;
                while (oooO0O02 != null) {
                    C5520OooO0O0 oooO0O04 = oooO0O02.Wja3o2vx62;
                    if (oooO0O02.HISPj7KHQ7 != null) {
                        oooO0O03 = oooO0O02;
                    } else if (oooO0O03 != null) {
                        oooO0O03.Wja3o2vx62 = oooO0O04;
                        if (oooO0O03.HISPj7KHQ7 == null) {
                        }
                    } else if (!ATOMIC_HELPER.eyd3OXAZgV(this, oooO0O02, oooO0O04)) {
                    }
                    oooO0O02 = oooO0O04;
                }
                return;
            }
            return;
        }
    }

    public boolean OooOOO(Throwable th) {
        th.getClass();
        if (!ATOMIC_HELPER.Wja3o2vx62(this, (Object) null, new HISPj7KHQ7(th))) {
            return false;
        }
        OooO0Oo(this, false);
        return true;
    }

    public boolean OooOOO0(Object obj) {
        if (obj == null) {
            obj = NULL;
        }
        if (!ATOMIC_HELPER.Wja3o2vx62(this, (Object) null, obj)) {
            return false;
        }
        OooO0Oo(this, false);
        return true;
    }

    public final boolean OooOOOO(C5537OooOoOO oooOoOO) {
        HISPj7KHQ7 hISPj7KHQ7;
        oooOoOO.getClass();
        Object obj = this.value;
        if (obj == null) {
            if (oooOoOO.isDone()) {
                if (!ATOMIC_HELPER.Wja3o2vx62(this, (Object) null, OooO0oO(oooOoOO))) {
                    return false;
                }
                OooO0Oo(this, false);
                return true;
            }
            C5516BsUTWEAMAI bsUTWEAMAI = new C5516BsUTWEAMAI(this, oooOoOO);
            if (ATOMIC_HELPER.Wja3o2vx62(this, (Object) null, bsUTWEAMAI)) {
                try {
                    oooOoOO.addListener(bsUTWEAMAI, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        hISPj7KHQ7 = new HISPj7KHQ7(th);
                    } catch (Error | Exception unused) {
                        hISPj7KHQ7 = HISPj7KHQ7.Wja3o2vx62;
                    }
                    ATOMIC_HELPER.Wja3o2vx62(this, bsUTWEAMAI, hISPj7KHQ7);
                }
                return true;
            }
            obj = this.value;
        }
        if (obj instanceof C5547Wja3o2vx62) {
            oooOoOO.cancel(((C5547Wja3o2vx62) obj).HISPj7KHQ7);
        }
        return false;
    }

    public final Throwable Wja3o2vx62() {
        if (!(this instanceof C5548cWbN6pumKk)) {
            return null;
        }
        Object obj = this.value;
        if (obj instanceof HISPj7KHQ7) {
            return ((HISPj7KHQ7) obj).HISPj7KHQ7;
        }
        return null;
    }

    public void addListener(Runnable runnable, Executor executor) {
        C5549eyd3OXAZgV eyd3oxazgv;
        C5549eyd3OXAZgV eyd3oxazgv2;
        C5505OooOOO0.OoooO0O(runnable, "Runnable was null.");
        C5505OooOOO0.OoooO0O(executor, "Executor was null.");
        if (isDone() || (eyd3oxazgv = this.listeners) == (eyd3oxazgv2 = C5549eyd3OXAZgV.DxDJysLV5r)) {
            OooO0o0(runnable, executor);
        }
        C5549eyd3OXAZgV eyd3oxazgv3 = new C5549eyd3OXAZgV(runnable, executor);
        do {
            eyd3oxazgv3.eyd3OXAZgV = eyd3oxazgv;
            if (!ATOMIC_HELPER.HISPj7KHQ7(this, eyd3oxazgv, eyd3oxazgv3)) {
                eyd3oxazgv = this.listeners;
            } else {
                return;
            }
        } while (eyd3oxazgv != eyd3oxazgv2);
        OooO0o0(runnable, executor);
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [java.util.concurrent.Future, oOOO0O0O.o0Ooooo0.OooOoOO] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean cancel(boolean r8) {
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
            boolean r4 = r0 instanceof oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI
            r3 = r3 | r4
            if (r3 == 0) goto L_0x005f
            boolean r3 = o0000OO0
            if (r3 == 0) goto L_0x001f
            oOOO0O0O.o0Ooooo0.Wja3o2vx62 r3 = new oOOO0O0O.o0Ooooo0.Wja3o2vx62
            java.util.concurrent.CancellationException r4 = new java.util.concurrent.CancellationException
            java.lang.String r5 = "Future.cancel() was called."
            r4.<init>(r5)
            r3.<init>(r8, r4)
            goto L_0x0029
        L_0x001f:
            if (r8 == 0) goto L_0x0024
            oOOO0O0O.o0Ooooo0.Wja3o2vx62 r3 = oOOO0O0O.o0Ooooo0.C5547Wja3o2vx62.eyd3OXAZgV
            goto L_0x0026
        L_0x0024:
            oOOO0O0O.o0Ooooo0.Wja3o2vx62 r3 = oOOO0O0O.o0Ooooo0.C5547Wja3o2vx62.DxDJysLV5r
        L_0x0026:
            java.util.Objects.requireNonNull(r3)
        L_0x0029:
            r4 = r7
            r5 = r2
        L_0x002b:
            oOOO0O0O.o0Ooooo0.HISPj7KHQ7 r6 = ATOMIC_HELPER
            boolean r6 = r6.Wja3o2vx62(r4, r0, r3)
            if (r6 == 0) goto L_0x0057
            OooO0Oo(r4, r8)
            boolean r4 = r0 instanceof oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI
            if (r4 == 0) goto L_0x0060
            oOOO0O0O.o0Ooooo0.BsUTWEAMAI r0 = (oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI) r0
            oOOO0O0O.o0Ooooo0.OooOoOO r0 = r0.o0000OO
            boolean r4 = r0 instanceof oOOO0O0O.o0Ooooo0.C5548cWbN6pumKk
            if (r4 == 0) goto L_0x0053
            r4 = r0
            com.google.common.util.concurrent.Wja3o2vx62 r4 = (com.google.common.util.concurrent.Wja3o2vx62) r4
            java.lang.Object r0 = r4.value
            if (r0 != 0) goto L_0x004b
            r5 = r1
            goto L_0x004c
        L_0x004b:
            r5 = r2
        L_0x004c:
            boolean r6 = r0 instanceof oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI
            r5 = r5 | r6
            if (r5 == 0) goto L_0x0060
            r5 = r1
            goto L_0x002b
        L_0x0053:
            r0.cancel(r8)
            goto L_0x0060
        L_0x0057:
            java.lang.Object r0 = r4.value
            boolean r6 = r0 instanceof oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI
            if (r6 != 0) goto L_0x002b
            r1 = r5
            goto L_0x0060
        L_0x005f:
            r1 = r2
        L_0x0060:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.Wja3o2vx62.cancel(boolean):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0157  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0163  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            long r4 = r3.toNanos(r1)
            boolean r6 = java.lang.Thread.interrupted()
            if (r6 != 0) goto L_0x016f
            java.lang.Object r6 = r0.value
            r8 = 1
            if (r6 == 0) goto L_0x0017
            r9 = r8
            goto L_0x0018
        L_0x0017:
            r9 = 0
        L_0x0018:
            boolean r10 = r6 instanceof oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI
            r10 = r10 ^ r8
            r9 = r9 & r10
            if (r9 == 0) goto L_0x0023
            java.lang.Object r1 = OooO0o(r6)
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
            if (r6 < 0) goto L_0x009b
            oOOO0O0O.o0Ooooo0.OooO0O0 r6 = r0.waiters
            oOOO0O0O.o0Ooooo0.OooO0O0 r15 = oOOO0O0O.o0Ooooo0.C5520OooO0O0.eyd3OXAZgV
            if (r6 == r15) goto L_0x0091
            oOOO0O0O.o0Ooooo0.OooO0O0 r7 = new oOOO0O0O.o0Ooooo0.OooO0O0
            r7.<init>()
        L_0x0041:
            oOOO0O0O.o0Ooooo0.HISPj7KHQ7 r9 = ATOMIC_HELPER
            r9.R7N8DF4OVS(r7, r6)
            oOOO0O0O.o0Ooooo0.HISPj7KHQ7 r9 = ATOMIC_HELPER
            boolean r6 = r9.eyd3OXAZgV(r0, r6, r7)
            if (r6 == 0) goto L_0x008d
        L_0x0050:
            r9 = 2147483647999999999(0x1dcd64ffffffffff, double:3.98785104510193E-165)
            long r4 = java.lang.Math.min(r4, r9)
            java.util.concurrent.locks.LockSupport.parkNanos(r0, r4)
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L_0x0084
            java.lang.Object r4 = r0.value
            if (r4 == 0) goto L_0x0068
            r5 = r8
            goto L_0x0069
        L_0x0068:
            r5 = 0
        L_0x0069:
            boolean r6 = r4 instanceof oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto L_0x0074
            java.lang.Object r1 = OooO0o(r4)
            return r1
        L_0x0074:
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            int r6 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r6 >= 0) goto L_0x0050
            r0.OooOO0o(r7)
        L_0x0081:
            r6 = 0
            goto L_0x009c
        L_0x0084:
            r0.OooOO0o(r7)
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L_0x008d:
            oOOO0O0O.o0Ooooo0.OooO0O0 r6 = r0.waiters
            if (r6 != r15) goto L_0x0041
        L_0x0091:
            java.lang.Object r1 = r0.value
            java.util.Objects.requireNonNull(r1)
            java.lang.Object r1 = OooO0o(r1)
            return r1
        L_0x009b:
            r6 = r9
        L_0x009c:
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L_0x00c5
            java.lang.Object r4 = r0.value
            if (r4 == 0) goto L_0x00a6
            r5 = r8
            goto L_0x00a7
        L_0x00a6:
            r5 = 0
        L_0x00a7:
            boolean r6 = r4 instanceof oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI
            r6 = r6 ^ r8
            r5 = r5 & r6
            if (r5 == 0) goto L_0x00b2
            java.lang.Object r1 = OooO0o(r4)
            return r1
        L_0x00b2:
            boolean r4 = java.lang.Thread.interrupted()
            if (r4 != 0) goto L_0x00bf
            long r4 = java.lang.System.nanoTime()
            long r4 = r11 - r4
            goto L_0x0081
        L_0x00bf:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        L_0x00c5:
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
            if (r2 >= 0) goto L_0x0151
            java.lang.String r2 = " (plus "
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r2)
            long r4 = -r4
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r9 = r3.convert(r4, r2)
            long r2 = r3.toNanos(r9)
            long r4 = r4 - r2
            int r2 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r2 == 0) goto L_0x0110
            int r3 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r3 <= 0) goto L_0x010d
            goto L_0x0110
        L_0x010d:
            r16 = 0
            goto L_0x0112
        L_0x0110:
            r16 = r8
        L_0x0112:
            if (r2 <= 0) goto L_0x0135
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r9)
            r2.append(r11)
            r2.append(r7)
            java.lang.String r1 = r2.toString()
            if (r16 == 0) goto L_0x0131
            java.lang.String r2 = ","
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r2)
        L_0x0131:
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r11)
        L_0x0135:
            if (r16 == 0) goto L_0x014b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r4)
            java.lang.String r1 = " nanoseconds "
            r2.append(r1)
            java.lang.String r1 = r2.toString()
        L_0x014b:
            java.lang.String r2 = "delay)"
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r2)
        L_0x0151:
            boolean r2 = r19.isDone()
            if (r2 == 0) goto L_0x0163
            java.util.concurrent.TimeoutException r2 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = " but future completed as timeout expired"
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r3)
            r2.<init>(r1)
            throw r2
        L_0x0163:
            java.util.concurrent.TimeoutException r2 = new java.util.concurrent.TimeoutException
            java.lang.String r3 = " for "
            java.lang.String r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oo(r1, r3, r6)
            r2.<init>(r1)
            throw r2
        L_0x016f:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.Wja3o2vx62.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public boolean isCancelled() {
        return this.value instanceof C5547Wja3o2vx62;
    }

    public boolean isDone() {
        Object obj = this.value;
        return (!(obj instanceof C5516BsUTWEAMAI)) & (obj != null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bf  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L_0x0021
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L_0x002c
        L_0x0021:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L_0x002c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            boolean r1 = r6.isCancelled()
            java.lang.String r2 = "]"
            if (r1 == 0) goto L_0x0050
            java.lang.String r1 = "CANCELLED"
            r0.append(r1)
            goto L_0x00c9
        L_0x0050:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L_0x005b
            r6.OooO00o(r0)
            goto L_0x00c9
        L_0x005b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.value
            boolean r4 = r3 instanceof oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L_0x0093
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            oOOO0O0O.o0Ooooo0.BsUTWEAMAI r3 = (oOOO0O0O.o0Ooooo0.C5516BsUTWEAMAI) r3
            oOOO0O0O.o0Ooooo0.OooOoOO r3 = r3.o0000OO
            if (r3 != r6) goto L_0x0081
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch:{ Exception -> 0x007f, StackOverflowError -> 0x007d }
            goto L_0x008f
        L_0x007d:
            r3 = move-exception
            goto L_0x0085
        L_0x007f:
            r3 = move-exception
            goto L_0x0085
        L_0x0081:
            r0.append(r3)     // Catch:{ Exception -> 0x007f, StackOverflowError -> 0x007d }
            goto L_0x008f
        L_0x0085:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L_0x008f:
            r0.append(r2)
            goto L_0x00b9
        L_0x0093:
            java.lang.String r3 = r6.OooOO0O()     // Catch:{ Exception -> 0x00a1, StackOverflowError -> 0x009f }
            boolean r4 = com.google.common.base.BsUTWEAMAI.eyd3OXAZgV(r3)     // Catch:{ Exception -> 0x00a1, StackOverflowError -> 0x009f }
            if (r4 == 0) goto L_0x00b2
            r3 = 0
            goto L_0x00b2
        L_0x009f:
            r3 = move-exception
            goto L_0x00a2
        L_0x00a1:
            r3 = move-exception
        L_0x00a2:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            java.lang.Class r3 = r3.getClass()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
        L_0x00b2:
            if (r3 == 0) goto L_0x00b9
            java.lang.String r4 = ", info=["
            oOOO0O0O.OoooOoo.C0810OooO0o.OooOOoo(r0, r4, r3, r2)
        L_0x00b9:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto L_0x00c9
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.OooO00o(r0)
        L_0x00c9:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.Wja3o2vx62.toString():java.lang.String");
    }

    public Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) && (!(obj2 instanceof C5516BsUTWEAMAI))) {
                return OooO0o(obj2);
            }
            C5520OooO0O0 oooO0O0 = this.waiters;
            C5520OooO0O0 oooO0O02 = C5520OooO0O0.eyd3OXAZgV;
            if (oooO0O0 != oooO0O02) {
                C5520OooO0O0 oooO0O03 = new C5520OooO0O0();
                do {
                    ATOMIC_HELPER.R7N8DF4OVS(oooO0O03, oooO0O0);
                    if (ATOMIC_HELPER.eyd3OXAZgV(this, oooO0O0, oooO0O03)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                OooOO0o(oooO0O03);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof C5516BsUTWEAMAI))));
                        return OooO0o(obj);
                    }
                    oooO0O0 = this.waiters;
                } while (oooO0O0 != oooO0O02);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return OooO0o(obj3);
        }
        throw new InterruptedException();
    }
}
