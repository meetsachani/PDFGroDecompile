package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.SJowARcXwM;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeConcatArrayDelayError$ConcatMaybeObserver<T> extends AtomicInteger implements cWbN6pumKk, DxDJysLV5r {
    private static final long serialVersionUID = 3520831347801429610L;
    final AtomicReference<Object> current = new AtomicReference<>(NotificationLite.COMPLETE);
    final SequentialDisposable disposables = new SequentialDisposable();
    final eyd3OXAZgV downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    int index;
    long produced;
    final AtomicLong requested = new AtomicLong();
    final SJowARcXwM[] sources;

    public MaybeConcatArrayDelayError$ConcatMaybeObserver(eyd3OXAZgV eyd3oxazgv, SJowARcXwM[] sJowARcXwMArr) {
        this.downstream = eyd3oxazgv;
        this.sources = sJowARcXwMArr;
    }

    public void cancel() {
        this.disposables.dispose();
        this.errors.tryTerminateAndReport();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            AtomicReference<Object> atomicReference = this.current;
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            SequentialDisposable sequentialDisposable = this.disposables;
            while (!sequentialDisposable.isDisposed()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != NotificationLite.COMPLETE) {
                        long j = this.produced;
                        if (j != this.requested.get()) {
                            this.produced = j + 1;
                            atomicReference.lazySet((Object) null);
                            eyd3oxazgv.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet((Object) null);
                    }
                    if (!sequentialDisposable.isDisposed()) {
                        int i = this.index;
                        SJowARcXwM[] sJowARcXwMArr = this.sources;
                        if (i == sJowARcXwMArr.length) {
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                        this.index = i + 1;
                        SJowARcXwM sJowARcXwM = sJowARcXwMArr[i];
                        throw null;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            atomicReference.lazySet((Object) null);
        }
    }

    public void onComplete() {
        this.current.lazySet(NotificationLite.COMPLETE);
        drain();
    }

    public void onError(Throwable th) {
        this.current.lazySet(NotificationLite.COMPLETE);
        if (this.errors.tryAddThrowableOrReport(th)) {
            drain();
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        this.disposables.replace(wja3o2vx62);
    }

    public void onSuccess(T t) {
        this.current.lazySet(t);
        drain();
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }
}
