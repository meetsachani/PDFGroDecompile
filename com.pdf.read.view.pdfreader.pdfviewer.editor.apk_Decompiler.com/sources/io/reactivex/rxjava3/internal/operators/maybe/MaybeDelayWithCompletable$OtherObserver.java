package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8080HISPj7KHQ7;
import oOOO0O0O.oO0o000O.SJowARcXwM;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeDelayWithCompletable$OtherObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8080HISPj7KHQ7, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 703409937383992161L;
    final cWbN6pumKk downstream;
    final SJowARcXwM source;

    public MaybeDelayWithCompletable$OtherObserver(cWbN6pumKk cwbn6pumkk, SJowARcXwM sJowARcXwM) {
        this.downstream = cwbn6pumkk;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        throw null;
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }
}
