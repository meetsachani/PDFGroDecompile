package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableTakeLast$TakeLastObserver<T> extends ArrayDeque<T> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 7240042530241604978L;
    volatile boolean cancelled;
    final int count;
    final C7781OooO downstream;
    Wja3o2vx62 upstream;

    public ObservableTakeLast$TakeLastObserver(C7781OooO oooO, int i) {
        this.downstream = oooO;
        this.count = i;
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void onComplete() {
        C7781OooO oooO = this.downstream;
        while (!this.cancelled) {
            Object poll = poll();
            if (poll != null) {
                oooO.onNext(poll);
            } else if (!this.cancelled) {
                oooO.onComplete();
                return;
            } else {
                return;
            }
        }
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (this.count == size()) {
            poll();
        }
        offer(t);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
