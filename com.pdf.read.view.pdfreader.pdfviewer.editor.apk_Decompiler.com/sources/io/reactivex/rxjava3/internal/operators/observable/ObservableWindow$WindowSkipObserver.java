package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.subjects.HISPj7KHQ7;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0OOo.C8121OooO00o;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableWindow$WindowSkipObserver<T> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 3366976432059579510L;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final int capacityHint;
    final long count;
    final C8081OooO0Oo downstream;
    long firstEmission;
    long index;
    final long skip;
    C9997Wja3o2vx62 upstream;
    final ArrayDeque<HISPj7KHQ7> windows = new ArrayDeque<>();

    public ObservableWindow$WindowSkipObserver(C8081OooO0Oo oooO0Oo, long j, long j2, int i) {
        this.downstream = oooO0Oo;
        this.count = j;
        this.skip = j2;
        this.capacityHint = i;
        lazySet(1);
    }

    public void dispose() {
        if (this.cancelled.compareAndSet(false, true)) {
            run();
        }
    }

    public boolean isDisposed() {
        return this.cancelled.get();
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
        C8121OooO00o oooO00o;
        ArrayDeque<HISPj7KHQ7> arrayDeque = this.windows;
        long j = this.index;
        long j2 = this.skip;
        if (j % j2 != 0 || this.cancelled.get()) {
            oooO00o = null;
        } else {
            getAndIncrement();
            HISPj7KHQ7 Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(this.capacityHint, this);
            oooO00o = new C8121OooO00o(Wja3o2vx62);
            arrayDeque.offer(Wja3o2vx62);
            this.downstream.onNext(oooO00o);
        }
        long j3 = this.firstEmission + 1;
        Iterator<HISPj7KHQ7> it2 = arrayDeque.iterator();
        while (it2.hasNext()) {
            it2.next().onNext(t);
        }
        if (j3 >= this.count) {
            arrayDeque.poll().onComplete();
            if (!arrayDeque.isEmpty() || !this.cancelled.get()) {
                this.firstEmission = j3 - j2;
            } else {
                return;
            }
        } else {
            this.firstEmission = j3;
        }
        this.index = j + 1;
        if (oooO00o != null && oooO00o.Wja3o2vx62()) {
            ((HISPj7KHQ7) oooO00o.o0000OO0).onComplete();
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }
}
