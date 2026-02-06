package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class MaybeTimer$TimerDisposable extends AtomicReference<Wja3o2vx62> implements Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 2875964065294031672L;
    final C7783OooO0O0 downstream;

    public MaybeTimer$TimerDisposable(C7783OooO0O0 oooO0O0) {
        this.downstream = oooO0O0;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void run() {
        this.downstream.onSuccess(0L);
    }

    public void setFuture(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }
}
