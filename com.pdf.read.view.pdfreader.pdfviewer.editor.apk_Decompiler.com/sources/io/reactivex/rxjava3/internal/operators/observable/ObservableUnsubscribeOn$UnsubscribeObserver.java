package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableUnsubscribeOn$UnsubscribeObserver<T> extends AtomicBoolean implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 1015244841293359600L;
    final C8081OooO0Oo downstream;
    final OooO0o scheduler;
    C9997Wja3o2vx62 upstream;

    public ObservableUnsubscribeOn$UnsubscribeObserver(C8081OooO0Oo oooO0Oo, OooO0o oooO0o) {
        this.downstream = oooO0Oo;
    }

    public void dispose() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public boolean isDisposed() {
        return get();
    }

    public void onComplete() {
        if (!get()) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (get()) {
            C8252OooO0OO.OooOo00(th);
        } else {
            this.downstream.onError(th);
        }
    }

    public void onNext(T t) {
        if (!get()) {
            this.downstream.onNext(t);
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
