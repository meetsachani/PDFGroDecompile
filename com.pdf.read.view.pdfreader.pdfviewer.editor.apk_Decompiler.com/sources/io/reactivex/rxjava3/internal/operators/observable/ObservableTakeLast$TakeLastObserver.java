package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableTakeLast$TakeLastObserver<T> extends ArrayDeque<T> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 7240042530241604978L;
    volatile boolean cancelled;
    final int count;
    final C8081OooO0Oo downstream;
    C9997Wja3o2vx62 upstream;

    public ObservableTakeLast$TakeLastObserver(C8081OooO0Oo oooO0Oo, int i) {
        this.downstream = oooO0Oo;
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
        C8081OooO0Oo oooO0Oo = this.downstream;
        while (!this.cancelled) {
            Object poll = poll();
            if (poll == null) {
                oooO0Oo.onComplete();
                return;
            }
            oooO0Oo.onNext(poll);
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
