package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class MaybeFlatMapIterableFlowable$FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements C7783OooO0O0 {
    private static final long serialVersionUID = -8938804753851907758L;
    volatile boolean cancelled;
    final eyd3OXAZgV downstream;

    /* renamed from: it  reason: collision with root package name */
    volatile Iterator<? extends R> f6912it;
    final C7867SJowARcXwM mapper;
    boolean outputFused;
    final AtomicLong requested = new AtomicLong();
    Wja3o2vx62 upstream;

    public MaybeFlatMapIterableFlowable$FlatMapIterableObserver(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
    }

    public void clear() {
        this.f6912it = null;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            Iterator<? extends R> it2 = this.f6912it;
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
                                    C7880Wja3o2vx62.Wja3o2vx62(next, "The iterator returned a null value");
                                    eyd3oxazgv.onNext(next);
                                    if (!this.cancelled) {
                                        j2++;
                                        try {
                                            if (!it2.hasNext()) {
                                                eyd3oxazgv.onComplete();
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            DxDJysLV5r.OooOoo0(th);
                                            eyd3oxazgv.onError(th);
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    DxDJysLV5r.OooOoo0(th2);
                                    eyd3oxazgv.onError(th2);
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (j2 != 0) {
                            C4651Wja3o2vx62.OoooO(this.requested, j2);
                        }
                    }
                    i = addAndGet(-i);
                    if (i != 0) {
                        if (it2 == null) {
                            it2 = this.f6912it;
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
                        DxDJysLV5r.OooOoo0(th);
                        eyd3oxazgv.onError(th);
                        return;
                    }
                } else {
                    return;
                }
            } catch (Throwable th2) {
                DxDJysLV5r.OooOoo0(th2);
                eyd3oxazgv.onError(th2);
                return;
            }
        }
    }

    public boolean isEmpty() {
        return this.f6912it == null;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.upstream = DisposableHelper.DISPOSED;
        this.downstream.onError(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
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
            this.f6912it = it2;
            drain();
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            this.downstream.onError(th);
        }
    }

    public R poll() throws Exception {
        Iterator<? extends R> it2 = this.f6912it;
        if (it2 == null) {
            return null;
        }
        R next = it2.next();
        C7880Wja3o2vx62.Wja3o2vx62(next, "The iterator returned a null value");
        if (!it2.hasNext()) {
            this.f6912it = null;
        }
        return next;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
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
