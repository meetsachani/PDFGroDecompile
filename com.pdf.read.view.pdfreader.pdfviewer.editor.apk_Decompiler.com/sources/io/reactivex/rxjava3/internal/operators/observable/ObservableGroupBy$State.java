package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableGroupBy$State<T, K> extends AtomicInteger implements C9997Wja3o2vx62, OooO0OO {
    static final int ABANDONED = 2;
    static final int ABANDONED_HAS_SUBSCRIBER = 3;
    static final int FRESH = 0;
    static final int HAS_SUBSCRIBER = 1;
    private static final long serialVersionUID = -3852313036005250360L;
    final AtomicReference<C8081OooO0Oo> actual = new AtomicReference<>();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    final AtomicInteger once = new AtomicInteger();
    final ObservableGroupBy$GroupByObserver<?, K, T> parent;
    final C8140cWbN6pumKk queue;

    public ObservableGroupBy$State(int i, ObservableGroupBy$GroupByObserver<?, K, T> observableGroupBy$GroupByObserver, K k, boolean z) {
        this.queue = new C8140cWbN6pumKk(i);
        this.parent = observableGroupBy$GroupByObserver;
        this.key = k;
        this.delayError = z;
    }

    public void cancelParent() {
        if ((this.once.get() & 2) == 0) {
            this.parent.cancel(this.key);
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, C8081OooO0Oo oooO0Oo, boolean z3) {
        if (this.cancelled.get()) {
            this.queue.clear();
            this.actual.lazySet((Object) null);
            cancelParent();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.clear();
                    this.actual.lazySet((Object) null);
                    oooO0Oo.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.actual.lazySet((Object) null);
                    oooO0Oo.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable th2 = this.error;
                this.actual.lazySet((Object) null);
                if (th2 != null) {
                    oooO0Oo.onError(th2);
                } else {
                    oooO0Oo.onComplete();
                }
                return true;
            }
        }
    }

    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
            this.actual.lazySet((Object) null);
            cancelParent();
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C8140cWbN6pumKk cwbn6pumkk = this.queue;
            boolean z = this.delayError;
            C8081OooO0Oo oooO0Oo = this.actual.get();
            int i = 1;
            while (true) {
                if (oooO0Oo != null) {
                    while (true) {
                        boolean z2 = this.done;
                        Object poll = cwbn6pumkk.poll();
                        boolean z3 = poll == null;
                        if (!checkTerminated(z2, z3, oooO0Oo, z)) {
                            if (z3) {
                                break;
                            }
                            oooO0Oo.onNext(poll);
                        } else {
                            return;
                        }
                    }
                }
                i = addAndGet(-i);
                if (i != 0) {
                    if (oooO0Oo == null) {
                        oooO0Oo = this.actual.get();
                    }
                } else {
                    return;
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.cancelled.get();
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
        this.queue.offer(t);
        drain();
    }

    public void subscribe(C8081OooO0Oo oooO0Oo) {
        int i;
        do {
            i = this.once.get();
            if ((i & 1) != 0) {
                EmptyDisposable.error((Throwable) new IllegalStateException("Only one Observer allowed!"), oooO0Oo);
                return;
            }
        } while (!this.once.compareAndSet(i, i | 1));
        oooO0Oo.onSubscribe(this);
        this.actual.lazySet(oooO0Oo);
        if (this.cancelled.get()) {
            this.actual.lazySet((Object) null);
        } else {
            drain();
        }
    }

    public boolean tryAbandon() {
        return this.once.get() == 0 && this.once.compareAndSet(0, 2);
    }
}
