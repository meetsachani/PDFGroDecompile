package oOOO0O0O.oO0oo0;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oo00O.C8558OooO0Oo;
import oOOO0O0O.oO0oo00O.C8565OooOO0o;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8549eyd3OXAZgV implements Executor, Closeable {
    private static final long BLOCKING_MASK = 4398044413952L;
    private static final int BLOCKING_SHIFT = 21;
    private static final int CLAIMED = 0;
    private static final long CPU_PERMITS_MASK = 9223367638808264704L;
    private static final int CPU_PERMITS_SHIFT = 42;
    private static final long CREATED_MASK = 2097151;
    private static final int PARKED = -1;
    private static final long PARKED_INDEX_MASK = 2097151;
    private static final long PARKED_VERSION_INC = 2097152;
    private static final long PARKED_VERSION_MASK = -2097152;
    private static final int TERMINATED = 1;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _isTerminated$volatile$FU;
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater controlState$volatile$FU;
    public static final C8569OooOOOo o0000o0 = new C8569OooOOOo("NOT_IN_STACK");
    private static final /* synthetic */ AtomicLongFieldUpdater parkedWorkersStack$volatile$FU;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final int o0000OO;
    public final int o0000OO0;
    public final long o0000OOO;
    public final String o0000OOo;
    public final C8545R7N8DF4OVS o0000Oo;
    public final C8545R7N8DF4OVS o0000Oo0;
    public final C8565OooOO0o o0000OoO;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    static {
        Class<C8549eyd3OXAZgV> cls = C8549eyd3OXAZgV.class;
        parkedWorkersStack$volatile$FU = AtomicLongFieldUpdater.newUpdater(cls, "parkedWorkersStack$volatile");
        controlState$volatile$FU = AtomicLongFieldUpdater.newUpdater(cls, "controlState$volatile");
        _isTerminated$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_isTerminated$volatile");
    }

    /* JADX WARNING: type inference failed for: r3v9, types: [oOOO0O0O.oO0oo0.R7N8DF4OVS, oOOO0O0O.oO0oo00O.OooO0Oo] */
    /* JADX WARNING: type inference failed for: r3v10, types: [oOOO0O0O.oO0oo0.R7N8DF4OVS, oOOO0O0O.oO0oo00O.OooO0Oo] */
    public C8549eyd3OXAZgV(int i, int i2, String str, long j) {
        this.o0000OO0 = i;
        this.o0000OO = i2;
        this.o0000OOO = j;
        this.o0000OOo = str;
        if (i < 1) {
            throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Core pool size ", i, " should be at least 1").toString());
        } else if (i2 < i) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.eyd3OXAZgV(i2, i, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        } else if (i2 > 2097150) {
            throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150").toString());
        } else if (j > 0) {
            this.o0000Oo0 = new C8558OooO0Oo();
            this.o0000Oo = new C8558OooO0Oo();
            this.o0000OoO = new C8565OooOO0o((i + 1) * 2);
            this.controlState$volatile = ((long) i) << 42;
            this._isTerminated$volatile = 0;
        } else {
            throw new IllegalArgumentException(C0810OooO0o.OooO0oO("Idle worker keep alive time ", " must be positive", j).toString());
        }
    }

    public static /* synthetic */ void OyIbF7L6XB(C8549eyd3OXAZgV eyd3oxazgv, Runnable runnable, boolean z, int i) {
        C8539OooO00o oooO00o = C8541OooO0OO.cWbN6pumKk;
        if ((i & 4) != 0) {
            z = false;
        }
        eyd3oxazgv.DxDJysLV5r(runnable, oooO00o, z);
    }

    public final void DxDJysLV5r(Runnable runnable, C8539OooO00o oooO00o, boolean z) {
        C8544OyIbF7L6XB oyIbF7L6XB;
        C8541OooO0OO.R7N8DF4OVS.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof C8544OyIbF7L6XB) {
            oyIbF7L6XB = (C8544OyIbF7L6XB) runnable;
            oyIbF7L6XB.o0000OO0 = nanoTime;
            oyIbF7L6XB.o0000OO = oooO00o;
        } else {
            oyIbF7L6XB = new C8540OooO0O0(runnable, nanoTime, oooO00o);
        }
        boolean z2 = false;
        boolean z3 = oyIbF7L6XB.o0000OO.HISPj7KHQ7() == 1;
        long addAndGet = z3 ? controlState$volatile$FU.addAndGet(this, 2097152) : 0;
        Thread currentThread = Thread.currentThread();
        C8547Wja3o2vx62 wja3o2vx62 = null;
        C8547Wja3o2vx62 wja3o2vx622 = currentThread instanceof C8547Wja3o2vx62 ? (C8547Wja3o2vx62) currentThread : null;
        if (wja3o2vx622 != null && C8255OooO0o0.OooO0o(wja3o2vx622.o0000OOo, this)) {
            wja3o2vx62 = wja3o2vx622;
        }
        if (!(wja3o2vx62 == null || wja3o2vx62.o0000OO == CoroutineScheduler$WorkerState.TERMINATED || (oyIbF7L6XB.o0000OO.HISPj7KHQ7() == 0 && wja3o2vx62.o0000OO == CoroutineScheduler$WorkerState.BLOCKING))) {
            wja3o2vx62.o0000OOO = true;
            oyIbF7L6XB = wja3o2vx62.o0000OO0.HISPj7KHQ7(oyIbF7L6XB, z);
        }
        if (oyIbF7L6XB != null) {
            if (!(oyIbF7L6XB.o0000OO.HISPj7KHQ7() == 1 ? this.o0000Oo.HISPj7KHQ7(oyIbF7L6XB) : this.o0000Oo0.HISPj7KHQ7(oyIbF7L6XB))) {
                throw new RejectedExecutionException(C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.o0000OOo, " was terminated"));
            }
        }
        if (z && wja3o2vx62 != null) {
            z2 = true;
        }
        if (z3) {
            if (!z2 && !OooOOoo() && !OooOOOo(addAndGet)) {
                OooOOoo();
            }
        } else if (!z2) {
            OooOOO();
        }
    }

    public final void OooO0O0(C8547Wja3o2vx62 wja3o2vx62) {
        long j;
        long j2;
        int Wja3o2vx62;
        if (wja3o2vx62.eyd3OXAZgV() == o0000o0) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = parkedWorkersStack$volatile$FU;
            do {
                j = atomicLongFieldUpdater.get(this);
                j2 = (2097152 + j) & PARKED_VERSION_MASK;
                Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
                wja3o2vx62.SJowARcXwM(this.o0000OoO.Wja3o2vx62((int) (2097151 & j)));
            } while (!parkedWorkersStack$volatile$FU.compareAndSet(this, j, j2 | ((long) Wja3o2vx62)));
        }
    }

    public final void OooO0oo(C8547Wja3o2vx62 wja3o2vx62, int i, int i2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = parkedWorkersStack$volatile$FU;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & PARKED_VERSION_MASK;
            if (i3 == i) {
                if (i2 == 0) {
                    Object eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
                    while (true) {
                        if (eyd3OXAZgV == o0000o0) {
                            i3 = -1;
                            break;
                        } else if (eyd3OXAZgV == null) {
                            i3 = 0;
                            break;
                        } else {
                            C8547Wja3o2vx62 wja3o2vx622 = (C8547Wja3o2vx62) eyd3OXAZgV;
                            int Wja3o2vx62 = wja3o2vx622.Wja3o2vx62();
                            if (Wja3o2vx62 != 0) {
                                i3 = Wja3o2vx62;
                                break;
                            }
                            eyd3OXAZgV = wja3o2vx622.eyd3OXAZgV();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                if (parkedWorkersStack$volatile$FU.compareAndSet(this, j, j2 | ((long) i3))) {
                    return;
                }
            }
        }
    }

    public final void OooOOO() {
        if (!OooOOoo() && !OooOOOo(controlState$volatile$FU.get(this))) {
            OooOOoo();
        }
    }

    public final boolean OooOOOo(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & BLOCKING_MASK) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.o0000OO0;
        if (i < i2) {
            int eyd3OXAZgV = eyd3OXAZgV();
            if (eyd3OXAZgV == 1 && i2 > 1) {
                eyd3OXAZgV();
            }
            if (eyd3OXAZgV > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean OooOOoo() {
        C8547Wja3o2vx62 wja3o2vx62;
        C8569OooOOOo oooOOOo;
        int i;
        do {
            AtomicLongFieldUpdater atomicLongFieldUpdater = parkedWorkersStack$volatile$FU;
            while (true) {
                long j = atomicLongFieldUpdater.get(this);
                wja3o2vx62 = (C8547Wja3o2vx62) this.o0000OoO.Wja3o2vx62((int) (2097151 & j));
                if (wja3o2vx62 == null) {
                    wja3o2vx62 = null;
                    break;
                }
                long j2 = (2097152 + j) & PARKED_VERSION_MASK;
                Object eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
                while (true) {
                    oooOOOo = o0000o0;
                    if (eyd3OXAZgV == oooOOOo) {
                        i = -1;
                        break;
                    } else if (eyd3OXAZgV == null) {
                        i = 0;
                        break;
                    } else {
                        C8547Wja3o2vx62 wja3o2vx622 = (C8547Wja3o2vx62) eyd3OXAZgV;
                        i = wja3o2vx622.Wja3o2vx62();
                        if (i != 0) {
                            break;
                        }
                        eyd3OXAZgV = wja3o2vx622.eyd3OXAZgV();
                    }
                }
                if (i >= 0) {
                    if (parkedWorkersStack$volatile$FU.compareAndSet(this, j, ((long) i) | j2)) {
                        wja3o2vx62.SJowARcXwM(oooOOOo);
                        break;
                    }
                }
            }
            if (wja3o2vx62 == null) {
                return false;
            }
        } while (!C8547Wja3o2vx62.workerCtl$volatile$FU.compareAndSet(wja3o2vx62, -1, 0));
        LockSupport.unpark(wja3o2vx62);
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0070, code lost:
        if (r0 == null) goto L_0x0072;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = _isTerminated$volatile$FU
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto L_0x000c
            goto L_0x0099
        L_0x000c:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof oOOO0O0O.oO0oo0.C8547Wja3o2vx62
            r3 = 0
            if (r1 == 0) goto L_0x0018
            oOOO0O0O.oO0oo0.Wja3o2vx62 r0 = (oOOO0O0O.oO0oo0.C8547Wja3o2vx62) r0
            goto L_0x0019
        L_0x0018:
            r0 = r3
        L_0x0019:
            if (r0 == 0) goto L_0x0024
            oOOO0O0O.oO0oo0.eyd3OXAZgV r1 = r0.o0000OOo
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r8)
            if (r1 == 0) goto L_0x0024
            r3 = r0
        L_0x0024:
            oOOO0O0O.oO0oo00O.OooOO0o r0 = r8.o0000OoO
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = controlState$volatile$FU     // Catch:{ all -> 0x00ab }
            long r4 = r1.get(r8)     // Catch:{ all -> 0x00ab }
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r1 = (int) r4
            monitor-exit(r0)
            if (r2 > r1) goto L_0x0060
            r0 = r2
        L_0x0036:
            oOOO0O0O.oO0oo00O.OooOO0o r4 = r8.o0000OoO
            java.lang.Object r4 = r4.Wja3o2vx62(r0)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            oOOO0O0O.oO0oo0.Wja3o2vx62 r4 = (oOOO0O0O.oO0oo0.C8547Wja3o2vx62) r4
            if (r4 == r3) goto L_0x005b
        L_0x0043:
            java.lang.Thread$State r5 = r4.getState()
            java.lang.Thread$State r6 = java.lang.Thread.State.TERMINATED
            if (r5 == r6) goto L_0x0054
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r5 = 10000(0x2710, double:4.9407E-320)
            r4.join(r5)
            goto L_0x0043
        L_0x0054:
            oOOO0O0O.oO0oo0.OooO0o0 r4 = r4.o0000OO0
            oOOO0O0O.oO0oo0.R7N8DF4OVS r5 = r8.o0000Oo
            r4.DxDJysLV5r(r5)
        L_0x005b:
            if (r0 == r1) goto L_0x0060
            int r0 = r0 + 1
            goto L_0x0036
        L_0x0060:
            oOOO0O0O.oO0oo0.R7N8DF4OVS r0 = r8.o0000Oo
            r0.Wja3o2vx62()
            oOOO0O0O.oO0oo0.R7N8DF4OVS r0 = r8.o0000Oo0
            r0.Wja3o2vx62()
        L_0x006a:
            if (r3 == 0) goto L_0x0072
            oOOO0O0O.oO0oo0.OyIbF7L6XB r0 = r3.HISPj7KHQ7(r2)
            if (r0 != 0) goto L_0x009a
        L_0x0072:
            oOOO0O0O.oO0oo0.R7N8DF4OVS r0 = r8.o0000Oo0
            java.lang.Object r0 = r0.DxDJysLV5r()
            oOOO0O0O.oO0oo0.OyIbF7L6XB r0 = (oOOO0O0O.oO0oo0.C8544OyIbF7L6XB) r0
            if (r0 != 0) goto L_0x009a
            oOOO0O0O.oO0oo0.R7N8DF4OVS r0 = r8.o0000Oo
            java.lang.Object r0 = r0.DxDJysLV5r()
            oOOO0O0O.oO0oo0.OyIbF7L6XB r0 = (oOOO0O0O.oO0oo0.C8544OyIbF7L6XB) r0
            if (r0 != 0) goto L_0x009a
            if (r3 == 0) goto L_0x008d
            kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState r0 = kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState.TERMINATED
            r3.OyIbF7L6XB(r0)
        L_0x008d:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = parkedWorkersStack$volatile$FU
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = controlState$volatile$FU
            r0.set(r8, r1)
        L_0x0099:
            return
        L_0x009a:
            r0.run()     // Catch:{ all -> 0x009e }
            goto L_0x006a
        L_0x009e:
            r0 = move-exception
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r1.getUncaughtExceptionHandler()
            r4.uncaughtException(r1, r0)
            goto L_0x006a
        L_0x00ab:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oo0.C8549eyd3OXAZgV.close():void");
    }

    public final void execute(Runnable runnable) {
        OyIbF7L6XB(this, runnable, false, 6);
    }

    public final int eyd3OXAZgV() {
        synchronized (this.o0000OoO) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = controlState$volatile$FU;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & BLOCKING_MASK) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.o0000OO0) {
                    return 0;
                }
                if (i >= this.o0000OO) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.o0000OoO.Wja3o2vx62(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                C8547Wja3o2vx62 wja3o2vx62 = new C8547Wja3o2vx62(this, i3);
                this.o0000OoO.eyd3OXAZgV(i3, wja3o2vx62);
                if (i3 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    int i4 = i2 + 1;
                    wja3o2vx62.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isTerminated() {
        return _isTerminated$volatile$FU.get(this) != 0;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C8565OooOO0o oooOO0o = this.o0000OoO;
        int HISPj7KHQ7 = oooOO0o.HISPj7KHQ7();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < HISPj7KHQ7; i6++) {
            C8547Wja3o2vx62 wja3o2vx62 = (C8547Wja3o2vx62) oooOO0o.Wja3o2vx62(i6);
            if (wja3o2vx62 != null) {
                int eyd3OXAZgV = wja3o2vx62.o0000OO0.eyd3OXAZgV();
                int i7 = C8538HISPj7KHQ7.HISPj7KHQ7[wja3o2vx62.o0000OO.ordinal()];
                if (i7 == 1) {
                    i3++;
                } else if (i7 == 2) {
                    i2++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(eyd3OXAZgV);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i7 == 3) {
                    i++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(eyd3OXAZgV);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i7 == 4) {
                    i4++;
                    if (eyd3OXAZgV > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(eyd3OXAZgV);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (i7 == 5) {
                    i5++;
                }
            }
        }
        long j = controlState$volatile$FU.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.o0000OOo);
        sb4.append('@');
        sb4.append(C8368OooOo0o.OooOooo(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.o0000OO0;
        sb4.append(i8);
        sb4.append(", max = ");
        OooOOO0.OooOOOo(sb4, this.o0000OO, "}, Worker States {CPU = ", i, ", blocking = ");
        OooOOO0.OooOOOo(sb4, i2, ", parked = ", i3, ", dormant = ");
        OooOOO0.OooOOOo(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.o0000Oo0.eyd3OXAZgV());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.o0000Oo.eyd3OXAZgV());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((BLOCKING_MASK & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & CPU_PERMITS_MASK) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
