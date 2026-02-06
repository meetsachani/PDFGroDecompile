package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableSkipLastTimed$SkipLastTimedObserver<T> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final C7781OooO downstream;
    Throwable error;
    final C7960HISPj7KHQ7 queue;
    final C7793OooOOO scheduler;
    final long time;
    final TimeUnit unit;
    Wja3o2vx62 upstream;

    public ObservableSkipLastTimed$SkipLastTimedObserver(C7781OooO oooO, long j, TimeUnit timeUnit, C7793OooOOO oooOOO, int i, boolean z) {
        this.downstream = oooO;
        this.time = j;
        this.unit = timeUnit;
        this.scheduler = oooOOO;
        this.queue = new C7960HISPj7KHQ7(i);
        this.delayError = z;
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C7781OooO oooO = this.downstream;
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            boolean z = this.delayError;
            TimeUnit timeUnit = this.unit;
            C7793OooOOO oooOOO = this.scheduler;
            long j = this.time;
            int i = 1;
            while (!this.cancelled) {
                boolean z2 = this.done;
                Long l = (Long) hISPj7KHQ7.peek();
                boolean z3 = l == null;
                oooOOO.getClass();
                long HISPj7KHQ7 = C7793OooOOO.HISPj7KHQ7(timeUnit);
                if (!z3 && l.longValue() > HISPj7KHQ7 - j) {
                    z3 = true;
                }
                if (z2) {
                    if (!z) {
                        Throwable th = this.error;
                        if (th != null) {
                            this.queue.clear();
                            oooO.onError(th);
                            return;
                        } else if (z3) {
                            oooO.onComplete();
                            return;
                        }
                    } else if (z3) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            oooO.onError(th2);
                            return;
                        } else {
                            oooO.onComplete();
                            return;
                        }
                    }
                }
                if (z3) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    hISPj7KHQ7.poll();
                    oooO.onNext(hISPj7KHQ7.poll());
                }
            }
            this.queue.clear();
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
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
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        hISPj7KHQ7.HISPj7KHQ7(Long.valueOf(C7793OooOOO.HISPj7KHQ7(timeUnit)), t);
        drain();
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
