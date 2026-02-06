package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.HISPj7KHQ7;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableWindow$WindowSkipObserver<T> extends AtomicBoolean implements C7781OooO, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 3366976432059579510L;
    volatile boolean cancelled;
    final int capacityHint;
    final long count;
    final C7781OooO downstream;
    long firstEmission;
    long index;
    final long skip;
    Wja3o2vx62 upstream;
    final ArrayDeque<HISPj7KHQ7> windows;
    final AtomicInteger wip = new AtomicInteger();

    public ObservableWindow$WindowSkipObserver(C7781OooO oooO, long j, long j2, int i) {
        this.downstream = oooO;
        this.count = j;
        this.skip = j2;
        this.capacityHint = i;
        this.windows = new ArrayDeque<>();
    }

    public void dispose() {
        this.cancelled = true;
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void onComplete() {
        ArrayDeque<HISPj7KHQ7> arrayDeque = this.windows;
        while (!arrayDeque.isEmpty()) {
            arrayDeque.poll().onComplete();
        }
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        ArrayDeque<HISPj7KHQ7> arrayDeque = this.windows;
        while (!arrayDeque.isEmpty()) {
            arrayDeque.poll().onError(th);
        }
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        ArrayDeque<HISPj7KHQ7> arrayDeque = this.windows;
        long j = this.index;
        long j2 = this.skip;
        if (j % j2 == 0 && !this.cancelled) {
            this.wip.getAndIncrement();
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this.capacityHint, this);
            arrayDeque.offer(hISPj7KHQ7);
            this.downstream.onNext(hISPj7KHQ7);
        }
        long j3 = this.firstEmission + 1;
        Iterator<HISPj7KHQ7> it2 = arrayDeque.iterator();
        while (it2.hasNext()) {
            it2.next().onNext(t);
        }
        if (j3 >= this.count) {
            arrayDeque.poll().onComplete();
            if (!arrayDeque.isEmpty() || !this.cancelled) {
                this.firstEmission = j3 - j2;
            } else {
                this.upstream.dispose();
                return;
            }
        } else {
            this.firstEmission = j3;
        }
        this.index = j + 1;
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void run() {
        if (this.wip.decrementAndGet() == 0 && this.cancelled) {
            this.upstream.dispose();
        }
    }
}
