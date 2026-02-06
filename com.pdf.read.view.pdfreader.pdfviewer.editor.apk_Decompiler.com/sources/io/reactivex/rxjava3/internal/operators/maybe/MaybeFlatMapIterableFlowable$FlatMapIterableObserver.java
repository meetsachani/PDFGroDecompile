package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeFlatMapIterableFlowable$FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements cWbN6pumKk {
    private static final long serialVersionUID = -8938804753851907758L;
    volatile boolean cancelled;
    final eyd3OXAZgV downstream;

    /* renamed from: it  reason: collision with root package name */
    volatile Iterator<? extends R> f6915it;
    final SJowARcXwM mapper;
    boolean outputFused;
    final AtomicLong requested = new AtomicLong();
    C9997Wja3o2vx62 upstream;

    public MaybeFlatMapIterableFlowable$FlatMapIterableObserver(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
    }

    public void clear() {
        this.f6915it = null;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            Iterator<? extends R> it2 = this.f6915it;
            if (!this.outputFused || it2 == null) {
                int i = 1;
                while (true) {
                    if (it2 != null) {
                        long j = this.requested.get();
                        if (j == Long.MAX_VALUE) {
                            fastPath(eyd3oxazgv, it2);
                            return;
                        }
                        long j2 = 0;
                        while (j2 != j) {
                            if (!this.cancelled) {
                                try {
                                    Object next = it2.next();
                                    Objects.requireNonNull(next, "The iterator returned a null value");
                                    eyd3oxazgv.onNext(next);
                                    if (!this.cancelled) {
                                        j2++;
                                        try {
                                            if (!it2.hasNext()) {
                                                eyd3oxazgv.onComplete();
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            C3607eyd3OXAZgV.Oooo0OO(th);
                                            eyd3oxazgv.onError(th);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    C3607eyd3OXAZgV.Oooo0OO(th2);
                                    eyd3oxazgv.onError(th2);
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (j2 != 0) {
                            C3595DxDJysLV5r.Oooo0o(this.requested, j2);
                        }
                    }
                    i = addAndGet(-i);
                    if (i != 0) {
                        if (it2 == null) {
                            it2 = this.f6915it;
                        }
                    } else {
                        return;
                    }
                }
            } else {
                eyd3oxazgv.onNext((Object) null);
                eyd3oxazgv.onComplete();
            }
        }
    }

    public void fastPath(eyd3OXAZgV eyd3oxazgv, Iterator<? extends R> it2) {
        while (!this.cancelled) {
            try {
                eyd3oxazgv.onNext(it2.next());
                if (!this.cancelled) {
                    try {
                        if (!it2.hasNext()) {
                            eyd3oxazgv.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        C3607eyd3OXAZgV.Oooo0OO(th);
                        eyd3oxazgv.onError(th);
                        return;
                    }
                } else {
                    return;
                }
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                eyd3oxazgv.onError(th2);
                return;
            }
        }
    }

    public boolean isEmpty() {
        return this.f6915it == null;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.upstream = DisposableHelper.DISPOSED;
        this.downstream.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        try {
            Iterator<? extends R> it2 = ((Iterable) this.mapper.apply(t)).iterator();
            if (!it2.hasNext()) {
                this.downstream.onComplete();
                return;
            }
            this.f6915it = it2;
            drain();
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.downstream.onError(th);
        }
    }

    public R poll() {
        Iterator<? extends R> it2 = this.f6915it;
        if (it2 == null) {
            return null;
        }
        R next = it2.next();
        Objects.requireNonNull(next, "The iterator returned a null value");
        if (!it2.hasNext()) {
            this.f6915it = null;
        }
        return next;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }

    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }
}
