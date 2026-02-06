package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableUnsubscribeOn$UnsubscribeObserver<T> extends AtomicBoolean implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 1015244841293359600L;
    final C7781OooO downstream;
    final C7793OooOOO scheduler;
    Wja3o2vx62 upstream;

    public ObservableUnsubscribeOn$UnsubscribeObserver(C7781OooO oooO, C7793OooOOO oooOOO) {
        this.downstream = oooO;
        this.scheduler = oooOOO;
    }

    public void dispose() {
        if (compareAndSet(false, true)) {
            this.scheduler.eyd3OXAZgV(new SJowARcXwM(this));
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
            DxDJysLV5r.OooOOo(th);
        } else {
            this.downstream.onError(th);
        }
    }

    public void onNext(T t) {
        if (!get()) {
            this.downstream.onNext(t);
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
