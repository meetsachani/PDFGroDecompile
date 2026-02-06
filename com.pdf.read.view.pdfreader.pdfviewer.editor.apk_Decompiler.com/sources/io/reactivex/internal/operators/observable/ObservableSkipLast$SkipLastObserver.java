package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableSkipLast$SkipLastObserver<T> extends ArrayDeque<T> implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -3807491841935125653L;
    final C7781OooO downstream;
    final int skip;
    Wja3o2vx62 upstream;

    public ObservableSkipLast$SkipLastObserver(C7781OooO oooO, int i) {
        super(i);
        this.downstream = oooO;
        this.skip = i;
    }

    public void dispose() {
        this.upstream.dispose();
    }

    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (this.skip == size()) {
            this.downstream.onNext(poll());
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
