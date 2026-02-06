package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class AbstractBackpressureThrottlingSubscriber<T, R> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -5050301752721603566L;
    volatile boolean cancelled;
    final AtomicReference<R> current = new AtomicReference<>();
    volatile boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;

    public AbstractBackpressureThrottlingSubscriber(eyd3OXAZgV eyd3oxazgv) {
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

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, AtomicReference<R> atomicReference) {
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
            AtomicReference<R> atomicReference = this.current;
            int i = 1;
            do {
                long j = 0;
                while (true) {
                    z = false;
                    if (j == atomicLong.get()) {
                        break;
                    }
                    boolean z2 = this.done;
                    R andSet = atomicReference.getAndSet((Object) null);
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
                    C3595DxDJysLV5r.Oooo0o(atomicLong, j);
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

    public abstract void onNext(T t);

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }
}
