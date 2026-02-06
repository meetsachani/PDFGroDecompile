package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.subjects.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0OOo.C8121OooO00o;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableWindow$WindowExactObserver<T> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = -7481782523886138128L;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final int capacityHint;
    final long count;
    final C8081OooO0Oo downstream;
    long size;
    C9997Wja3o2vx62 upstream;
    HISPj7KHQ7 window;

    public ObservableWindow$WindowExactObserver(C8081OooO0Oo oooO0Oo, long j, int i) {
        this.downstream = oooO0Oo;
        this.count = j;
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
        HISPj7KHQ7 hISPj7KHQ7 = this.window;
        if (hISPj7KHQ7 != null) {
            this.window = null;
            hISPj7KHQ7.onComplete();
        }
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        HISPj7KHQ7 hISPj7KHQ7 = this.window;
        if (hISPj7KHQ7 != null) {
            this.window = null;
            hISPj7KHQ7.onError(th);
        }
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        C8121OooO00o oooO00o;
        HISPj7KHQ7 hISPj7KHQ7 = this.window;
        if (hISPj7KHQ7 != null || this.cancelled.get()) {
            oooO00o = null;
        } else {
            getAndIncrement();
            hISPj7KHQ7 = HISPj7KHQ7.Wja3o2vx62(this.capacityHint, this);
            this.window = hISPj7KHQ7;
            oooO00o = new C8121OooO00o(hISPj7KHQ7);
            this.downstream.onNext(oooO00o);
        }
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.onNext(t);
            long j = this.size + 1;
            this.size = j;
            if (j >= this.count) {
                this.size = 0;
                this.window = null;
                hISPj7KHQ7.onComplete();
            }
            if (oooO00o != null && oooO00o.Wja3o2vx62()) {
                this.window = null;
                hISPj7KHQ7.onComplete();
            }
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
