package oOOO0O0O.oO0oo0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.random.HISPj7KHQ7;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8547Wja3o2vx62 extends Thread {
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater workerCtl$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(C8547Wja3o2vx62.class, "workerCtl$volatile");
    private volatile int indexInArray;
    private long minDelayUntilStealableTaskNs;
    @Nullable
    private volatile Object nextParkedWorker = C8549eyd3OXAZgV.o0000o0;
    public CoroutineScheduler$WorkerState o0000OO = CoroutineScheduler$WorkerState.DORMANT;
    public final C8543OooO0o0 o0000OO0 = new C8543OooO0o0();
    public boolean o0000OOO;
    public final /* synthetic */ C8549eyd3OXAZgV o0000OOo;
    private int rngState = HISPj7KHQ7.Default.nextInt();
    @NotNull
    private final Ref$ObjectRef<C8544OyIbF7L6XB> stolenTask = new Ref$ObjectRef<>();
    private long terminationDeadline;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C8547Wja3o2vx62(C8549eyd3OXAZgV eyd3oxazgv, int i) {
        this.o0000OOo = eyd3oxazgv;
        setDaemon(true);
        setContextClassLoader(eyd3oxazgv.getClass().getClassLoader());
        cWbN6pumKk(i);
    }

    public final int BsUTWEAMAI(int i) {
        int i2 = this.rngState;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.rngState = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    public final C8544OyIbF7L6XB HISPj7KHQ7(boolean z) {
        C8544OyIbF7L6XB R7N8DF4OVS;
        C8544OyIbF7L6XB R7N8DF4OVS2;
        C8549eyd3OXAZgV eyd3oxazgv;
        long j;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.o0000OO;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        C8543OooO0o0 oooO0o0 = this.o0000OO0;
        boolean z2 = true;
        C8549eyd3OXAZgV eyd3oxazgv2 = this.o0000OOo;
        if (coroutineScheduler$WorkerState != coroutineScheduler$WorkerState2) {
            AtomicLongFieldUpdater Wja3o2vx62 = C8549eyd3OXAZgV.controlState$volatile$FU;
            do {
                eyd3oxazgv = this.o0000OOo;
                j = Wja3o2vx62.get(eyd3oxazgv);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    C8544OyIbF7L6XB R7N8DF4OVS3 = oooO0o0.R7N8DF4OVS();
                    if (R7N8DF4OVS3 != null) {
                        return R7N8DF4OVS3;
                    }
                    C8544OyIbF7L6XB oyIbF7L6XB = (C8544OyIbF7L6XB) eyd3oxazgv2.o0000Oo.DxDJysLV5r();
                    return oyIbF7L6XB == null ? OooO00o(1) : oyIbF7L6XB;
                }
            } while (!C8549eyd3OXAZgV.controlState$volatile$FU.compareAndSet(eyd3oxazgv, j, j - 4398046511104L));
            this.o0000OO = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        }
        if (z) {
            if (BsUTWEAMAI(eyd3oxazgv2.o0000OO0 * 2) != 0) {
                z2 = false;
            }
            if (z2 && (R7N8DF4OVS2 = R7N8DF4OVS()) != null) {
                return R7N8DF4OVS2;
            }
            C8544OyIbF7L6XB BsUTWEAMAI = oooO0o0.BsUTWEAMAI();
            if (BsUTWEAMAI != null) {
                return BsUTWEAMAI;
            }
            if (!z2 && (R7N8DF4OVS = R7N8DF4OVS()) != null) {
                return R7N8DF4OVS;
            }
        } else {
            C8544OyIbF7L6XB R7N8DF4OVS4 = R7N8DF4OVS();
            if (R7N8DF4OVS4 != null) {
                return R7N8DF4OVS4;
            }
        }
        return OooO00o(3);
    }

    public final C8544OyIbF7L6XB OooO00o(int i) {
        AtomicLongFieldUpdater Wja3o2vx62 = C8549eyd3OXAZgV.controlState$volatile$FU;
        C8549eyd3OXAZgV eyd3oxazgv = this.o0000OOo;
        int i2 = (int) (Wja3o2vx62.get(eyd3oxazgv) & 2097151);
        if (i2 < 2) {
            return null;
        }
        int BsUTWEAMAI = BsUTWEAMAI(i2);
        long j = Long.MAX_VALUE;
        for (int i3 = 0; i3 < i2; i3++) {
            BsUTWEAMAI++;
            if (BsUTWEAMAI > i2) {
                BsUTWEAMAI = 1;
            }
            C8547Wja3o2vx62 wja3o2vx62 = (C8547Wja3o2vx62) eyd3oxazgv.o0000OoO.Wja3o2vx62(BsUTWEAMAI);
            if (wja3o2vx62 == null || wja3o2vx62 == this) {
                int i4 = i;
            } else {
                long OyIbF7L6XB = wja3o2vx62.o0000OO0.OyIbF7L6XB(i, this.stolenTask);
                if (OyIbF7L6XB == -1) {
                    Ref$ObjectRef<C8544OyIbF7L6XB> ref$ObjectRef = this.stolenTask;
                    C8544OyIbF7L6XB oyIbF7L6XB = (C8544OyIbF7L6XB) ref$ObjectRef.element;
                    ref$ObjectRef.element = null;
                    return oyIbF7L6XB;
                } else if (OyIbF7L6XB > 0) {
                    j = Math.min(j, OyIbF7L6XB);
                }
            }
        }
        if (j == Long.MAX_VALUE) {
            j = 0;
        }
        this.minDelayUntilStealableTaskNs = j;
        return null;
    }

    public final boolean OyIbF7L6XB(CoroutineScheduler$WorkerState coroutineScheduler$WorkerState) {
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = this.o0000OO;
        boolean z = coroutineScheduler$WorkerState2 == CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        if (z) {
            C8549eyd3OXAZgV.controlState$volatile$FU.addAndGet(this.o0000OOo, 4398046511104L);
        }
        if (coroutineScheduler$WorkerState2 != coroutineScheduler$WorkerState) {
            this.o0000OO = coroutineScheduler$WorkerState;
        }
        return z;
    }

    public final C8544OyIbF7L6XB R7N8DF4OVS() {
        int BsUTWEAMAI = BsUTWEAMAI(2);
        C8549eyd3OXAZgV eyd3oxazgv = this.o0000OOo;
        if (BsUTWEAMAI == 0) {
            C8544OyIbF7L6XB oyIbF7L6XB = (C8544OyIbF7L6XB) eyd3oxazgv.o0000Oo0.DxDJysLV5r();
            return oyIbF7L6XB != null ? oyIbF7L6XB : (C8544OyIbF7L6XB) eyd3oxazgv.o0000Oo.DxDJysLV5r();
        }
        C8544OyIbF7L6XB oyIbF7L6XB2 = (C8544OyIbF7L6XB) eyd3oxazgv.o0000Oo.DxDJysLV5r();
        return oyIbF7L6XB2 != null ? oyIbF7L6XB2 : (C8544OyIbF7L6XB) eyd3oxazgv.o0000Oo0.DxDJysLV5r();
    }

    public final void SJowARcXwM(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final int Wja3o2vx62() {
        return this.indexInArray;
    }

    public final void cWbN6pumKk(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.o0000OOo.o0000OOo);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final Object eyd3OXAZgV() {
        return this.nextParkedWorker;
    }

    public final void run() {
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2;
        loop0:
        while (true) {
            boolean z = false;
            while (!this.o0000OOo.isTerminated() && this.o0000OO != (coroutineScheduler$WorkerState = CoroutineScheduler$WorkerState.TERMINATED)) {
                C8544OyIbF7L6XB HISPj7KHQ7 = HISPj7KHQ7(this.o0000OOO);
                if (HISPj7KHQ7 != null) {
                    this.minDelayUntilStealableTaskNs = 0;
                    int HISPj7KHQ72 = HISPj7KHQ7.o0000OO.HISPj7KHQ7();
                    this.terminationDeadline = 0;
                    if (this.o0000OO == CoroutineScheduler$WorkerState.PARKING) {
                        this.o0000OO = CoroutineScheduler$WorkerState.BLOCKING;
                    }
                    C8549eyd3OXAZgV eyd3oxazgv = this.o0000OOo;
                    if (HISPj7KHQ72 != 0 && OyIbF7L6XB(CoroutineScheduler$WorkerState.BLOCKING)) {
                        eyd3oxazgv.OooOOO();
                    }
                    eyd3oxazgv.getClass();
                    try {
                        HISPj7KHQ7.run();
                    } catch (Throwable th) {
                        Thread currentThread = Thread.currentThread();
                        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                    }
                    if (HISPj7KHQ72 != 0) {
                        C8549eyd3OXAZgV.controlState$volatile$FU.addAndGet(eyd3oxazgv, -2097152);
                        if (this.o0000OO != coroutineScheduler$WorkerState) {
                            this.o0000OO = CoroutineScheduler$WorkerState.DORMANT;
                        }
                    }
                } else {
                    this.o0000OOO = false;
                    if (this.minDelayUntilStealableTaskNs != 0) {
                        if (!z) {
                            z = true;
                        } else {
                            OyIbF7L6XB(CoroutineScheduler$WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                            this.minDelayUntilStealableTaskNs = 0;
                        }
                    } else if (this.nextParkedWorker != C8549eyd3OXAZgV.o0000o0) {
                        workerCtl$volatile$FU.set(this, -1);
                        while (this.nextParkedWorker != C8549eyd3OXAZgV.o0000o0) {
                            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = workerCtl$volatile$FU;
                            if (atomicIntegerFieldUpdater.get(this) != -1 || this.o0000OOo.isTerminated() || this.o0000OO == (coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.TERMINATED)) {
                                break;
                            }
                            OyIbF7L6XB(CoroutineScheduler$WorkerState.PARKING);
                            Thread.interrupted();
                            if (this.terminationDeadline == 0) {
                                this.terminationDeadline = System.nanoTime() + this.o0000OOo.o0000OOO;
                            }
                            LockSupport.parkNanos(this.o0000OOo.o0000OOO);
                            if (System.nanoTime() - this.terminationDeadline >= 0) {
                                this.terminationDeadline = 0;
                                C8549eyd3OXAZgV eyd3oxazgv2 = this.o0000OOo;
                                synchronized (eyd3oxazgv2.o0000OoO) {
                                    try {
                                        if (!eyd3oxazgv2.isTerminated()) {
                                            if (((int) (C8549eyd3OXAZgV.controlState$volatile$FU.get(eyd3oxazgv2) & 2097151)) > eyd3oxazgv2.o0000OO0) {
                                                if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                    int i = this.indexInArray;
                                                    cWbN6pumKk(0);
                                                    eyd3oxazgv2.OooO0oo(this, i, 0);
                                                    int andDecrement = (int) (C8549eyd3OXAZgV.controlState$volatile$FU.getAndDecrement(eyd3oxazgv2) & 2097151);
                                                    if (andDecrement != i) {
                                                        Object Wja3o2vx62 = eyd3oxazgv2.o0000OoO.Wja3o2vx62(andDecrement);
                                                        C8255OooO0o0.OooOO0(Wja3o2vx62);
                                                        C8547Wja3o2vx62 wja3o2vx62 = (C8547Wja3o2vx62) Wja3o2vx62;
                                                        eyd3oxazgv2.o0000OoO.eyd3OXAZgV(i, wja3o2vx62);
                                                        wja3o2vx62.cWbN6pumKk(i);
                                                        eyd3oxazgv2.OooO0oo(wja3o2vx62, andDecrement, i);
                                                    }
                                                    eyd3oxazgv2.o0000OoO.eyd3OXAZgV(andDecrement, (C8547Wja3o2vx62) null);
                                                    Unit unit = Unit.INSTANCE;
                                                    this.o0000OO = coroutineScheduler$WorkerState2;
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            }
                        }
                    } else {
                        this.o0000OOo.OooO0O0(this);
                    }
                }
            }
        }
        OyIbF7L6XB(CoroutineScheduler$WorkerState.TERMINATED);
    }
}
