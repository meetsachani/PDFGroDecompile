package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableGroupBy$State<T, K> extends AtomicInteger implements Wja3o2vx62, C7789OooO0oo {
    private static final long serialVersionUID = -3852313036005250360L;
    final AtomicReference<C7781OooO> actual = new AtomicReference<>();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    final AtomicBoolean once = new AtomicBoolean();
    final ObservableGroupBy$GroupByObserver<?, K, T> parent;
    final C7960HISPj7KHQ7 queue;

    public ObservableGroupBy$State(int i, ObservableGroupBy$GroupByObserver<?, K, T> observableGroupBy$GroupByObserver, K k, boolean z) {
        this.queue = new C7960HISPj7KHQ7(i);
        this.parent = observableGroupBy$GroupByObserver;
        this.key = k;
        this.delayError = z;
    }

    public boolean checkTerminated(boolean z, boolean z2, C7781OooO oooO, boolean z3) {
        if (this.cancelled.get()) {
            this.queue.clear();
            this.parent.cancel(this.key);
            this.actual.lazySet((Object) null);
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.clear();
                    this.actual.lazySet((Object) null);
                    oooO.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.actual.lazySet((Object) null);
                    oooO.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable th2 = this.error;
                this.actual.lazySet((Object) null);
                if (th2 != null) {
                    oooO.onError(th2);
                } else {
                    oooO.onComplete();
                }
                return true;
            }
        }
    }

    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
            this.actual.lazySet((Object) null);
            this.parent.cancel(this.key);
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            boolean z = this.delayError;
            C7781OooO oooO = this.actual.get();
            int i = 1;
            while (true) {
                if (oooO != null) {
                    while (true) {
                        boolean z2 = this.done;
                        Object poll = hISPj7KHQ7.poll();
                        boolean z3 = poll == null;
                        if (!checkTerminated(z2, z3, oooO, z)) {
                            if (z3) {
                                break;
                            }
                            oooO.onNext(poll);
                        } else {
                            return;
                        }
                    }
                }
                i = addAndGet(-i);
                if (i != 0) {
                    if (oooO == null) {
                        oooO = this.actual.get();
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

    public void subscribe(C7781OooO oooO) {
        if (this.once.compareAndSet(false, true)) {
            oooO.onSubscribe(this);
            this.actual.lazySet(oooO);
            if (this.cancelled.get()) {
                this.actual.lazySet((Object) null);
            } else {
                drain();
            }
        } else {
            EmptyDisposable.error((Throwable) new IllegalStateException("Only one Observer allowed!"), oooO);
        }
    }
}
