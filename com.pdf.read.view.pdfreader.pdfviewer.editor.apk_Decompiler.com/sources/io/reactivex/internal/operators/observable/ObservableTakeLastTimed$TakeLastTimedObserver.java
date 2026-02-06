package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableTakeLastTimed$TakeLastTimedObserver<T> extends AtomicBoolean implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
    final boolean delayError;
    final C7781OooO downstream;
    Throwable error;
    final C7960HISPj7KHQ7 queue;
    final C7793OooOOO scheduler;
    final long time;
    final TimeUnit unit;
    Wja3o2vx62 upstream;

    public ObservableTakeLastTimed$TakeLastTimedObserver(C7781OooO oooO, long j, long j2, TimeUnit timeUnit, C7793OooOOO oooOOO, int i, boolean z) {
        this.downstream = oooO;
        this.count = j;
        this.time = j2;
        this.unit = timeUnit;
        this.scheduler = oooOOO;
        this.queue = new C7960HISPj7KHQ7(i);
        this.delayError = z;
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            if (compareAndSet(false, true)) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        Throwable th;
        if (compareAndSet(false, true)) {
            C7781OooO oooO = this.downstream;
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            boolean z = this.delayError;
            C7793OooOOO oooOOO = this.scheduler;
            TimeUnit timeUnit = this.unit;
            oooOOO.getClass();
            long HISPj7KHQ7 = C7793OooOOO.HISPj7KHQ7(timeUnit) - this.time;
            while (!this.cancelled) {
                if (z || (th = this.error) == null) {
                    Object poll = hISPj7KHQ7.poll();
                    if (poll == null) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            oooO.onError(th2);
                            return;
                        } else {
                            oooO.onComplete();
                            return;
                        }
                    } else {
                        Object poll2 = hISPj7KHQ7.poll();
                        if (((Long) poll).longValue() >= HISPj7KHQ7) {
                            oooO.onNext(poll2);
                        }
                    }
                } else {
                    hISPj7KHQ7.clear();
                    oooO.onError(th);
                    return;
                }
            }
            hISPj7KHQ7.clear();
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void onComplete() {
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        drain();
    }

    public void onNext(T t) {
        long j;
        long j2;
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        long HISPj7KHQ7 = C7793OooOOO.HISPj7KHQ7(timeUnit);
        long j3 = this.time;
        long j4 = this.count;
        boolean z = j4 == Long.MAX_VALUE;
        hISPj7KHQ7.HISPj7KHQ7(Long.valueOf(HISPj7KHQ7), t);
        while (!hISPj7KHQ7.isEmpty()) {
            if (((Long) hISPj7KHQ7.peek()).longValue() > HISPj7KHQ7 - j3) {
                if (!z) {
                    AtomicLong atomicLong = hISPj7KHQ7.o0000o0;
                    long j5 = atomicLong.get();
                    while (true) {
                        j = hISPj7KHQ7.o0000OO0.get();
                        j2 = atomicLong.get();
                        if (j5 == j2) {
                            break;
                        }
                        j5 = j2;
                    }
                    if (((long) (((int) (j - j2)) >> 1)) <= j4) {
                        return;
                    }
                } else {
                    return;
                }
            }
            hISPj7KHQ7.poll();
            hISPj7KHQ7.poll();
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
