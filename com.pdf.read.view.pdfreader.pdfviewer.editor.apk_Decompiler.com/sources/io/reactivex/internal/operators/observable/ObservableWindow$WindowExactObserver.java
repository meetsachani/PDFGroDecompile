package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableWindow$WindowExactObserver<T> extends AtomicInteger implements C7781OooO, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = -7481782523886138128L;
    volatile boolean cancelled;
    final int capacityHint;
    final long count;
    final C7781OooO downstream;
    long size;
    Wja3o2vx62 upstream;
    HISPj7KHQ7 window;

    public ObservableWindow$WindowExactObserver(C7781OooO oooO, long j, int i) {
        this.downstream = oooO;
        this.count = j;
        this.capacityHint = i;
    }

    public void dispose() {
        this.cancelled = true;
    }

    public boolean isDisposed() {
        return this.cancelled;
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
        HISPj7KHQ7 hISPj7KHQ7 = this.window;
        if (hISPj7KHQ7 == null && !this.cancelled) {
            HISPj7KHQ7 hISPj7KHQ72 = new HISPj7KHQ7(this.capacityHint, this);
            this.window = hISPj7KHQ72;
            this.downstream.onNext(hISPj7KHQ72);
            hISPj7KHQ7 = hISPj7KHQ72;
        }
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.onNext(t);
            long j = this.size + 1;
            this.size = j;
            if (j >= this.count) {
                this.size = 0;
                this.window = null;
                hISPj7KHQ7.onComplete();
                if (this.cancelled) {
                    this.upstream.dispose();
                }
            }
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void run() {
        if (this.cancelled) {
            this.upstream.dispose();
        }
    }
}
