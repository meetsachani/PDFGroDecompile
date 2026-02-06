package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableSkipLast$SkipLastObserver<T> extends ArrayDeque<T> implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -3807491841935125653L;
    final C8081OooO0Oo downstream;
    final int skip;
    C9997Wja3o2vx62 upstream;

    public ObservableSkipLast$SkipLastObserver(C8081OooO0Oo oooO0Oo, int i) {
        super(i);
        this.downstream = oooO0Oo;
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

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
