package oOOO0O0O.oO0oo00O;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8364OooOo;
import oOOO0O0O.oO0oOoO0.C8371OooOoOO;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo00O.OooO0O0  reason: case insensitive filesystem */
public final class C8556OooO0O0 extends eyd3OXAZgV implements C8371OooOoOO {
    private static final /* synthetic */ AtomicIntegerFieldUpdater runningWorkers$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(C8556OooO0O0.class, "runningWorkers$volatile");
    private final /* synthetic */ C8371OooOoOO $$delegate_0;
    /* access modifiers changed from: private */
    @NotNull
    public final eyd3OXAZgV dispatcher;
    private final int parallelism;
    @NotNull
    private final C8558OooO0Oo queue;
    private volatile /* synthetic */ int runningWorkers$volatile;
    @NotNull
    private final Object workerAllocationLock;

    public C8556OooO0O0(eyd3OXAZgV eyd3oxazgv, int i) {
        this.dispatcher = eyd3oxazgv;
        this.parallelism = i;
        C8371OooOoOO oooOoOO = eyd3oxazgv instanceof C8371OooOoOO ? (C8371OooOoOO) eyd3oxazgv : null;
        this.$$delegate_0 = oooOoOO == null ? C8364OooOo.HISPj7KHQ7() : oooOoOO;
        this.queue = new C8558OooO0Oo();
        this.workerAllocationLock = new Object();
    }

    public final C8378Oooo000 DxDJysLV5r(long j, Runnable runnable, C9869SJowARcXwM sJowARcXwM) {
        return this.$$delegate_0.DxDJysLV5r(j, runnable, sJowARcXwM);
    }

    public final Runnable OooOoOO() {
        while (true) {
            Runnable runnable = (Runnable) this.queue.DxDJysLV5r();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.workerAllocationLock) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = runningWorkers$volatile$FU;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.queue.eyd3OXAZgV() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean Oooo0o() {
        synchronized (this.workerAllocationLock) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = runningWorkers$volatile$FU;
            if (atomicIntegerFieldUpdater.get(this) >= this.parallelism) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    public final void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        Runnable OooOoOO;
        this.queue.HISPj7KHQ7(runnable);
        if (runningWorkers$volatile$FU.get(this) < this.parallelism && Oooo0o() && (OooOoOO = OooOoOO()) != null) {
            this.dispatcher.dispatch(this, new C8555OooO00o(this, OooOoOO));
        }
    }

    public final void dispatchYield(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        Runnable OooOoOO;
        this.queue.HISPj7KHQ7(runnable);
        if (runningWorkers$volatile$FU.get(this) < this.parallelism && Oooo0o() && (OooOoOO = OooOoOO()) != null) {
            this.dispatcher.dispatchYield(this, new C8555OooO00o(this, OooOoOO));
        }
    }

    public final void eyd3OXAZgV(long j, C8347OooO0O0 oooO0O0) {
        this.$$delegate_0.eyd3OXAZgV(j, oooO0O0);
    }

    public final eyd3OXAZgV limitedParallelism(int i) {
        C8553HISPj7KHQ7.HISPj7KHQ7(i);
        return i >= this.parallelism ? this : super.limitedParallelism(i);
    }
}
