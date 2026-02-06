package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableOnBackpressureLatest$BackpressureLatestSubscriber<T> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = 163080509307634843L;
    volatile boolean cancelled;
    final AtomicReference<T> current = new AtomicReference<>();
    volatile boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;

    public FlowableOnBackpressureLatest$BackpressureLatestSubscriber(eyd3OXAZgV eyd3oxazgv) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.current.lazySet((Object) null);
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, AtomicReference<T> atomicReference) {
        if (this.cancelled) {
            atomicReference.lazySet((Object) null);
            return true;
        } else if (!z) {
            return false;
        } else {
            Throwable th = this.error;
            if (th != null) {
                atomicReference.lazySet((Object) null);
                eyd3oxazgv.onError(th);
                return true;
            } else if (!z2) {
                return false;
            } else {
                eyd3oxazgv.onComplete();
                return true;
            }
        }
    }

    public void drain() {
        boolean z;
        if (getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            AtomicLong atomicLong = this.requested;
            AtomicReference<T> atomicReference = this.current;
            int i = 1;
            do {
                long j = 0;
                while (true) {
                    z = false;
                    if (j == atomicLong.get()) {
                        break;
                    }
                    boolean z2 = this.done;
                    T andSet = atomicReference.getAndSet((Object) null);
                    boolean z3 = andSet == null;
                    if (!checkTerminated(z2, z3, eyd3oxazgv, atomicReference)) {
                        if (z3) {
                            break;
                        }
                        eyd3oxazgv.onNext(andSet);
                        j++;
                    } else {
                        return;
                    }
                }
                if (j == atomicLong.get()) {
                    boolean z4 = this.done;
                    if (atomicReference.get() == null) {
                        z = true;
                    }
                    if (checkTerminated(z4, z, eyd3oxazgv, atomicReference)) {
                        return;
                    }
                }
                if (j != 0) {
                    C4651Wja3o2vx62.OoooO(atomicLong, j);
                }
                i = addAndGet(-i);
            } while (i != 0);
        }
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        this.current.lazySet(t);
        drain();
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }
}
