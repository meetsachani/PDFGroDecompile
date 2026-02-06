package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class MaybeConcatIterable$ConcatMaybeObserver<T> extends AtomicInteger implements C7783OooO0O0, DxDJysLV5r {
    private static final long serialVersionUID = 3520831347801429610L;
    final AtomicReference<Object> current = new AtomicReference<>(NotificationLite.COMPLETE);
    final SequentialDisposable disposables = new SequentialDisposable();
    final eyd3OXAZgV downstream;
    long produced;
    final AtomicLong requested = new AtomicLong();
    final Iterator<? extends C7784OooO0OO> sources;

    public MaybeConcatIterable$ConcatMaybeObserver(eyd3OXAZgV eyd3oxazgv, Iterator<? extends C7784OooO0OO> it2) {
        this.downstream = eyd3oxazgv;
        this.sources = it2;
    }

    public void cancel() {
        this.disposables.dispose();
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
                        try {
                            if (this.sources.hasNext()) {
                                try {
                                    Object next = this.sources.next();
                                    C7880Wja3o2vx62.Wja3o2vx62(next, "The source Iterator returned a null MaybeSource");
                                    ((C7798OyIbF7L6XB) ((C7784OooO0OO) next)).Wja3o2vx62(this);
                                } catch (Throwable th) {
                                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                                    eyd3oxazgv.onError(th);
                                    return;
                                }
                            } else {
                                eyd3oxazgv.onComplete();
                            }
                        } catch (Throwable th2) {
                            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th2);
                            eyd3oxazgv.onError(th2);
                            return;
                        }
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
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        this.disposables.replace(wja3o2vx62);
    }

    public void onSuccess(T t) {
        this.current.lazySet(t);
        drain();
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }
}
