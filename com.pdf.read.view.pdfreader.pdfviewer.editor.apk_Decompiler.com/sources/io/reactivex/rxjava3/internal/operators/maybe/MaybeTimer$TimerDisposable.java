package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeTimer$TimerDisposable extends AtomicReference<C9997Wja3o2vx62> implements C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 2875964065294031672L;
    final cWbN6pumKk downstream;

    public MaybeTimer$TimerDisposable(cWbN6pumKk cwbn6pumkk) {
        this.downstream = cwbn6pumkk;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void run() {
        this.downstream.onSuccess(0L);
    }

    public void setFuture(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }
}
